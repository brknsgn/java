import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class TensorCoreSimulator {

    // Matrix configuration
    private static final int N = 1000; // Matrix size 1000x1000
    private static final int THREAD_COUNT_B = 4; // Threads for Part B
    private static final int THREAD_COUNT_D = 8; // Threads for Part D (Hardware limit sim)
    
    // Matrices
    private static int[][] matrixA = new int[N][N];
    private static int[][] matrixB = new int[N][N];
    private static int[][] resultSequential = new int[N][N];
    private static int[][] resultParallel = new int[N][N];

    // Part C & D Synchronization Tools
    public static long totalOps = 0; // Shared variable for billing
    private static final ReentrantLock opsLock = new ReentrantLock(); // Lock for critical section
    private static final Semaphore coreSemaphore = new Semaphore(2); // Part D: Limit to 2 physical cores

    public static void main(String[] args) {
        System.out.println("=== Tensor Core Simulator (N=" + N + ") ===");

        // 1. Generate Data
        System.out.println("Generating data...");
        generateMatrices();

        // 2. Part A: Sequential Baseline
        System.out.println("\n--- Part A: Sequential Execution ---");
        long startA = System.currentTimeMillis();
        runSequential();
        long endA = System.currentTimeMillis();
        System.out.println("Sequential Time: " + (endA - startA) + " ms");

        // 3. Part B: Parallel Execution
        System.out.println("\n--- Part B: Parallel Execution (" + THREAD_COUNT_B + " Threads) ---");
        long startB = System.currentTimeMillis();
        runParallelFast(THREAD_COUNT_B);
        long endB = System.currentTimeMillis();
        System.out.println("Parallel Time: " + (endB - startB) + " ms");

        // 4. Part C & D: Parallel with Billing & Semaphore
        System.out.println("\n--- Part C & D: Parallel Execution with Audit (Billing) ---");
        System.out.println("Spawning " + THREAD_COUNT_D + " threads, but Semaphore limits to 2 concurrent runs.");
        
        // Reset counter
        totalOps = 0; 
        
        long startCD = System.currentTimeMillis();
        runParallelSafe(THREAD_COUNT_D);
        long endCD = System.currentTimeMillis();
        
        System.out.println("Safe Parallel Time: " + (endCD - startCD) + " ms");
        System.out.println("Total Operations Logged: " + totalOps);
        System.out.println("Expected Operations: " + (long)Math.pow(N, 3));
    }

    // Helper Methods 

    private static void generateMatrices() {
        Random rand = new Random();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrixA[i][j] = rand.nextInt(10); // Small integers to avoid overflow
                matrixB[i][j] = rand.nextInt(10);
            }
        }
    }

    // Part A: Sequential Implementation 
    private static void runSequential() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int sum = 0;
                for (int k = 0; k < N; k++) {
                    sum += matrixA[i][k] * matrixB[k][j];
                }
                resultSequential[i][j] = sum;
            }
        }
    }

    // Part B: Fast Parallel Implementation
    private static void runParallelFast(int numThreads) {
        Thread[] threads = new Thread[numThreads];
        int rowsPerThread = N / numThreads;

        for (int t = 0; t < numThreads; t++) {
            int startRow = t * rowsPerThread;
            // Ensure the last thread covers any remaining rows
            int endRow = (t == numThreads - 1) ? N : startRow + rowsPerThread;
            
            threads[t] = new Thread(new FastWorker(startRow, endRow));
            threads[t].start();
        }

        // Wait for all threads
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Worker for Part B (No Locks, Pure Speed)
    static class FastWorker implements Runnable {
        private int startRow, endRow;

        public FastWorker(int startRow, int endRow) {
            this.startRow = startRow;
            this.endRow = endRow;
        }

        @Override
        public void run() {
            for (int i = startRow; i < endRow; i++) {
                for (int j = 0; j < N; j++) {
                    int sum = 0;
                    for (int k = 0; k < N; k++) {
                        sum += matrixA[i][k] * matrixB[k][j];
                    }
                    resultParallel[i][j] = sum;
                }
            }
        }
    }

    //  Part C & D: Safe/Billing Implementation 
    private static void runParallelSafe(int numThreads) {
        Thread[] threads = new Thread[numThreads];
        int rowsPerThread = N / numThreads;

        for (int t = 0; t < numThreads; t++) {
            int startRow = t * rowsPerThread;
            int endRow = (t == numThreads - 1) ? N : startRow + rowsPerThread;

            threads[t] = new Thread(new SafeWorker(startRow, endRow));
            threads[t].start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Worker for Part C & D (Semaphore + ReentrantLock)
    static class SafeWorker implements Runnable {
        private int startRow, endRow;

        public SafeWorker(int startRow, int endRow) {
            this.startRow = startRow;
            this.endRow = endRow;
        }

        @Override
        public void run() {
            try {
                // Part D: Simulate Hardware Limits
                coreSemaphore.acquire(); 
                
                for (int i = startRow; i < endRow; i++) {
                    for (int j = 0; j < N; j++) {
                        int sum = 0;
                        for (int k = 0; k < N; k++) {
                            // The actual calculation
                            sum += matrixA[i][k] * matrixB[k][j];
                            
                            // Part C: Race Condition Protection
                            // CRITICAL SECTION
                            opsLock.lock();
                            try {
                                totalOps++;
                            } finally {
                                opsLock.unlock();
                            }
                        }
                        // We don't store the result here to save memory/time as we are focused on ops count
                        // but normally you would: resultParallel[i][j] = sum;
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                // Part D: Release permit
                coreSemaphore.release();
            }
        }
    }
}
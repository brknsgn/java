	package employeesalarymanager;
	import java.util.Scanner;
	class Employee {
	    private String name;
	    private double baseSalary;
	    private double bonusPercentage;
	    private double totalSalary;
	    private String performanceLevel;
	
	    private static int employeeCount = 0;
	
	    // Constructor
	    public Employee(String name, double baseSalary, double bonusPercentage) {
	        this.name = name;
	        this.baseSalary = baseSalary;
	        this.bonusPercentage = bonusPercentage;
	        calculateTotalSalary();
	        assignPerformanceLevel();
	        employeeCount++;
	    }
	
	    // Getters and Setters
	    public String getName() {
	        return this.name;
	    }
	
	    public void setName(String name) {
	        this.name = name;
	    }
	
	    public double getBaseSalary() {
	        return this.baseSalary;
	    }
	
	    public void setBaseSalary(double baseSalary) {
	        this.baseSalary = baseSalary;
	    }
	
	    public double getBonusPercentage() {
	        return this.bonusPercentage;
	    }
	
	    public void setBonusPercentage(double bonusPercentage) {
	        this.bonusPercentage = bonusPercentage;
	    }
	
	    public double getTotalSalary() {
	        return this.totalSalary;
	    }
	
	    public String getPerformanceLevel() {
	        return this.performanceLevel;
	    }
	
	    public static int getEmployeeCount() {
	        return employeeCount;
	    }
	
	    // Method to calculate total salary
	    public void calculateTotalSalary() {
	        this.totalSalary = this.baseSalary + (this.baseSalary * (this.bonusPercentage / 100));
	    }
	
	    // Method to assign performance level
	    public void assignPerformanceLevel() {
	        if (this.totalSalary >= 90000) {
	            this.performanceLevel = "Outstanding";
	        } else if (this.totalSalary >= 70000) {
	            this.performanceLevel = "Excellent";
	        } else if (this.totalSalary >= 50000) {
	            this.performanceLevel = "Good";
	        } else if (this.totalSalary >= 30000) {
	            this.performanceLevel = "Average";
	        } else {
	            this.performanceLevel = "Needs Improvement";
	        }
	    }
	
	    // Optional: motivational message
	    public void printMotivationalMessage() {
	        switch (this.performanceLevel) {
	            case "Outstanding":
	                System.out.println("Keep up and you will be the best at your firm!");
	                break;
	            case "Excellent":
	                System.out.println("Great job, Keep going!");
	                break;
	            case "Good":
	                System.out.println("Keep improving!");
	                break;
	            case "Average":
	                System.out.println("You're doing okay, aim for the best!");
	                break;
	            case "Needs Improvement":
	                System.out.println("Keep going, you can do better!");
	                break;
	            
	        }
	    }
	}
	
	public class EmployeeSalaryManager{
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	
	        System.out.print("Enter number of employees: ");
	        int numEmployees = input.nextInt();
	        input.nextLine(); 
	
	        Employee[] employees = new Employee[numEmployees];
	
	        for (int i = 0; i < numEmployees; i++) {
	            System.out.print("Enter name: ");
	            String name = input.nextLine();
	
	            System.out.print("Enter Base Salary: ");
	            double baseSalary = input.nextDouble();
	
	            System.out.print("Enter Bonus Percentage: ");
	            double bonusPercentage = input.nextDouble();
	            input.nextLine(); 
	
	            employees[i] = new Employee(name, baseSalary, bonusPercentage);
	
	            System.out.println(employees[i].getName() + "'s Total Salary: " + employees[i].getTotalSalary());
	            System.out.println("Performance Level: " + employees[i].getPerformanceLevel());
	            employees[i].printMotivationalMessage();
	            System.out.println();
	        }
	
	        System.out.println("Total Employees Registered: " + Employee.getEmployeeCount());
	        
	    }
	}
	

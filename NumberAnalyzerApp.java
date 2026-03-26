import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class NumberAnalyzerApp {
    
    interface ProcessableValue {
        double getValue();
    }
    
    static class MyNumber implements ProcessableValue {
        private double number;

        public MyNumber(double number) {
            this.number = number;
        }

        @Override
        public double getValue() {
            return number;
        }
    }

    static class NumberCollector {
        private ArrayList<MyNumber> numbers = new ArrayList<>();

        public void addNumber(MyNumber num) {
            numbers.add(num);
        }

        public double calculateSum() {
            double sum = 0;
            for (MyNumber num : numbers) {
                sum += num.getValue();
            }
            return sum;
        }

        public ArrayList<Double> getAllNumbers() {
            ArrayList<Double> values = new ArrayList<>();
            for (MyNumber num : numbers) {
                values.add(num.getValue());
            }
            return values;
        }

        public void saveNumbersToFile(String filename) throws IOException {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
				for (MyNumber num : numbers) {
				    writer.write(num.getValue() + "\n");
				}
			}
           
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Number Analyzer");
        JTextField inputField = new JTextField(10);
        JLabel resultLabel = new JLabel("Enter a number.");
        JButton addButton = new JButton("Add Number");
        JButton sumButton = new JButton("Calculate Sum & Save");
        NumberCollector collector = new NumberCollector();

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double val = Double.parseDouble(inputField.getText());
                    collector.addNumber(new MyNumber(val));
                    resultLabel.setText("Number added. Total items: " + collector.getAllNumbers().size());
                    inputField.setText("");
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid number. Please enter a valid number.");
                }
            }
        });

        sumButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double sum = collector.calculateSum();
                    collector.saveNumbersToFile("numbers.txt");
                    resultLabel.setText("Sum: " + sum + ". Numbers saved to numbers.txt.");
                } catch (IOException ex) {
                    resultLabel.setText("Error saving to file: " + ex.getMessage());
                }
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Number:"));
        panel.add(inputField);
        panel.add(addButton);
        panel.add(sumButton);
        panel.add(resultLabel);

        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 150);
        frame.setVisible(true);
    }
}

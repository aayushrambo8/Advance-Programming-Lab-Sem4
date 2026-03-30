package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class MinMaxAvg extends JFrame {

    private JTextField inputField;
    private JLabel resultLabel;

    public MinMaxAvg() {
        setTitle("Min Max Avg Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter numbers (comma-separated):"));
        inputField = new JTextField(20);
        inputPanel.add(inputField);

        JPanel buttonPanel = new JPanel();
        JButton minButton = new JButton("Min");
        JButton maxButton = new JButton("Max");
        JButton avgButton = new JButton("Average");

        buttonPanel.add(minButton);
        buttonPanel.add(maxButton);
        buttonPanel.add(avgButton);

        JPanel resultPanel = new JPanel();
        resultLabel = new JLabel("Result: ");
        resultPanel.add(resultLabel);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        minButton.addActionListener(e -> calculate("min"));
        maxButton.addActionListener(e -> calculate("max"));
        avgButton.addActionListener(e -> calculate("avg"));
    }

    private void calculate(String operation) {
        try {
            String inputText = inputField.getText();
            if (inputText.trim().isEmpty()) {
                resultLabel.setText("Result: Please enter numbers.");
                return;
            }

            double[] numbers = Arrays.stream(inputText.split(","))
                    .map(String::trim)
                    .mapToDouble(Double::parseDouble)
                    .toArray();

            if (numbers.length == 0) {
                resultLabel.setText("Result: No valid numbers found.");
                return;
            }

            double result = 0;
            switch (operation) {
                case "min":
                    result = Arrays.stream(numbers).min().getAsDouble();
                    resultLabel.setText("Result: Minimum is " + result);
                    break;
                case "max":
                    result = Arrays.stream(numbers).max().getAsDouble();
                    resultLabel.setText("Result: Maximum is " + result);
                    break;
                case "avg":
                    result = Arrays.stream(numbers).average().getAsDouble();
                    resultLabel.setText("Result: Average is " + result);
                    break;
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Result: Invalid input. Use numbers.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MinMaxAvg().setVisible(true));
    }
}

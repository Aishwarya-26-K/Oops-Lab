import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class TemperatureConverter extends JFrame implements ActionListener {
 JTextField inputField;
 JLabel resultLabel;
 JButton toCelsiusButton, toFahrenheitButton;
 TemperatureConverter() {
 setTitle("Temperature Converter");
 setSize(350, 200);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setLayout(new GridLayout(4, 1));
 inputField = new JTextField();
 add(new JLabel("Enter Temperature:"));
 add(inputField);
 JPanel buttonPanel = new JPanel();
 toCelsiusButton = new JButton("Convert to Celsius");
 toFahrenheitButton = new JButton("Convert to Fahrenheit");
 buttonPanel.add(toCelsiusButton);
 buttonPanel.add(toFahrenheitButton);
 add(buttonPanel);
 resultLabel = new JLabel("", SwingConstants.CENTER);
 add(resultLabel);
 toCelsiusButton.addActionListener(this);
 toFahrenheitButton.addActionListener(this);
 setVisible(true);
 }
 @Override
 public void actionPerformed(ActionEvent e) {
 String input = inputField.getText().trim();
 if (input.isEmpty()) {
 resultLabel.setText("Error/Warning");
 return;
 }
 try {
 double value = Double.parseDouble(input);
 double result = 0;
 String output = "";
 if (e.getSource() == toCelsiusButton) {
 result = (value - 32) * 5 / 9;
 output = String.format("%.2f°C", result);
 } else if (e.getSource() == toFahrenheitButton) {
 result = (value * 9 / 5) + 32;
 output = String.format("%.2f°F", result);
 }
 resultLabel.setText(output);
 } catch (NumberFormatException ex) {
 resultLabel.setText("Invalid input");
 }
 }
 public static void main(String[] args) {
 new TemperatureConverter();
 }
}
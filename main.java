import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame {
    private JTextField display;
    private double result = 0;
    private String lastCommand = "=";
    private boolean start = true;

    public Calculator() {
        // Set up the frame
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create display
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

        // Button labels
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        // Create and add buttons
        for (String button : buttons) {
            JButton btn = new JButton(button);
            btn.addActionListener(new ButtonListener());
            buttonPanel.add(btn);
        }

        // Add clear button
        JButton clearBtn = new JButton("C");
        clearBtn.addActionListener(e -> {
            display.setText("0");
            start = true;
            result = 0;
            lastCommand = "=";
        });
        buttonPanel.add(clearBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // Set frame properties
        setSize(300, 400);
        setLocationRelativeTo(null);
    }

    private class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String input = e.getActionCommand();

            if (start) {
                if (!input.matches("[/*\\-+]")) {
                    display.setText(input);
                    start = false;
                }
            } else {
                if (input.matches("[0-9.]")) {
                    display.setText(display.getText() + input);
                } else {
                    calculate(Double.parseDouble(display.getText()));
                    lastCommand = input;
                    start = true;
                }
            }
        }
    }

    private void calculate(double x) {
        switch (lastCommand) {
            case "+":
                result += x;
                break;
            case "-":
                result -= x;
                break;
            case "*":
                result *= x;
                break;
            case "/":
                if (x != 0) {
                    result /= x;
                } else {
                    display.setText("Error");
                    return;
                }
                break;
            case "=":
                result = x;
                break;
        }
        display.setText("" + result);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calc = new Calculator();
            calc.setVisible(true);
        });
    }
}

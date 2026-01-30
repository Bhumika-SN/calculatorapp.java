import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CalculatorApp extends JFrame implements ActionListener {

    JTextField display;
    JButton add, sub, mul, div, equal, clear;
    JButton b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;

    double num1 = 0, num2 = 0;
    char operator;

    CalculatorApp() {
        // Frame
        setTitle("Simple Calculator");
        setSize(300, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // Buttons Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        // Buttons
        b0 = new JButton("0");
        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");
        equal = new JButton("=");
        clear = new JButton("C");

        // Add buttons to panel
        panel.add(b7); panel.add(b8); panel.add(b9); panel.add(add);
        panel.add(b4); panel.add(b5); panel.add(b6); panel.add(sub);
        panel.add(b1); panel.add(b2); panel.add(b3); panel.add(mul);
        panel.add(clear); panel.add(b0); panel.add(equal); panel.add(div);

        add(panel);

        // Action listeners
        JButton[] buttons = {
                b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,
                add,sub,mul,div,equal,clear
        };

        for (JButton btn : buttons) {
            btn.addActionListener(this);
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // Numbers
        if (e.getSource() == b0) display.setText(display.getText() + "0");
        if (e.getSource() == b1) display.setText(display.getText() + "1");
        if (e.getSource() == b2) display.setText(display.getText() + "2");
        if (e.getSource() == b3) display.setText(display.getText() + "3");
        if (e.getSource() == b4) display.setText(display.getText() + "4");
        if (e.getSource() == b5) display.setText(display.getText() + "5");
        if (e.getSource() == b6) display.setText(display.getText() + "6");
        if (e.getSource() == b7) display.setText(display.getText() + "7");
        if (e.getSource() == b8) display.setText(display.getText() + "8");
        if (e.getSource() == b9) display.setText(display.getText() + "9");

        // Operators
        if (e.getSource() == add) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        if (e.getSource() == sub) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        if (e.getSource() == mul) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        if (e.getSource() == div) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }

        // Equal
        if (e.getSource() == equal) {
            num2 = Double.parseDouble(display.getText());

            double result = 0;

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }

            display.setText(String.valueOf(result));
        }

        // Clear
        if (e.getSource() == clear) {
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}

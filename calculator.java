import java.awt.*;
import java.awt.event.*;

public class calculator extends Frame implements ActionListener {

    TextField tf;
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    calculator() {
        // Frame settings
        setTitle("CALCULATOR");
        setSize(300, 300);
        setLayout(null);
        setBackground(Color.cyan);

        // TextField (Display)
        tf = new TextField();
        tf.setBounds(50, 50, 200, 30);
        add(tf);

        // Buttons
        String buttons[] = {
                "1","2","3","+",
                "4","5","6","-",
                "7","8","9","*",
                "/","0","%","="
        };

        int x = 50, y = 100;

        for (int i = 0; i < buttons.length; i++) {
            Button b = new Button(buttons[i]);
            b.setBounds(x, y, 40, 30);
            add(b);
            b.addActionListener(this);

            x += 50;
            if ((i + 1) % 4 == 0) {
                x = 50;
                y += 40;
            }
        }

        // OFF Button
        Button off = new Button("OFF");
        off.setBounds(100, y, 80, 30);
        add(off);
        off.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String str = e.getActionCommand();

        // If number pressed
        if (str.matches("[0-9]")) {
            tf.setText(tf.getText() + str);
        }

        // If operator pressed
        else if (str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/") || str.equals("%")) {
            num1 = Double.parseDouble(tf.getText());
            operator = str.charAt(0);
            tf.setText("");
        }

        // If equals pressed
        else if (str.equals("=")) {
            num2 = Double.parseDouble(tf.getText());

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
                case '%': result = num1 % num2; break;
            }

            tf.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new calculator();
    }
}
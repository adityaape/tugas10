import javax.swing.*;
import java.awt.event.*;

public class AplikasiKalkulator extends JFrame {

    JTextField txtDisplay;
    double angka1, angka2, hasil;
    String operator;

    public AplikasiKalkulator() {
        setTitle("Aplikasi Kalkulator");
        setSize(420, 380);
        setLayout(null);

        txtDisplay = new JTextField();
        txtDisplay.setBounds(50, 20, 300, 35);
        add(txtDisplay);

        String buttons[] = {
                "7","8","9","+",
                "4","5","6","-",
                "1","2","3","*",
                ".","0","C","/",
                "=", "B"
        };

        int x = 50, y = 70;
        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.setBounds(x, y, 65, 40);
            add(btn);

            btn.addActionListener(e -> onClickButton(b));

            x += 70;
            if (x > 260) {
                x = 50;
                y += 50;
            }
        }
    }

    void onClickButton(String b) {
        switch (b) {
            case "C":
                txtDisplay.setText("");
                break;
            case "B":
                if (txtDisplay.getText().length() > 0)
                    txtDisplay.setText(txtDisplay.getText().substring(0, txtDisplay.getText().length() - 1));
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                angka1 = Double.parseDouble(txtDisplay.getText());
                operator = b;
                txtDisplay.setText("");
                break;
            case "=":
                angka2 = Double.parseDouble(txtDisplay.getText());
                switch (operator) {
                    case "+": hasil = angka1 + angka2; break;
                    case "-": hasil = angka1 - angka2; break;
                    case "*": hasil = angka1 * angka2; break;
                    case "/": hasil = angka1 / angka2; break;
                }
                txtDisplay.setText(String.valueOf(hasil));
                break;
            default:
                txtDisplay.setText(txtDisplay.getText() + b);
        }
    }

    public static void main(String[] args) {
        new AplikasiKalkulator().setVisible(true);
    }
}
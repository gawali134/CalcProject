

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Calculator extends JFrame {
    private JTextField display;
    private double accumulator = 0.0;
    private String pendingOp = "";
    private boolean typingNumber = false;
    private static final String CPP_EXEC = "cpp_calc.exe"; // must be in same folder

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(6,6));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.PLAIN, 30));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5,4,6,6));
        String[] keys = {
            "C","Back","+/-","/",
            "7","8","9","*",
            "4","5","6","-",
            "1","2","3","+",
            "0",".","=","Exit"
        };

        for (String k : keys) {
            JButton b = new JButton(k);
            b.setFont(new Font("Arial", Font.PLAIN, 20));
            b.addActionListener(e -> onPress(k));
            panel.add(b);
        }
        add(panel, BorderLayout.CENTER);
    }

    private void onPress(String key) {
        try {
            if (key.equals("Exit")) System.exit(0);

            if (key.equals("C")) {
                accumulator = 0;
                pendingOp = "";
                typingNumber = false;
                display.setText("0");
                return;
            }
            if (key.equals("Back")) {
                String s = display.getText();
                display.setText(s.length() > 1 ? s.substring(0, s.length()-1) : "0");
                return;
            }
            if ("0123456789".contains(key)) {
                if (!typingNumber || display.getText().equals("0")) display.setText(key);
                else display.setText(display.getText() + key);
                typingNumber = true;
                return;
            }
            if (key.equals(".")) {
                if (!display.getText().contains(".")) display.setText(display.getText() + ".");
                typingNumber = true;
                return;
            }
            if (key.equals("+/-")) {
                double v = Double.parseDouble(display.getText());
                display.setText(String.valueOf(-v));
                return;
            }
            if ("+-*/".contains(key)) {
                accumulator = Double.parseDouble(display.getText());
                pendingOp = key;
                typingNumber = false;
                return;
            }
            if (key.equals("=")) {
                double b = Double.parseDouble(display.getText());
                String result = computeWithCpp(pendingOp, accumulator, b);
                if (result == null || result.equals("ERROR")) display.setText("Error");
                else display.setText(result);
                typingNumber = false;
                pendingOp = "";
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    // Calls C++ exe and returns its first stdout line (trimmed) or null on error
    private String computeWithCpp(String opSymbol, double a, double b) {
        String op = switch(opSymbol) {
            case "+" -> "add";
            case "-" -> "sub";
            case "*" -> "mul";
            case "/" -> "div";
            default -> "";
        };
        if (op.isEmpty()) return null;

        try {
            ProcessBuilder pb = new ProcessBuilder(CPP_EXEC, op, String.valueOf(a), String.valueOf(b));
            pb.redirectErrorStream(true);
            Process p = pb.start();
            // wait up to 2 seconds (safety)
            boolean finished = p.waitFor(2, java.util.concurrent.TimeUnit.SECONDS);
            if (!finished) { p.destroyForcibly(); return null; }
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = br.readLine();
            return (line == null) ? null : line.trim();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator c = new Calculator();
            c.setVisible(true);
        });
    }
}


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ElectricityBill extends JFrame implements ActionListener {

    JLabel title, nameLabel, unitLabel;
    JTextField nameField, unitField;
    JButton calculateButton, clearButton;

    public ElectricityBill() {

        setTitle("Mayuri Rampure IT2376 C");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        title = new JLabel("Electricity Bill Calculator");
        title.setBounds(90, 20, 250, 30);
        add(title);

        nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(40, 80, 120, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(170, 80, 150, 25);
        add(nameField);

        unitLabel = new JLabel("Units Consumed:");
        unitLabel.setBounds(40, 120, 120, 25);
        add(unitLabel);

        unitField = new JTextField();
        unitField.setBounds(170, 120, 150, 25);
        add(unitField);

        calculateButton = new JButton("Calculate Bill");
        calculateButton.setBounds(50, 180, 130, 30);
        add(calculateButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(210, 180, 100, 30);
        add(clearButton);

        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculateButton) {

            String name = nameField.getText().trim();

            try {

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter customer name!");
                    return;
                }

                int units = Integer.parseInt(unitField.getText().trim());

                if (units < 0) {
                    JOptionPane.showMessageDialog(this,
                            "Units cannot be negative!");
                    return;
                }

                double bill;

                if (units <= 100) {
                    bill = units * 3;
                } else if (units <= 200) {
                    bill = (100 * 3) + (units - 100) * 5;
                } else {
                    bill = (100 * 3) + (100 * 5)
                            + (units - 200) * 7;
                }

                JOptionPane.showMessageDialog(this,
                        "Customer: " + name
                        + "\nUnits: " + units
                        + "\nTotal Bill: Rs. " + bill);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid numeric units!");
            }
        }

        if (e.getSource() == clearButton) {
            nameField.setText("");
            unitField.setText("");
        }
    }

    public static void main(String[] args) {
        new ElectricityBill();
    }
}

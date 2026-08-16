package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositButton, backButton;
    JLabel heading;
    String pin;

    Deposit(String pin) {

        this.pin = pin;

        setLayout(null);

        ImageIcon i1 = new ImageIcon("D:\\Bank_Management_System\\icons\\atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(960, 1080, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 960, 1080);
        add(image);

        heading = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        heading.setBounds(190, 350, 400, 35);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("System", Font.BOLD, 16));
        image.add(heading);

        amountField = new JTextField();
        amountField.setBounds(190, 420, 320, 30);
        amountField.setFont(new Font("Raleway", Font.BOLD, 22));
        image.add(amountField);

        depositButton = new JButton("DEPOSIT");
        depositButton.setBounds(390, 588, 150, 35);
        depositButton.addActionListener(this);
        image.add(depositButton);

        backButton = new JButton("BACK");
        backButton.setBounds(390, 633, 150, 35);
        backButton.addActionListener(this);
        image.add(backButton);

        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == depositButton) {

            String amount = amountField.getText().trim();

            if (amount.equals("")) {

                JOptionPane.showMessageDialog(null, "Please enter an amount.");
                return;
            }

            try {

                double amt = Double.parseDouble(amount);

                if (amt <= 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Amount must be greater than zero.");

                    return;
                }

                Date date = new Date();
                Conn c = new Conn();

                String query = "INSERT INTO bank VALUES('"
                        + pin
                        + "','"
                        + date
                        + "','Deposit','"
                        + amount
                        + "')";

                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " deposited successfully.");

                setVisible(false);
                new Transactions(pin).setVisible(true);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null, "Please enter a valid amount.");

            } catch (Exception e) {

                e.printStackTrace();
            }

        } else if (ae.getSource() == backButton) {

            setVisible(false);
            new Transactions(pin).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit("").setVisible(true);
    }
}
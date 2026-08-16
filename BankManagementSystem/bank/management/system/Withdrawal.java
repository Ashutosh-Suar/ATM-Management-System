package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdraw, back;

    String pin;

    Withdrawal(String pin) {

        this.pin = pin;

        setLayout(null);

        JLabel label = new JLabel("Enter Withdrawal Amount");
        label.setBounds(150, 100, 250, 30);
        add(label);

        amountField = new JTextField();
        amountField.setBounds(150, 150, 200, 30);
        add(amountField);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(150, 220, 100, 30);
        withdraw.addActionListener(this);
        add(withdraw);

        back = new JButton("Back");
        back.setBounds(270, 220, 100, 30);
        back.addActionListener(this);
        add(back);

        setSize(500, 400);
        setLocation(500, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdraw) {

            try {

                String amount = amountField.getText().trim();

                if (amount.equals("")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter an amount.");

                    return;
                }

                int withdrawalAmount = Integer.parseInt(amount);

                int balance = 0;

                Conn c = new Conn();

                String balanceQuery = "SELECT * FROM bank WHERE pin='"
                        + pin
                        + "'";

                ResultSet rs = c.s.executeQuery(balanceQuery);

                while (rs.next()) {

                    String type = rs.getString("type");

                    int transactionAmount = Integer.parseInt(
                            rs.getString("amount"));

                    if (type.equals("Deposit")) {

                        balance += transactionAmount;

                    } else if (type.equals("Withdrawal")) {

                        balance -= transactionAmount;
                    }
                }

                if (withdrawalAmount > balance) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Insufficient balance.\nCurrent balance: Rs. "
                                    + balance);

                    return;
                }

                String query = "INSERT INTO bank VALUES('"
                        + pin
                        + "','"
                        + new java.util.Date()
                        + "','Withdrawal','"
                        + withdrawalAmount
                        + "')";

                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(
                        null,
                        "Rs. "
                                + withdrawalAmount
                                + " withdrawn successfully.");

                setVisible(false);

                new Transactions(pin);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please enter a valid amount.");

            } catch (Exception e) {

                e.printStackTrace();
            }
        } else {

            setVisible(false);

            new Transactions(pin);
        }
    }
}
package bank.management.system;

import javax.swing.*;
import java.sql.*;

public class BalanceEnquiry {

    BalanceEnquiry(String pin) {

        try {

            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select * from bank where pin='"
                            + pin
                            + "'");

            int balance = 0;

            while (rs.next()) {

                if (rs.getString("type")
                        .equals("Deposit")) {

                    balance += Integer.parseInt(
                            rs.getString("amount"));

                } else {

                    balance -= Integer.parseInt(
                            rs.getString("amount"));
                }
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Current Balance = Rs. "
                            + balance);

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}
package bank.management.system;

import javax.swing.*;
import java.sql.*;

public class MiniStatement {

    MiniStatement(String pin) {

        try {

            StringBuilder statement = new StringBuilder();

            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select * from bank where pin='"
                            + pin
                            + "'");

            while (rs.next()) {

                statement.append(
                        rs.getString("date"))
                        .append("  ")
                        .append(rs.getString("type"))
                        .append("  ")
                        .append(rs.getString("amount"))
                        .append("\n");
            }

            JTextArea area = new JTextArea(statement.toString());

            JOptionPane.showMessageDialog(null, new JScrollPane(area));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
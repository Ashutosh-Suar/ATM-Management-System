package bank.management.system;

import javax.swing.*;

public class PinChange {

    PinChange(String oldPin) {

        String newPin =
                JOptionPane.showInputDialog(
                        null,
                        "Enter new PIN");

        if (newPin == null || newPin.trim().equals("")) {

            JOptionPane.showMessageDialog(
                    null,
                    "PIN cannot be empty.");

            return;
        }

        try {

            Conn c = new Conn();

            String query1 =
                    "UPDATE bank SET pin='"
                            + newPin
                            + "' WHERE pin='"
                            + oldPin
                            + "'";

            String query2 =
                    "UPDATE login SET pin='"
                            + newPin
                            + "' WHERE pin='"
                            + oldPin
                            + "'";

            int bankRows =
                    c.s.executeUpdate(query1);

            int loginRows =
                    c.s.executeUpdate(query2);

            System.out.println(
                    "Bank rows updated: "
                            + bankRows);

            System.out.println(
                    "Login rows updated: "
                            + loginRows);

            JOptionPane.showMessageDialog(
                    null,
                    "PIN changed successfully.");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
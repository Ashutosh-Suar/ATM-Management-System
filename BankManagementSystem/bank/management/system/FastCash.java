package bank.management.system;

import javax.swing.*;

public class FastCash {

    FastCash(String pin) {

        String amount = JOptionPane.showInputDialog("Enter amount");

        if (amount != null) {

            new Withdrawal(pin);
        }
    }
}
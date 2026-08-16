package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {

    JComboBox<String> religion, category, occupation, education, income;
    JTextField pan, aadhar;
    JRadioButton syes, sno, eyes, eno;
    JButton next;
    String formno;

    SignupTwo(String formno) {

        this.formno = formno;

        setTitle("NEW ACCOUNT APPLICATION - PAGE 2");
        setLayout(null);

        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        JLabel reli = new JLabel("Religion:");
        reli.setFont(new Font("Raleway", Font.BOLD, 20));
        reli.setBounds(100, 140, 200, 30);
        add(reli);

        String[] valReligion = {
                "Hindu",
                "Muslim",
                "Sikh",
                "Christian",
                "Other"
        };

        religion = new JComboBox<>(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel cat = new JLabel("Category:");
        cat.setFont(new Font("Raleway", Font.BOLD, 20));
        cat.setBounds(100, 190, 200, 30);
        add(cat);

        String[] valCategory = {
                "General",
                "OBC",
                "SC",
                "ST",
                "Other"
        };

        category = new JComboBox<>(valCategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel in = new JLabel("Income:");
        in.setFont(new Font("Raleway", Font.BOLD, 20));
        in.setBounds(100, 240, 200, 30);
        add(in);

        String[] incomeCategory = {
                "Null",
                "< 1,50,000",
                "< 2,50,000",
                "< 5,00,000",
                "Up to 10,00,000"
        };

        income = new JComboBox<>(incomeCategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);

        JLabel educational = new JLabel("Educational");
        educational.setFont(new Font("Raleway", Font.BOLD, 20));
        educational.setBounds(100, 290, 200, 30);
        add(educational);

        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 330, 200, 30);
        add(qualification);

        String[] educationValues = {
                "Non-Graduate",
                "Graduate",
                "Post-Graduate",
                "Doctorate",
                "Others"
        };

        education = new JComboBox<>(educationValues);
        education.setBounds(300, 330, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

        JLabel occ = new JLabel("Occupation:");
        occ.setFont(new Font("Raleway", Font.BOLD, 20));
        occ.setBounds(100, 390, 200, 30);
        add(occ);

        String[] occupationValues = {
                "Salaried",
                "Self-Employed",
                "Business",
                "Student",
                "Retired",
                "Others"
        };

        occupation = new JComboBox<>(occupationValues);
        occupation.setBounds(300, 390, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);

        JLabel panLabel = new JLabel("PAN Number:");
        panLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        panLabel.setBounds(100, 440, 200, 30);
        add(panLabel);

        pan = new JTextField();
        pan.setBounds(300, 440, 400, 30);
        add(pan);

        JLabel aadharLabel = new JLabel("Aadhar Number:");
        aadharLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        aadharLabel.setBounds(100, 490, 200, 30);
        add(aadharLabel);

        aadhar = new JTextField();
        aadhar.setBounds(300, 490, 400, 30);
        add(aadhar);

        JLabel seniorCitizen = new JLabel("Senior Citizen:");
        seniorCitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorCitizen.setBounds(100, 540, 200, 30);
        add(seniorCitizen);

        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 80, 30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(420, 540, 80, 30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(syes);
        bg1.add(sno);

        JLabel existing = new JLabel("Existing Account:");
        existing.setFont(new Font("Raleway", Font.BOLD, 20));
        existing.setBounds(100, 590, 200, 30);
        add(existing);

        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 80, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(420, 590, 80, 30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(eyes);
        bg2.add(eno);

        next = new JButton("Next");
        next.setBounds(620, 660, 80, 30);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 760);
        setResizable(false);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();

        String seniorCitizen = "";

        if (syes.isSelected()) {
            seniorCitizen = "Yes";
        } else if (sno.isSelected()) {
            seniorCitizen = "No";
        }

        String existingAccount = "";

        if (eyes.isSelected()) {
            existingAccount = "Yes";
        } else if (eno.isSelected()) {
            existingAccount = "No";
        }

        String span = pan.getText();
        String saadhar = aadhar.getText();

        try {

            Conn c = new Conn();

            String query = "INSERT INTO signuptwo (formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen, existingaccount) VALUES ('"
                    + formno + "','"
                    + sreligion + "','"
                    + scategory + "','"
                    + sincome + "','"
                    + seducation + "','"
                    + soccupation + "','"
                    + span + "','"
                    + saadhar + "','"
                    + seniorCitizen + "','"
                    + existingAccount + "')";

            c.s.executeUpdate(query);

            // Signup3 Object
            setVisible(false);
            new SignupThree(formno).setVisible(true);

            JOptionPane.showMessageDialog(null, "Details submitted successfully.");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        
        new SignupTwo("");
    }
}
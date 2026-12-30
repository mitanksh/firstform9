import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    RegistrationForm() {

        setTitle("Student Registration Form");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(110, 20, 250, 35);
        panel.add(title);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 90, 100, 25);
        panel.add(nameLabel);

        JTextField name = new JTextField();
        name.setBounds(160, 90, 200, 25);
        panel.add(name);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 140, 100, 25);
        panel.add(emailLabel);

        JTextField email = new JTextField();
        email.setBounds(160, 140, 200, 25);
        panel.add(email);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 190, 100, 25);
        panel.add(passwordLabel);

        JPasswordField password = new JPasswordField();
        password.setBounds(160, 190, 200, 25);
        panel.add(password);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 240, 100, 25);
        panel.add(genderLabel);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(160, 240, 70, 25);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(240, 240, 90, 25);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        panel.add(male);
        panel.add(female);

        JLabel cityLabel = new JLabel("City:");
        cityLabel.setBounds(50, 290, 100, 25);
        panel.add(cityLabel);

        String[] cities = {"Vadodara", "Ahmedabad", "Surat", "Rajkot"};
        JComboBox<String> city = new JComboBox<>(cities);
        city.setBounds(160, 290, 200, 25);
        panel.add(city);

        JButton register = new JButton("Register");
        register.setBounds(160, 350, 100, 35);
        panel.add(register);

        register.addActionListener(e -> {

            String userName = name.getText();
            String userEmail = email.getText();

            if (userName.isEmpty() || userEmail.isEmpty()
                    || password.getPassword().length == 0) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all required fields!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Registration Successful!\nWelcome " + userName);
            }
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
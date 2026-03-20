import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm {
    public static void main(String[] args) {
        // Create main frame
        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(9, 2, 10, 10));

        // Labels and Textboxes
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JLabel addressLabel = new JLabel("Address:");
        JTextArea addressArea = new JTextArea(3, 20);

        // Checkbox
        JCheckBox termsBox = new JCheckBox("I accept the Terms & Conditions");

        // Radio buttons (Gender)
        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton maleButton = new JRadioButton("Male");
        JRadioButton femaleButton = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        // Image (Logo or Icon)
        JLabel imageLabel = new JLabel(new ImageIcon("student.png"));
        // Replace "student.png" with a valid image file path

        // Submit Button
        JButton submitButton = new JButton("Register");

        // Status Label
        JLabel statusLabel = new JLabel("Fill the form and click Register");

        // Action Listener for Button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!termsBox.isSelected()) {
                    statusLabel.setText("Please accept Terms & Conditions!");
                } else {
                    String name = nameField.getText();
                    String email = emailField.getText();
                    String address = addressArea.getText();
                    String gender = maleButton.isSelected() ? "Male" :
                            femaleButton.isSelected() ? "Female" : "Not Selected";

                    statusLabel.setText("<html>Registered Successfully!<br>"
                            + "Name: " + name + "<br>"
                            + "Email: " + email + "<br>"
                            + "Gender: " + gender + "<br>"
                            + "Address: " + address + "</html>");
                }
            }
        });

        // Add components to frame
        frame.add(nameLabel); frame.add(nameField);
        frame.add(emailLabel); frame.add(emailField);
        frame.add(addressLabel); frame.add(addressArea);
        frame.add(genderLabel); frame.add(maleButton);
        frame.add(new JLabel("")); frame.add(femaleButton);
        frame.add(termsBox); frame.add(imageLabel);
        frame.add(submitButton); frame.add(statusLabel);

        frame.setVisible(true);
    }
}

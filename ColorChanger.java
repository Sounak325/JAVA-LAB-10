import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChanger {
    public static void main(String[] args) {
        // Create main frame
        JFrame frame = new JFrame("Color Selector");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel whose background will change
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // List box with color names
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        JList<String> colorList = new JList<>(colors);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Button
        JButton changeButton = new JButton("Apply Color");

        // Action listener for button
        changeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedColor = colorList.getSelectedValue();
                if (selectedColor != null) {
                    switch (selectedColor) {
                        case "Red": panel.setBackground(Color.RED); break;
                        case "Green": panel.setBackground(Color.GREEN); break;
                        case "Blue": panel.setBackground(Color.BLUE); break;
                        case "Yellow": panel.setBackground(Color.YELLOW); break;
                    }
                }
            }
        });

        // Add components
        panel.add(new JScrollPane(colorList), BorderLayout.CENTER);
        panel.add(changeButton, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }
}


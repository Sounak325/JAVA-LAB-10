import javax.swing.*;
import java.awt.BorderLayout;
public class SwingIntro {
public static void main(String [] args){
JFrame frame = new JFrame("My First Frame");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
JOptionPane.showMessageDialog(null,"4+2=6");
frame.getContentPane().setLayout(new BorderLayout());
frame.getContentPane().add(new JLabel("I Love Swing"),
BorderLayout.CENTER);
frame.pack();
frame.setVisible(true);
}
}
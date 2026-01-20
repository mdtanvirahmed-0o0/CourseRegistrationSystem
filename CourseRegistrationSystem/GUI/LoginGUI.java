package GUI;
import javax.swing.*;
import java.awt.*;


public class LoginGUI extends JFrame {
private JTextField tfId;
private JPasswordField pfPassword;


public LoginGUI() {
 setTitle("Registration");
 setSize(350, 200);
 setLocationRelativeTo(null);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
 panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
 panel.add(new JLabel("ID:"));
 
 tfId = new JTextField();
 panel.add(tfId);
 panel.add(new JLabel("Password:"));
 
 pfPassword = new JPasswordField();
 panel.add(pfPassword);
 JButton btnEnter = new JButton("Enter");

panel.add(new JLabel(""));
panel.add(btnEnter);
add(panel);

 btnEnter.addActionListener(e -> openMainPage());
 pfPassword.addActionListener(e -> openMainPage());
 setVisible(true);}
 
 
private void openMainPage() {
  new CourseRegistrationSystemGUI();
    dispose();}
	}

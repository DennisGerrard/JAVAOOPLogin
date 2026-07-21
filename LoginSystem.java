import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginSystem extends JFrame {
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnReset;
    private JLabel lblUsername;
    private JLabel lblPassword;

    public LoginSystem() {
        // frame window
        setTitle("Login System");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); 

        // Userme label
        lblUsername = new JLabel("User Name");
        lblUsername.setBounds(50, 40, 100, 30);
        add(lblUsername);

        // Username Txt Field
        txtUsername = new JTextField();
        txtUsername.setBounds(150, 40, 180, 30);
        add(txtUsername);

        // Password ''''''
        lblPassword = new JLabel("Password");
        lblPassword.setBounds(50, 90, 100, 30);
        add(lblPassword);

        // Password Inptfield
        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 90, 180, 30);
        add(txtPassword);

        // Logn Button
        btnLogin = new JButton("Login");
        btnLogin.setBounds(50, 150, 100, 35);
        btnLogin.setBackground(Color.GREEN);
        btnLogin.setForeground(Color.BLACK);
        add(btnLogin);

        // reset btton
        btnReset = new JButton("Reset");
        btnReset.setBounds(180, 150, 100, 35);
        btnReset.setBackground(Color.CYAN);
        btnReset.setForeground(Color.BLACK);
        add(btnReset);

        // Action Listener 4 Login Verfction
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                // Condition check
                if (username.equals("WAINAINA") && password.equals("password123")) {
                    JOptionPane.showMessageDialog(LoginSystem.this, 
                            "Login Successful", 
                            "Message", 
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(LoginSystem.this, 
                            "Incorrect username or password", 
                            "Message", 
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action Listener for Reset 
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtUsername.setText("");
                txtPassword.setText("");
                txtUsername.requestFocus();
            }
        });
    }

    public static void main(String[] args) {
        // Run UI 
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginSystem().setVisible(true);
            }
        });
    }
}

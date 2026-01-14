package GUI;

import Entity.User;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.MalformedURLException;

public class LoginWindow extends JFrame {
    private final JTextField idField;
    private final JPasswordField passwordField;

    public LoginWindow() {
        setTitle("Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Toolbar ---
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        JButton btnLogin = new JButton("Login", getIcon("icons/login.png"));
        toolBar.add(btnLogin);
        add(toolBar, BorderLayout.NORTH);

        // --- Form ---
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        inputPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        inputPanel.add(passwordField);
        add(inputPanel, BorderLayout.CENTER);

        getRootPane().setDefaultButton(btnLogin);

        btnLogin.addActionListener(_ -> {
            if (User.checkUser(idField.getText(), new String(passwordField.getPassword()))) {
                this.dispose();
                new MainWindow().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Login errato", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
    }

    private ImageIcon getIcon(String path) {
        File file = new File(path);
        try {
            java.net.URL imgURL = file.toURI().toURL();
            return new ImageIcon(imgURL);
        } catch (MalformedURLException e) {
            return null;
        }
    }
}
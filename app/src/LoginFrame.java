import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("E-Learning Login");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(245, 245, 250));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(8, 10, 8, 10);
        gc.fill = GridBagConstraints.HORIZONTAL;

        // ===== TITRE =====
        JLabel titleLabel = new JLabel("E-Learning Platform", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 17));
        titleLabel.setForeground(new Color(45, 62, 80));
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2;
        add(titleLabel, gc);

        JSeparator sep = new JSeparator();
        gc.gridy = 1; add(sep, gc);
        gc.gridwidth = 1;

        // ===== USERNAME =====
        JLabel userLabel = new JLabel("Username :");
        userLabel.setFont(new Font("Arial", Font.BOLD, 13));
        gc.gridx = 0; gc.gridy = 2; add(userLabel, gc);

        JTextField userField = new JTextField(15);
        userField.setFont(new Font("Arial", Font.PLAIN, 13));
        userField.setPreferredSize(new Dimension(200, 30));
        gc.gridx = 1; gc.gridy = 2; add(userField, gc);

        // ===== PASSWORD =====
        JLabel passLabel = new JLabel("Password :");
        passLabel.setFont(new Font("Arial", Font.BOLD, 13));
        gc.gridx = 0; gc.gridy = 3; add(passLabel, gc);

        JPasswordField passField = new JPasswordField(15);
        passField.setFont(new Font("Arial", Font.PLAIN, 13));
        passField.setPreferredSize(new Dimension(200, 30));
        passField.setEchoChar('*');
        gc.gridx = 1; gc.gridy = 3; add(passField, gc);

        // ===== MESSAGE ERREUR =====
        JLabel errorLabel = new JLabel(" ", SwingConstants.CENTER);
        errorLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        errorLabel.setForeground(Color.RED);
        gc.gridx = 0; gc.gridy = 4; gc.gridwidth = 2;
        add(errorLabel, gc);
        gc.gridwidth = 1;

        // ===== BOUTON LOGIN =====
        JButton btnLogin = new JButton("Se connecter");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gc.gridx = 0; gc.gridy = 5; gc.gridwidth = 2;
        add(btnLogin, gc);

        // ===== HINT comptes de test =====
        JLabel hintLabel = new JLabel("Test : teacher1/1234  ou  teacher2/1234", SwingConstants.CENTER);
        hintLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        hintLabel.setForeground(Color.GRAY);
        gc.gridy = 6; add(hintLabel, gc);

        // ============================================================
        //  ACTION LOGIN — CORRECTION PRINCIPALE
        // ============================================================
        ActionListener loginAction = e -> {

            // 1. Lire username (trim pour enlever espaces accidentels)
            String username = userField.getText().trim();

            // 2. Lire password CORRECTEMENT via getPassword()
            char[] passwordChars = passField.getPassword();
            String password = new String(passwordChars);
            java.util.Arrays.fill(passwordChars, '\0'); // effacer la memoire

            // 3. Debug console NetBeans
            System.out.println("=================================");
            System.out.println("Username : [" + username + "]");
            System.out.println("Password : [" + password + "]");
            System.out.println("Longueur password : " + password.length());
            System.out.println("=================================");

            // 4. Verification champs vides
            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Veuillez remplir tous les champs !");
                return;
            }

            // 5. Validation
            User user = DataManager.getInstance().validateLogin(username, password);

            if (user != null) {
                // SUCCES — ouvrir le Dashboard
                System.out.println("Connexion reussie : " + user.getFullName());
                dispose();

                SwingUtilities.invokeLater(() -> {
                    new DashboardFrame(user).setVisible(true);
                });

            } else {
                // ECHEC — afficher erreur et VIDER le champ password
                System.out.println("Echec connexion");
                errorLabel.setText("Username ou password incorrect !");

                // IMPORTANT : vider et redonner le focus
                passField.setText("");
                passField.requestFocus();
            }
        };

        // Declenchement avec bouton OU touche Entree
        btnLogin.addActionListener(loginAction);
        passField.addActionListener(loginAction);
        userField.addActionListener(loginAction);
    }
}

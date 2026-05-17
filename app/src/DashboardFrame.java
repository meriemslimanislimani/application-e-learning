import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {

    private User currentUser;

    public DashboardFrame(User user) {
        this.currentUser = user;

        setTitle("E-Learning — Bienvenue " + user.getFullName());
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(45, 62, 80));
        header.setPreferredSize(new Dimension(0, 60));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel titleLbl = new JLabel("E-Learning Platform");
        titleLbl.setFont(new Font("Arial", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE);

        JLabel userLbl = new JLabel("Connecte : " + user.getFullName() + " (" + user.getUsername() + ")");
        userLbl.setFont(new Font("Arial", Font.PLAIN, 12));
        userLbl.setForeground(new Color(180, 210, 240));

        JButton btnLogout = new JButton("Deconnexion");
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> {
            dispose();
            SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
        });

        header.add(titleLbl, BorderLayout.WEST);
        header.add(userLbl, BorderLayout.CENTER);
        header.add(btnLogout, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ===== ONGLETS =====
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 13));

        tabs.addTab("Cours disponibles", buildCoursPanel());
        tabs.addTab("Ajouter un cours",  buildAjouterPanel(tabs));
        tabs.addTab("Utilisateurs",       buildUsersPanel());

        add(tabs, BorderLayout.CENTER);
    }

    // ===== LISTE DES COURS =====
    private JPanel buildCoursPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] cols = {"Titre", "Description", "Formateur"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Course> courses = DataManager.getInstance().getAllCourses();
        if (courses.isEmpty()) {
            model.addRow(new Object[]{"Aucun cours", "Ajoutez des cours via l'onglet Ajouter", ""});
        } else {
            for (Course c : courses) {
                model.addRow(new Object[]{c.getTitle(), c.getDescription(), c.getTeacher()});
            }
        }

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 152, 219));
        table.getTableHeader().setForeground(Color.WHITE);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel info = new JLabel("Total : " + courses.size() + " cours");
        info.setFont(new Font("Arial", Font.ITALIC, 12));
        info.setForeground(Color.GRAY);
        panel.add(info, BorderLayout.SOUTH);

        return panel;
    }

    // ===== AJOUTER UN COURS =====
    private JPanel buildAjouterPanel(JTabbedPane tabs) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(8, 8, 8, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("Ajouter un nouveau cours");
        heading.setFont(new Font("Arial", Font.BOLD, 15));
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2;
        panel.add(heading, gc);
        gc.gridwidth = 1;

        gc.gridx = 0; gc.gridy = 1; panel.add(new JLabel("Titre :"), gc);
        JTextField titreField = new JTextField(20);
        gc.gridx = 1; gc.gridy = 1; panel.add(titreField, gc);

        gc.gridx = 0; gc.gridy = 2; panel.add(new JLabel("Description :"), gc);
        JTextField descField = new JTextField(20);
        gc.gridx = 1; gc.gridy = 2; panel.add(descField, gc);

        gc.gridx = 0; gc.gridy = 3; panel.add(new JLabel("Formateur :"), gc);
        JTextField teacherField = new JTextField(currentUser.getFullName());
        teacherField.setEditable(false);
        teacherField.setBackground(new Color(240, 240, 240));
        gc.gridx = 1; gc.gridy = 3; panel.add(teacherField, gc);

        JLabel feedback = new JLabel(" ", SwingConstants.CENTER);
        feedback.setFont(new Font("Arial", Font.ITALIC, 12));

        JButton btnAjouter = new JButton("Enregistrer le cours");
        btnAjouter.setFont(new Font("Arial", Font.BOLD, 13));
        btnAjouter.setBackground(new Color(39, 174, 96));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);

        btnAjouter.addActionListener(e -> {
            String titre = titreField.getText().trim();
            String desc  = descField.getText().trim();

            if (titre.isEmpty() || desc.isEmpty()) {
                feedback.setForeground(Color.RED);
                feedback.setText("Veuillez remplir tous les champs !");
                return;
            }

            DataManager.getInstance().addCourse(new Course(titre, desc, currentUser.getFullName()));
            feedback.setForeground(new Color(39, 174, 96));
            feedback.setText("Cours \"" + titre + "\" ajoute avec succes !");
            titreField.setText("");
            descField.setText("");
            tabs.setComponentAt(0, buildCoursPanel());
        });

        gc.gridx = 0; gc.gridy = 4; gc.gridwidth = 2; panel.add(btnAjouter, gc);
        gc.gridy = 5; panel.add(feedback, gc);

        return panel;
    }

    // ===== UTILISATEURS =====
    private JPanel buildUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] cols = {"Username", "Nom complet"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        for (User u : DataManager.getInstance().getUsers()) {
            model.addRow(new Object[]{u.getUsername(), u.getFullName()});
        }

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 152, 219));
        table.getTableHeader().setForeground(Color.WHITE);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
}

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.*;

public class Register extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmField;

    public Register() {
        setTitle("Register - Modern Design");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);
        setMinimumSize(new Dimension(800, 450));

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Left panel - Branding
        JPanel leftPanel = createLeftPanel();
        mainPanel.add(leftPanel, BorderLayout.WEST);

        // Right panel - Form
        JPanel rightPanel = createRegisterForm();
        mainPanel.add(new JScrollPane(rightPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createLeftPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Gradient from #f093fb to #f5576c
                Color color1 = new Color(240, 147, 251);
                Color color2 = new Color(245, 87, 108);
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(450, 750));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 40, 20, 40);

        JLabel welcomeLabel = new JLabel("Tạo Tài Khoản");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcomeLabel.setForeground(Color.WHITE);
        panel.add(welcomeLabel, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(30, 40, 30, 40);
        JSeparator separator = new JSeparator();
        separator.setPreferredSize(new Dimension(100, 2));
        separator.setForeground(Color.WHITE);
        panel.add(separator, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(30, 40, 20, 40);
        JLabel descLabel = new JLabel("<html><center>Tham gia cộng đồng<br>của chúng tôi ngay hôm nay</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(new Color(255, 255, 255, 200));
        panel.add(descLabel, gbc);

        return panel;
    }

    private JPanel createRegisterForm() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(248, 249, 250));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(40, 50, 50, 50));

        // Title
        JLabel titleLabel = new JLabel("Đăng Ký Tài Khoản");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(51, 51, 51));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        emailLabel.setForeground(new Color(102, 102, 102));
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(emailLabel);

        emailField = createStyledTextField("Nhập email của bạn");
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(15));

        // Password
        JLabel passwordLabel = new JLabel("Mật khẩu");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passwordLabel.setForeground(new Color(102, 102, 102));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(passwordLabel);

        passwordField = createStyledPasswordField("Nhập mật khẩu");
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(12));

        // Confirm Password
        JLabel confirmLabel = new JLabel("Xác nhận mật khẩu");
        confirmLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        confirmLabel.setForeground(new Color(102, 102, 102));
        confirmLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(confirmLabel);

        confirmField = createStyledPasswordField("Xác nhận mật khẩu");
        confirmField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panel.add(confirmField);
        panel.add(Box.createVerticalStrut(15));

        // Register button
        JButton registerButton = new JButton("Đăng Ký");
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBackground(new Color(240, 147, 251));
        registerButton.setFocusPainted(false);
        registerButton.setBorder(new LineBorder(new Color(240, 147, 251), 0, true));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                registerButton.setBackground(new Color(215, 109, 234));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                registerButton.setBackground(new Color(240, 147, 251));
            }
        });

        registerButton.addActionListener(e -> {
            String email = emailField.getText();
            String password = String.valueOf(passwordField.getPassword());
            String confirmPassword = String.valueOf(confirmField.getPassword());

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                showAlert("Lỗi", "Vui lòng điền tất cả các trường!");
            } else if (!email.contains("@")) {
                showAlert("Lỗi", "Email không hợp lệ!");
            } else if (password.length() < 6) {
                showAlert("Lỗi", "Mật khẩu phải có ít nhất 6 ký tự!");
            } else if (!password.equals(confirmPassword)) {
                showAlert("Lỗi", "Mật khẩu không khớp!");
            } else {
                // Lưu vào database
                if (saveUserToDB(email, password)) {
                    showAlert("Thành công", "Đăng ký thành công!");
                    emailField.setText("");
                    passwordField.setText("");
                    confirmField.setText("");
                } else {
                    showAlert("Lỗi", "Email đã tồn tại hoặc lỗi database!");
                }
            }
        });

        panel.add(registerButton);
        panel.add(Box.createVerticalStrut(12));

        // Sign in link
        JPanel signInBox = new JPanel();
        signInBox.setOpaque(false);
        JLabel signInLabel = new JLabel("Đã có tài khoản? ");
        signInLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        signInLabel.setForeground(new Color(102, 102, 102));
        signInBox.add(signInLabel);

        JButton signInLink = new JButton("Đăng nhập");
        signInLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        signInLink.setForeground(new Color(245, 87, 108));
        signInLink.setBackground(new Color(248, 249, 250));
        signInLink.setBorder(null);
        signInLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signInLink.addActionListener(e -> {
            Login login = new Login();
        });
        signInBox.add(signInLink);

        panel.add(signInBox);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
        field.setForeground(new Color(153, 153, 153));
        field.setCaretColor(Color.BLACK);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
                field.setBorder(new LineBorder(new Color(245, 87, 108), 2, true));
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(new Color(153, 153, 153));
                }
                field.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
            }
        });

        return field;
    }

    private JPasswordField createStyledPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField(placeholder);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
        field.setForeground(new Color(153, 153, 153));
        field.setCaretColor(Color.BLACK);
        field.setEchoChar('\0');

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•');
                }
                field.setBorder(new LineBorder(new Color(245, 87, 108), 2, true));
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(field.getPassword()).isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(new Color(153, 153, 153));
                    field.setEchoChar('\0');
                }
                field.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
            }
        });

        return field;
    }

    private void showAlert(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // Lưu user vào database
    private boolean saveUserToDB(String email, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                showAlert("Lỗi", "Không thể kết nối database!");
                return false;
            }

            // Kiểm tra email đã tồn tại chưa
            String checkQuery = "SELECT Email FROM Users WHERE Email = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                showAlert("Lỗi", "Email này đã được đăng ký!");
                checkStmt.close();
                return false;
            }
            checkStmt.close();

            // Insert user mới
            String insertQuery = "INSERT INTO Users (Email, Password, CreatedAt) VALUES (?, ?, GETDATE())";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, email);
            insertStmt.setString(2, password);

            int result = insertStmt.executeUpdate();
            insertStmt.close();

            return result > 0;

        } catch (SQLException ex) {
            showAlert("Lỗi Database", "Lỗi: " + ex.getMessage());
            ex.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Register());
    }
}

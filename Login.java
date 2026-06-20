import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.*;

public class Login extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JCheckBox rememberMe;

    public Login() {
        setTitle("Login - Modern Design");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setMinimumSize(new Dimension(800, 550));

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Left panel - Branding
        JPanel leftPanel = createLeftPanel();
        mainPanel.add(leftPanel, BorderLayout.WEST);

        // Right panel - Form
        JPanel rightPanel = createLoginForm();
        mainPanel.add(rightPanel, BorderLayout.CENTER);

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

                // Gradient from #667eea to #764ba2
                Color color1 = new Color(102, 126, 234);
                Color color2 = new Color(118, 75, 162);
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(450, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 40, 20, 40);

        JLabel welcomeLabel = new JLabel("Chào mừng bạn");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcomeLabel.setForeground(Color.WHITE);
        panel.add(welcomeLabel, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(30, 40, 30, 40);
        JSeparator separator = new JSeparator();
        separator.setPreferredSize(new Dimension(100, 2));
        separator.setForeground(Color.WHITE);
        separator.setBackground(Color.WHITE);
        panel.add(separator, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(30, 40, 20, 40);
        JLabel descLabel = new JLabel("<html><center>Đăng nhập để truy cập<br>tài khoản của bạn</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(new Color(255, 255, 255, 200));
        panel.add(descLabel, gbc);

        return panel;
    }

    private JPanel createLoginForm() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(248, 249, 250));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(60, 50, 50, 50));

        // Title
        JLabel titleLabel = new JLabel("Đăng Nhập");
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
        emailField.setPreferredSize(new Dimension(300, 45));
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(15));

        // Password
        JLabel passwordLabel = new JLabel("Mật khẩu");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passwordLabel.setForeground(new Color(102, 102, 102));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(passwordLabel);

        passwordField = new JPasswordField("Nhập mật khẩu");
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(300, 45));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        passwordField.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
        passwordField.setForeground(Color.BLACK);
        passwordField.setCaretColor(Color.BLACK);
        passwordField.setText("Nhập mật khẩu");
        passwordField.setForeground(new Color(153, 153, 153));

        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals("Nhập mật khẩu")) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                }
                passwordField.setBorder(new LineBorder(new Color(102, 126, 234), 2, true));
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).isEmpty()) {
                    passwordField.setText("Nhập mật khẩu");
                    passwordField.setForeground(new Color(153, 153, 153));
                }
                passwordField.setBorder(new LineBorder(new Color(224, 224, 224), 1, true));
            }
        });

        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(12));

        // Remember me & Forgot password
        JPanel rememberForgotBox = new JPanel(new BorderLayout());
        rememberForgotBox.setOpaque(false);
        rememberForgotBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

        rememberMe = new JCheckBox("Nhớ tôi");
        rememberMe.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rememberMe.setForeground(new Color(102, 102, 102));
        rememberMe.setOpaque(false);
        rememberForgotBox.add(rememberMe, BorderLayout.WEST);

        JButton forgotButton = new JButton("Quên mật khẩu?");
        forgotButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotButton.setForeground(new Color(102, 126, 234));
        forgotButton.setBackground(new Color(248, 249, 250));
        forgotButton.setBorder(null);
        forgotButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        forgotButton.addActionListener(
                e -> showAlert("Đặt lại mật khẩu", "Liên kết đặt lại mật khẩu đã được gửi tới email của bạn."));
        rememberForgotBox.add(forgotButton, BorderLayout.EAST);

        panel.add(rememberForgotBox);
        panel.add(Box.createVerticalStrut(20));

        // Login button
        JButton loginButton = new JButton("Đăng Nhập");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(102, 126, 234));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(new LineBorder(new Color(102, 126, 234), 0, true));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setPreferredSize(new Dimension(300, 45));
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(85, 104, 211));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(102, 126, 234));
            }
        });

        loginButton.addActionListener(e -> {
            String email = emailField.getText();
            String password = String.valueOf(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty() || password.equals("Nhập mật khẩu")) {
                showAlert("Lỗi", "Vui lòng nhập email và mật khẩu!");
            } else if (!email.contains("@")) {
                showAlert("Lỗi", "Email không hợp lệ!");
            } else {
                // Verify từ database (trả về userId nếu OK)
                int userId = verifyUserFromDB(email, password);
                if (userId > 0) {
                    showAlert("Thành công", "Đăng nhập thành công!");
                    SwingUtilities.invokeLater(() -> new MainUI(userId));
                    dispose();
                } else {
                    showAlert("Lỗi", "Email hoặc mật khẩu không chính xác!");
                }
            }
        });

        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(20));

        // Sign up link
        JPanel signUpBox = new JPanel();
        signUpBox.setOpaque(false);
        JLabel signUpLabel = new JLabel("Bạn chưa có tài khoản? ");
        signUpLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        signUpLabel.setForeground(new Color(102, 102, 102));
        signUpBox.add(signUpLabel);

        JButton signUpLink = new JButton("Đăng ký ngay");
        signUpLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        signUpLink.setForeground(new Color(102, 126, 234));
        signUpLink.setBackground(new Color(248, 249, 250));
        signUpLink.setBorder(null);
        signUpLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUpLink.addActionListener(e -> {
            Register register = new Register();
        });
        signUpBox.add(signUpLink);

        panel.add(signUpBox);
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
                field.setBorder(new LineBorder(new Color(102, 126, 234), 2, true));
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

    private void showAlert(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // Verify user từ database
    // Trả về userId (>0) nếu xác thực thành công, <=0 nếu thất bại
    private int verifyUserFromDB(String email, String password) {
        String query = "SELECT UserID, Password FROM Users WHERE Email = ?";
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                showAlert("Lỗi", "Không thể kết nối database!");
                return -1;
            }

            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("Password");
                if (password.equals(storedPassword)) {
                    return rs.getInt("UserID");
                } else {
                    return -1;
                }
            }

            pstmt.close();
        } catch (SQLException ex) {
            showAlert("Lỗi Database", "Lỗi: " + ex.getMessage());
            ex.printStackTrace();
        }
        return -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
}

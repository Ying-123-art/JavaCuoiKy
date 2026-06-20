import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ProfileUI extends JFrame {
    private User user;
    private UserProfile profile;
    private List<Post> posts;
    private JPanel root;
    private JComponent mainPanel;

    public ProfileUI(int userId) {
        this.user = UserDAO.findById(userId);
        this.profile = UserProfileDAO.findByUserId(userId);
        this.posts = PostDAO.findByUserId(userId);
        initUI();
    }

    private void initUI() {
        setTitle("Trang cá nhân");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        root.add(createHeader(), BorderLayout.NORTH);
        mainPanel = createMainPanel();
        root.add(mainPanel, BorderLayout.CENTER);

        add(root);
        setVisible(true);
    }

    private JComponent createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(255, 140, 0));
        header.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel title = new JLabel("Trang cá nhân", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);

        JLabel badge = new JLabel(user == null ? "Khách" : user.email, SwingConstants.RIGHT);
        badge.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        badge.setForeground(Color.WHITE);
        right.add(badge);

        JButton editProfileBtn = new JButton("Cập nhật thông tin");
        editProfileBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        editProfileBtn.setBackground(Color.WHITE);
        editProfileBtn.setForeground(new Color(80, 80, 80));
        editProfileBtn.setFocusPainted(false);
        editProfileBtn.addActionListener(e -> openProfileForm());
        right.add(editProfileBtn);

        header.add(right, BorderLayout.EAST);

        return header;
    }

    private JComponent createMainPanel() {
        JPanel main = new JPanel(new BorderLayout(16, 16));
        main.setBorder(new EmptyBorder(16, 16, 16, 16));
        main.setBackground(Color.WHITE);

        main.add(createProfileCard(), BorderLayout.WEST);
        main.add(createPostsPanel(), BorderLayout.CENTER);

        return main;
    }

    private void openProfileForm() {
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Bạn cần đăng nhập để cập nhật thông tin.", "Chưa đăng nhập",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        ProfileFormDialog dialog = new ProfileFormDialog(this, profile, user.id);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            profile = UserProfileDAO.findByUserId(user.id);
            refreshProfileView();
        }
    }

    private void refreshProfileView() {
        root.remove(mainPanel);
        mainPanel = createMainPanel();
        root.add(mainPanel, BorderLayout.CENTER);
        root.revalidate();
        root.repaint();
    }

    private JComponent createProfileCard() {
        JPanel card = new JPanel();
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(
                new CompoundBorder(new LineBorder(new Color(220, 220, 220), 1), new EmptyBorder(16, 16, 16, 16)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(320, 0));

        JLabel heading = new JLabel("Thông tin tài khoản");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(heading);
        card.add(Box.createVerticalStrut(12));

        if (profile == null) {
            JLabel error = new JLabel("Người dùng không tồn tại hoặc chưa đăng nhập.");
            error.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            error.setForeground(new Color(120, 120, 120));
            error.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(error);
            return card;
        }

        card.add(createInfoLabel("Họ và tên", profile.fullName != null ? profile.fullName : "-"));
        card.add(createInfoLabel("Email", profile.email != null ? profile.email : "-"));
        card.add(createInfoLabel("Số điện thoại", profile.phoneNumber != null ? profile.phoneNumber : "-"));
        card.add(createInfoLabel("Địa chỉ", profile.address != null ? profile.address : "-"));
        card.add(createInfoLabel("Quê quán", profile.hometown != null ? profile.hometown : "-"));
        card.add(createInfoLabel("Tuổi", profile.age > 0 ? String.valueOf(profile.age) : "-"));
        card.add(createInfoLabel("Số bài đã đăng", String.valueOf(posts.size())));

        JButton updateBtn = new JButton(profile.profileId > 0 ? "Sửa thông tin" : "Thêm thông tin");
        updateBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        updateBtn.setBackground(new Color(255, 255, 255));
        updateBtn.setForeground(new Color(50, 50, 50));
        updateBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        updateBtn.addActionListener(e -> openProfileForm());
        card.add(Box.createVerticalStrut(12));
        card.add(updateBtn);

        return card;
    }

    private JComponent createInfoLabel(String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        JLabel name = new JLabel(label + ":");
        name.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        row.add(name, BorderLayout.WEST);
        row.add(val, BorderLayout.EAST);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setBorder(new EmptyBorder(4, 0, 4, 0));
        return row;
    }

    private JComponent createPostsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("Bài viết đã đăng");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setBorder(new EmptyBorder(0, 0, 12, 0));
        panel.add(heading, BorderLayout.NORTH);

        DefaultListModel<Post> model = new DefaultListModel<>();
        for (Post p : posts) {
            model.addElement(p);
        }

        JList<Post> list = new JList<>(model);
        list.setCellRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                Post post = (Post) value;
                JPanel panel = new JPanel(new BorderLayout(6, 6));
                panel.setBorder(new EmptyBorder(8, 8, 8, 8));
                panel.setBackground(isSelected ? new Color(220, 230, 250) : new Color(245, 245, 245));

                JLabel title = new JLabel(post.title);
                title.setFont(new Font("Segoe UI", Font.BOLD, 14));
                JLabel meta = new JLabel(post.getFormattedDate());
                meta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                meta.setForeground(new Color(120, 120, 120));

                panel.add(title, BorderLayout.NORTH);
                panel.add(meta, BorderLayout.SOUTH);
                return panel;
            }
        });
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel detail = new JPanel(new BorderLayout());
        detail.setBackground(Color.WHITE);
        detail.setBorder(
                new CompoundBorder(new LineBorder(new Color(220, 220, 220), 1), new EmptyBorder(16, 16, 16, 16)));
        JLabel prompt = new JLabel("Chọn bài ở bên trái để xem chi tiết", SwingConstants.CENTER);
        prompt.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        prompt.setForeground(new Color(120, 120, 120));
        detail.add(prompt, BorderLayout.CENTER);

        list.addListSelectionListener(e -> {
            Post selected = list.getSelectedValue();
            detail.removeAll();
            if (selected == null) {
                detail.add(prompt, BorderLayout.CENTER);
            } else {
                JPanel top = new JPanel(new BorderLayout());
                top.setOpaque(false);
                JLabel title = new JLabel(selected.title);
                title.setFont(new Font("Segoe UI", Font.BOLD, 18));
                top.add(title, BorderLayout.NORTH);
                JLabel meta = new JLabel(selected.getFormattedDate());
                meta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                meta.setForeground(new Color(120, 120, 120));
                top.add(meta, BorderLayout.SOUTH);

                JTextArea content = new JTextArea(selected.description);
                content.setWrapStyleWord(true);
                content.setLineWrap(true);
                content.setEditable(false);
                content.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                content.setBackground(Color.WHITE);
                JScrollPane scroll = new JScrollPane(content);
                scroll.setBorder(null);

                detail.add(top, BorderLayout.NORTH);
                detail.add(scroll, BorderLayout.CENTER);
            }
            detail.revalidate();
            detail.repaint();
        });

        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(new CompoundBorder(new LineBorder(new Color(220, 220, 220), 1), new EmptyBorder(8, 8, 8, 8)));

        panel.add(scroll, BorderLayout.WEST);
        panel.add(detail, BorderLayout.CENTER);

        scroll.setPreferredSize(new Dimension(360, 0));

        return panel;
    }

    private class ProfileFormDialog extends JDialog {
        private final JTextField fullNameField = new JTextField(24);
        private final JTextField phoneField = new JTextField(24);
        private final JTextField emailField = new JTextField(24);
        private final JTextField addressField = new JTextField(24);
        private final JTextField hometownField = new JTextField(24);
        private final JTextField ageField = new JTextField(6);
        private final JTextField avatarField = new JTextField(24);
        private boolean saved = false;
        private UserProfile result;

        ProfileFormDialog(Frame owner, UserProfile current, int userId) {
            super(owner, true);
            setTitle(current == null ? "Thêm thông tin cá nhân" : "Chỉnh sửa thông tin cá nhân");
            setSize(520, 460);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout());

            if (current != null) {
                fullNameField.setText(current.fullName);
                phoneField.setText(current.phoneNumber);
                emailField.setText(current.email);
                addressField.setText(current.address);
                hometownField.setText(current.hometown);
                ageField.setText(current.age > 0 ? String.valueOf(current.age) : "");
                avatarField.setText(current.avatarUrl);
                result = current;
            } else {
                result = new UserProfile(0, "", "", user.email, "", "", 0, userId, "");
                emailField.setText(user.email);
            }

            add(createFormPanel(), BorderLayout.CENTER);
            add(createButtonPanel(userId), BorderLayout.SOUTH);
        }

        private JPanel createFormPanel() {
            JPanel panel = new JPanel();
            panel.setBorder(new EmptyBorder(16, 16, 16, 16));
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(Color.WHITE);

            panel.add(createFieldRow("Họ và tên", fullNameField));
            panel.add(createFieldRow("Số điện thoại", phoneField));
            panel.add(createFieldRow("Email", emailField));
            panel.add(createFieldRow("Địa chỉ", addressField));
            panel.add(createFieldRow("Quê quán", hometownField));
            panel.add(createFieldRow("Tuổi", ageField));
            panel.add(createFieldRow("Avatar URL", avatarField));

            return panel;
        }

        private JPanel createFieldRow(String labelText, JTextField field) {
            JPanel row = new JPanel(new BorderLayout(8, 8));
            row.setOpaque(false);
            JLabel label = new JLabel(labelText + ":");
            label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            row.add(label, BorderLayout.WEST);
            row.add(field, BorderLayout.CENTER);
            row.setBorder(new EmptyBorder(6, 0, 6, 0));
            return row;
        }

        private JPanel createButtonPanel(int userId) {
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            buttonPanel.setBorder(new EmptyBorder(12, 16, 16, 16));
            buttonPanel.setBackground(Color.WHITE);

            JButton saveBtn = new JButton("Lưu");
            JButton cancelBtn = new JButton("Hủy");

            saveBtn.addActionListener(e -> {
                int ageValue = 0;
                try {
                    ageValue = Integer.parseInt(ageField.getText().trim());
                } catch (NumberFormatException ignored) {
                }

                result.fullName = fullNameField.getText().trim();
                result.phoneNumber = phoneField.getText().trim();
                result.email = emailField.getText().trim();
                result.address = addressField.getText().trim();
                result.hometown = hometownField.getText().trim();
                result.age = ageValue;
                result.avatarUrl = avatarField.getText().trim();

                if (result.userId <= 0) {
                    result.userId = userId;
                }

                boolean ok = UserProfileDAO.saveOrUpdate(result);
                if (ok) {
                    saved = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Lưu thông tin không thành công.", "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            cancelBtn.addActionListener(e -> dispose());
            buttonPanel.add(cancelBtn);
            buttonPanel.add(saveBtn);
            return buttonPanel;
        }

        public boolean isSaved() {
            return saved;
        }

        public UserProfile getProfile() {
            return result;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProfileUI(1));
    }
}

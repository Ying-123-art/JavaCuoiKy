import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

public class MainUI extends JFrame {
    private DefaultListModel<Post> postListModel;
    private JList<Post> postList;
    private JPanel detailPanel;
    private int currentUserId = 0; // ID của user đang đăng nhập (0 nếu chưa đăng nhập)
    private String currentUserEmail = "Khách";

    public MainUI() {
        this(0);
    }

    public MainUI(int userId) {
        this.currentUserId = userId;
        this.currentUserEmail = UserDAO.findEmailById(userId);
        initUI();
    }

    private void initUI() {
        setTitle("Travel Activities - Đăng bài du lịch");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        // Header
        root.add(createHeader(), BorderLayout.NORTH);

        // Main split: left list, right details
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(360);
        split.setDividerSize(6);

        split.setLeftComponent(createLeftPanel());
        split.setRightComponent(createRightPanel());

        root.add(split, BorderLayout.CENTER);

        add(root);
        setVisible(true);
    }

    private JComponent createHeader() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 140, 0), getWidth(), 0,
                        new Color(255, 94, 98));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(100, 80));
        header.setLayout(new BorderLayout());

        JLabel title = new JLabel("Hoạt động du lịch", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(12, 20, 12, 12));
        header.add(title, BorderLayout.WEST);

        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setOpaque(false);

        JLabel subtitle = new JLabel("Chia sẻ trải nghiệm và hoạt động thú vị", SwingConstants.RIGHT);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.white);
        subtitle.setBorder(new EmptyBorder(12, 12, 4, 20));
        rightContainer.add(subtitle, BorderLayout.NORTH);

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        userPanel.setOpaque(false);

        JLabel userBadge = new JLabel("Đăng nhập: " + currentUserEmail, SwingConstants.RIGHT);
        userBadge.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userBadge.setForeground(new Color(235, 235, 235));
        userPanel.add(userBadge);

        JButton profileBtn = new JButton("Trang cá nhân");
        profileBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        profileBtn.setBackground(new Color(255, 255, 255));
        profileBtn.setForeground(new Color(80, 80, 80));
        profileBtn.setFocusPainted(false);
        profileBtn.addActionListener(e -> {
            if (currentUserId <= 0) {
                JOptionPane.showMessageDialog(this, "Bạn cần đăng nhập để xem trang cá nhân.", "Chưa đăng nhập",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            new ProfileUI(currentUserId);
        });
        userPanel.add(profileBtn);

        userPanel.setBorder(new EmptyBorder(0, 12, 12, 20));
        rightContainer.add(userPanel, BorderLayout.SOUTH);

        header.add(rightContainer, BorderLayout.EAST);

        return header;
    }

    private JComponent createLeftPanel() {
        JPanel left = new JPanel(new BorderLayout());
        left.setBackground(new Color(245, 245, 245));
        left.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        toolbar.setOpaque(false);
        JButton newBtn = new JButton("Bài mới");
        newBtn.setBackground(new Color(102, 126, 234));
        newBtn.setForeground(Color.WHITE);
        newBtn.setFocusPainted(false);
        newBtn.addActionListener(e -> openNewPostDialog());
        JButton refreshBtn = new JButton("Làm mới");
        refreshBtn.addActionListener(e -> refreshList());
        toolbar.add(newBtn);
        toolbar.add(refreshBtn);
        left.add(toolbar, BorderLayout.NORTH);

        // Post list
        postListModel = new DefaultListModel<>();
        postList = new JList<>(postListModel);
        postList.setCellRenderer(new PostCellRenderer());
        postList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        postList.addListSelectionListener(e -> showSelectedPost());

        JScrollPane scroll = new JScrollPane(postList);
        left.add(scroll, BorderLayout.CENTER);

        // load posts from DB or fallback to sample posts
        loadPostsFromDB();

        return left;
    }

    private JComponent createRightPanel() {
        detailPanel = new JPanel();
        detailPanel.setLayout(new BorderLayout());
        detailPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        detailPanel.setBackground(Color.WHITE);

        // Placeholder
        JLabel placeholder = new JLabel("Chọn bài viết ở bên trái để xem chi tiết", SwingConstants.CENTER);
        placeholder.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        placeholder.setForeground(new Color(120, 120, 120));
        detailPanel.add(placeholder, BorderLayout.CENTER);

        return detailPanel;
    }

    private void addSamplePosts() {
        postListModel.addElement(new Post("Khám phá đảo Lý Sơn",
                "Một chuyến đi tuyệt vời đến đảo Lý Sơn với biển xanh cát trắng.", null, new Date()));
        postListModel.addElement(new Post("Leo núi Fansipan",
                "Chinh phục đỉnh nóc nhà Đông Dương, tận hưởng bình minh trên cao.", null, new Date()));
        postListModel.addElement(
                new Post("Dạo thuyền Hạ Long", "Ngắm hàng nghìn đảo đá vôi trên vịnh Hạ Long.", null, new Date()));
    }

    private void loadPostsFromDB() {
        postListModel.clear();
        try {
            List<Post> posts = PostDAO.findAll();
            if (posts == null || posts.isEmpty()) {
                addSamplePosts();
            } else {
                for (Post p : posts)
                    postListModel.addElement(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
            addSamplePosts();
        }
    }

    private void refreshList() {
        postList.repaint();
    }

    private void showSelectedPost() {
        Post p = postList.getSelectedValue();
        detailPanel.removeAll();
        if (p == null) {
            detailPanel.add(new JLabel("Chọn bài viết ở bên trái để xem chi tiết", SwingConstants.CENTER),
                    BorderLayout.CENTER);
        } else {
            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            JLabel title = new JLabel(p.title);
            title.setFont(new Font("Segoe UI", Font.BOLD, 22));
            top.add(title, BorderLayout.NORTH);

            String preview = p.description == null ? ""
                    : (p.description.length() > 80 ? p.description.substring(0, 80) + "..." : p.description);
            JLabel meta = new JLabel(preview + "  •  " + p.getFormattedDate());
            meta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            meta.setForeground(new Color(120, 120, 120));
            top.add(meta, BorderLayout.SOUTH);

            JTextArea content = new JTextArea(p.description);
            content.setWrapStyleWord(true);
            content.setLineWrap(true);
            content.setEditable(false);
            content.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            content.setBorder(null);
            content.setBackground(Color.WHITE);

            JScrollPane contentScroll = new JScrollPane(content);
            contentScroll.setBorder(null);

            detailPanel.add(top, BorderLayout.NORTH);
            detailPanel.add(contentScroll, BorderLayout.CENTER);

            // Actions
            JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            actions.setOpaque(false);
            JButton edit = new JButton("Sửa");
            JButton delete = new JButton("Xóa");

            boolean isOwner = (this.currentUserId > 0 && p.userId == this.currentUserId);
            if (!isOwner) {
                edit.setEnabled(false);
                delete.setEnabled(false);
                edit.setToolTipText("Chỉ chủ bài mới có thể sửa");
                delete.setToolTipText("Chỉ chủ bài mới có thể xóa");
            }

            edit.addActionListener(e -> {
                if (!isOwner) {
                    JOptionPane.showMessageDialog(this, "Bạn không có quyền sửa bài này.", "Không có quyền",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                openEditDialog(p);
            });

            delete.addActionListener(e -> {
                if (!isOwner) {
                    JOptionPane.showMessageDialog(this, "Bạn không có quyền xóa bài này.", "Không có quyền",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa bài này?", "Xác nhận",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    // delete from DB if persisted
                    if (p.id > 0) {
                        boolean ok = PostDAO.delete(p.id);
                        if (!ok)
                            JOptionPane.showMessageDialog(this, "Xóa thất bại trên database.", "Lỗi",
                                    JOptionPane.ERROR_MESSAGE);
                    }
                    postListModel.removeElement(p);
                    detailPanel.removeAll();
                    detailPanel.revalidate();
                    detailPanel.repaint();
                }
            });
            actions.add(edit);
            actions.add(delete);
            detailPanel.add(actions, BorderLayout.SOUTH);
        }
        detailPanel.revalidate();
        detailPanel.repaint();
    }

    private void openNewPostDialog() {
        PostDialog dialog = new PostDialog(this, null);
        dialog.setVisible(true);
        Post created = dialog.getResult();
        if (created != null) {
            // assign current user and persist
            if (this.currentUserId <= 0) {
                postListModel.addElement(created);
                JOptionPane.showMessageDialog(this,
                        "Bạn chưa đăng nhập. Bài sẽ chỉ được lưu tạm thời trong phiên này.", "Lưu tạm",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            created.userId = this.currentUserId;
            Post saved = PostDAO.save(created);
            if (saved != null) {
                postListModel.addElement(saved);
            } else {
                postListModel.addElement(created);
                JOptionPane.showMessageDialog(this,
                        "Lưu thất bại trên database. Bài được lưu tạm thời trong phiên này.", "Lỗi lưu",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void openEditDialog(Post p) {
        if (this.currentUserId <= 0 || p.userId != this.currentUserId) {
            JOptionPane.showMessageDialog(this, "Bạn không có quyền sửa bài này.", "Không có quyền",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        PostDialog dialog = new PostDialog(this, p);
        dialog.setVisible(true);
        Post updated = dialog.getResult();
        if (updated != null) {
            // replace
            int idx = postListModel.indexOf(p);
            // preserve id/user/createdAt when updating
            updated.id = p.id;
            updated.userId = p.userId;
            updated.createdAt = p.createdAt;
            if (updated.id == 0 && this.currentUserId > 0) {
                // new post created via edit flow - assign current user
                updated.userId = this.currentUserId;
            }
            boolean ok = (updated.id > 0) ? PostDAO.update(updated) : (PostDAO.save(updated) != null);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại trên database. Thay đổi đã cập nhật cục bộ.",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
            }
            postListModel.set(idx, updated);
            postList.setSelectedIndex(idx);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI());
    }

    // ---- Inner classes ----
    // Use Post class in Post.java

    static class PostCellRenderer extends JPanel implements ListCellRenderer<Post> {
        private JLabel title = new JLabel();
        private JLabel meta = new JLabel();

        PostCellRenderer() {
            setLayout(new BorderLayout(6, 6));
            title.setFont(new Font("Segoe UI", Font.BOLD, 14));
            meta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            meta.setForeground(new Color(120, 120, 120));
            add(title, BorderLayout.CENTER);
            add(meta, BorderLayout.SOUTH);
            setBorder(new EmptyBorder(8, 8, 8, 8));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Post> list, Post value, int index,
                boolean isSelected, boolean cellHasFocus) {
            title.setText(value.title);
            String preview = value.description == null ? ""
                    : (value.description.length() > 80 ? value.description.substring(0, 80) + "..."
                            : value.description);
            meta.setText(preview + "  •  " + value.getFormattedDate());
            if (isSelected) {
                setBackground(new Color(220, 230, 250));
            } else {
                setBackground(new Color(245, 245, 245));
            }
            return this;
        }
    }

    // Dialog for creating/editing posts
    static class PostDialog extends JDialog {
        private JTextField titleField;
        private JTextField imageUrlField;
        private JTextArea descriptionArea;
        private Post result;

        PostDialog(Frame owner, Post existing) {
            super(owner, true);
            setTitle(existing == null ? "Tạo bài mới" : "Sửa bài");
            setSize(600, 400);
            setLocationRelativeTo(owner);

            JPanel p = new JPanel(new BorderLayout(10, 10));
            p.setBorder(new EmptyBorder(12, 12, 12, 12));

            JPanel fields = new JPanel();
            fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));

            titleField = new JTextField();
            titleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            titleField.setBorder(new TitledBorder("Tiêu đề"));

            imageUrlField = new JTextField();
            imageUrlField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            imageUrlField.setBorder(new TitledBorder("Image URL (tùy chọn)"));

            descriptionArea = new JTextArea();
            descriptionArea.setLineWrap(true);
            descriptionArea.setWrapStyleWord(true);
            JScrollPane contentScroll = new JScrollPane(descriptionArea);
            contentScroll.setBorder(new TitledBorder("Nội dung"));

            fields.add(titleField);
            fields.add(Box.createVerticalStrut(8));
            fields.add(imageUrlField);
            fields.add(Box.createVerticalStrut(8));
            fields.add(contentScroll);

            p.add(fields, BorderLayout.CENTER);

            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton save = new JButton("Lưu");
            JButton cancel = new JButton("Hủy");
            save.addActionListener(e -> onSave(existing));
            cancel.addActionListener(e -> {
                result = null;
                dispose();
            });
            buttons.add(cancel);
            buttons.add(save);
            p.add(buttons, BorderLayout.SOUTH);

            if (existing != null) {
                titleField.setText(existing.title);
                imageUrlField.setText(existing.imageUrl);
                descriptionArea.setText(existing.description);
            }

            setContentPane(p);
        }

        private void onSave(Post existing) {
            String t = titleField.getText().trim();
            String img = imageUrlField.getText().trim();
            String c = descriptionArea.getText().trim();
            if (t.isEmpty() || c.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền tiêu đề và nội dung.", "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (existing == null)
                result = new Post(t, c, img, new Date());
            else {
                result = new Post(existing.id, t, c, img, existing.createdAt, existing.userId);
            }
            dispose();
        }

        public Post getResult() {
            return result;
        }
    }
}

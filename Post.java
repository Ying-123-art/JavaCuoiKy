import java.util.Date;

public class Post {
    public int id;
    public String title;
    public String description;
    public String imageUrl;
    public Date createdAt;
    public int userId;

    public Post(int id, String title, String description, String imageUrl, Date createdAt, int userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt == null ? new Date() : createdAt;
        this.userId = userId;
    }

    public Post(String title, String description, String imageUrl, Date createdAt) {
        this(0, title, description, imageUrl, createdAt, 0);
    }

    public String getFormattedDate() {
        java.text.SimpleDateFormat fmt = new java.text.SimpleDateFormat("dd/MM/yyyy");
        return fmt.format(createdAt);
    }

    @Override
    public String toString() {
        return title;
    }
}

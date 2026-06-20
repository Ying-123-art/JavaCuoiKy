public class UserProfile {
    public int profileId;
    public String fullName;
    public String phoneNumber;
    public String email;
    public String address;
    public String hometown;
    public int age;
    public int userId;
    public String avatarUrl;

    public UserProfile(int profileId, String fullName, String phoneNumber, String email, String address,
            String hometown, int age, int userId, String avatarUrl) {
        this.profileId = profileId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.hometown = hometown;
        this.age = age;
        this.userId = userId;
        this.avatarUrl = avatarUrl;
    }
}

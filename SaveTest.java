public class SaveTest {
    public static void main(String[] args) {
        System.out.println("Running SaveTest...");
        Post p = new Post("Test save from SaveTest", "This is a test description", null, new java.util.Date());
        Post saved = PostDAO.save(p);
        if (saved != null) {
            System.out.println("Saved OK, id=" + saved.id);
        } else {
            System.out.println("Save returned null (failed)");
        }
        System.out.println("Total posts now: " + PostDAO.findAll().size());
    }
}

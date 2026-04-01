public class InternetAccess implements Resource {
    private String title;

    public InternetAccess(String title) {
        this.title = title;
    }

    @Override
    public String getTitle() {
        return "Internet Access: " + title;
    }
}
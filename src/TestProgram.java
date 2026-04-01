public class TestProgram {
    public static void main(String[] args) {
        Student student = new Student("Alice");

        Resource myBook = new Book("Design Patterns");
        Resource myJournal = new Journal("IEEE Transactions");
        Resource myInternet = new InternetAccess("Terminal 4");

        student.borrowResource(myBook);
        student.borrowResource(myJournal);
        student.borrowResource(myInternet);
    }
}
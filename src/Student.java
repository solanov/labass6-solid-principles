public class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public void borrowResource(Resource resource) {
        System.out.println(name + " has successfully borrowed/accessed -> " + resource.getTitle());
    }

    public String getName() {
        return name;
    }
}
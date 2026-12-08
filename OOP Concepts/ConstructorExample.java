public class ConstructorExample {

    static class Student {
        String name;

        Student(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Anu");
        System.out.println("Name: " + s.name);
    }
}

public class ClassAndObject {

    static class Student {
        String name;
        int age;

        void display() {
            System.out.println(name + " is " + age + " years old");
        }
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Anu";
        s.age = 20;
        s.display();
    }
}

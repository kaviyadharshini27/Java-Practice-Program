public class MultilevelInheritance {

    static class Animal {
        void eat() {
            System.out.println("Eating");
        }
    }

    static class Dog extends Animal {
        void bark() {
            System.out.println("Barking");
        }
    }

    static class Puppy extends Dog {
        void play() {
            System.out.println("Playing");
        }
    }

    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.play();
    }
}

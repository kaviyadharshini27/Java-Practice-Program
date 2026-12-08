public class InterfaceImplementation {

    interface Playable {
        void play();
    }

    interface Recordable {
        void record();
    }

    static class Phone implements Playable, Recordable {
        public void play() {
            System.out.println("Playing");
        }

        public void record() {
            System.out.println("Recording");
        }
    }

    public static void main(String[] args) {
        Phone p = new Phone();
        p.play();
        p.record();
    }
}

public class RuntimePolymorphism {

    static class Bank {
        double rate() {
            return 0;
        }
    }

    static class BankA extends Bank {
        @Override
        double rate() {
            return 6.5;
        }
    }

    static class BankB extends Bank {
        @Override
        double rate() {
            return 7.0;
        }
    }

    public static void main(String[] args) {
        Bank[] banks = {new BankA(), new BankB()};
        for (Bank b : banks) {
            System.out.println(b.getClass().getSimpleName() + " rate: " + b.rate());
        }
    }
}

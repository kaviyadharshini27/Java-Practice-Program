public class MultipleCatchBlocks {

    public static void main(String[] args) {
        try {
            int[] arr = new int[3];
            arr[5] = 10 / 2;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        } catch (Exception e) {
            System.out.println("Some other error");
        }
    }
}

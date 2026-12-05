public class BuggyExample {

    public static int divide(int a, int b) {
        return a / b; // sem verificar se b é zero
    }

    public static void main(String[] args) {
        int result = divide(10, 0);
        System.out.println("Result: " + result);
    }
}

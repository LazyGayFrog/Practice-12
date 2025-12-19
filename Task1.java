package nikto;

public class Task1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Вы решили поделить на 0");
        }
    }
}
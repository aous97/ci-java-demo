public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("2 + 3 = " + c.add(2, 3));
        System.out.println("4 * 5 = " + c.mul(4, 5));
        System.out.println("10 / 2 = " + c.div(10, 2));
    }
}

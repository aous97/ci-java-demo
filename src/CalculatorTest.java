public class CalculatorTest {
    private static int tests = 0, fails = 0;

    private static void expectEquals(int actual, int expected, String name) {
        tests++;
        if (actual != expected) {
            fails++;
            System.out.println("FAIL: " + name + " -> expected " + expected + " but got " + actual);
        } else {
            System.out.println("PASS: " + name);
        }
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        expectEquals(c.add(2, 3), 5, "add(2,3)");
        expectEquals(c.mul(4, 5), 20, "mul(4,5)");
        expectEquals(c.div(10, 2), 5, "div(10,2)");

        tests++;
        try { c.div(1, 0); System.out.println("FAIL: div(1,0) -> expected exception"); fails++; }
        catch (IllegalArgumentException e) { System.out.println("PASS: div(1,0) throws"); }

        System.out.println("\nTests run: " + tests + ", Failures: " + fails);
        System.exit(fails == 0 ? 0 : 1);
    }
}

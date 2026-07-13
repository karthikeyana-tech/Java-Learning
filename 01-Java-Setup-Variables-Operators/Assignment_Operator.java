public class Assignment_Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        a += 5; // a = a + 5
        System.out.println("a after += 5: " + a);

        b -= 3; // b = b - 3
        System.out.println("b after -= 3: " + b);

        a *= 2; // a = a * 2
        System.out.println("a after *= 2: " + a);

        b /= 4; // b = b / 4
        System.out.println("b after /= 4: " + b);

        a %= 3; // a = a % 3
        System.out.println("a after %= 3: " + a);
    }
}

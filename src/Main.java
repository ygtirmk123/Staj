public class Main {
    public static void main(String[] args) {
        for (int i = 20; i <= 100; i++) {
            if (i % 4 == 0 && i % 6 == 0) {
                System.out.println(i);
            }
        }
    }
}
import java.util.Scanner;

public class YasHesaplama {
    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);

        System.out.println("Doğum Yılınızı Giriniz: ");
        int dogumYili = oku.nextInt();

        int guncelYil = 2026;
        int yas = guncelYil - dogumYili;

        System.out.println("Yaşınız: " + yas);

        oku.close();
    }
}

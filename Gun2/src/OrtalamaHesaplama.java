import java.util.Scanner;

public class OrtalamaHesaplama {
    public static void main(String[]args) {
        Scanner oku = new Scanner(System.in);

        System.out.println("Ortalama Hesaplama");

        System.out.print("1. sayıyı giriniz: ");
        double sayi1 = oku.nextDouble();

        System.out.print("2. sayıyı giriniz: ");
        double sayi2 = oku.nextDouble();

        System.out.print("3. sayıyı giriniz: ");
        double sayi3 = oku.nextDouble();

        double toplam = sayi1 + sayi2 + sayi3;
        double ortalama = toplam / 3;

        System.out.println("Girilen sayıların toplamı: " + toplam);
        System.out.println("Girilen sayıların ortalaması: " + ortalama);

        oku.close();
    }
}

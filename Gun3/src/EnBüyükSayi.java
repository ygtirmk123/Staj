import java.util.Scanner;

public class EnBüyükSayi {
    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);

        System.out.print("İlk Sayıyı Giriniz: ");
        int x = oku.nextInt();

        System.out.print("İkinci Sayıyı Giriniz: ");
        int y = oku.nextInt();

        System.out.print("Üçüncü Sayıyı Giriniz: ");
        int z = oku.nextInt();

        int enKucuk = Math.min(x, Math.min(y, z));
        int enBuyuk = Math.max(x, Math.max(y, z));

        System.out.println("Üç Sayıdan En Küçük Sayı: " + enKucuk);
        System.out.println("Üç Sayıdan En Büyük Sayı: " + enBuyuk);
    }
}
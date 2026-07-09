import java.util.Scanner;

public class SayiTahminOyunu {
    public static void main(String[]args) {
        Scanner girdi = new Scanner(System.in);
        System.out.println("Aklımdan 1 İle 100 Arası Sayı Tuttum, Onu Bul.");

        int sayi = (int) (Math.random() * 99) + 1;
        System.out.println("İpucu" + sayi);

        int tahmin = 0;
        int sayac = 0;

        while (tahmin != sayi) {
            if (sayac == 0) {
                System.out.println("Bir Tahmin Yap: ");
            }else{
                System.out.println("Bilemedin, Bir tahmin Daha Yap: ");
            }

            tahmin = girdi.nextInt();
            sayac++;

            if (tahmin ==sayi){
                break;
            }
            String asagiyukari;
            if (tahmin > sayi){
                asagiyukari = "Daha Küçük Bir Sayı Gir (Aşağı)";
            } else {
                asagiyukari = "Daha Büyük Bir Sayı Gir (Yukarı)";
            }

            int fark = Math.abs(tahmin - sayi);
            String sicaksoguk;

            if(fark <= 5){
                sicaksoguk = "Çok Sıcaksın ";
            }else if (fark <= 15){
                sicaksoguk = "ılık";
            }else{
                sicaksoguk = "Çok Soğuk";
            }

            System.out.println(" -> " + asagiyukari + " | Durum: " +sicaksoguk);
        }
        System.out.println("\nBravo! " + sayac + ".Denemede Bildiniz.");
        girdi.close();
    }
}

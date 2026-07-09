import java.util.Scanner;

public class KonsolHesapMakinesi {
    public static void main(String[]args){
        Scanner oku = new Scanner(System.in);
        int secim;

        System.out.println(" Hesap Makinesi Programına Hoş Geldiniz ");

        do{
            System.out.println(" İşlem Menüsü ");
            System.out.println(" 1. Toplama(+) ");
            System.out.println(" 2. Çıkarma(-) ");
            System.out.println(" 3. Çarpma(*) ");
            System.out.println(" 4. Bölme(/)" );
            System.out.println(" 0. Çıkış ");
            System.out.println(" Lütfen Bir İşlem Seçiniz: ");
            secim = oku.nextInt();

            if(secim == 0){
                System.out.println(" Programdan Çıkılıyor. İyi Günler. ");
                break;
            }
            if (secim < 0 || secim > 4){
                System.out.println(" Geçersiz Seçim. Lütfen Menüdeki Sayılardan Birini Giriniz. ");
                continue;
            }

            System.out.println(" 1.Sayıyı Griniz: ");
            double sayi1 = oku.nextDouble();

            System.out.println(" 2.Sayıyı Giriniz: ");
            double sayi2 = oku.nextDouble();
            switch (secim){
                case 1:
                    System.out.println(" Sonuç: " + (sayi1 + sayi2));
                    break;
                case 2:
                    System.out.println(" Sonuç: " + (sayi1 - sayi2));
                    break;
                case 3:
                    System.out.println(" Sonuç: " + (sayi1 * sayi2));
                    break;
                case 4:
                    String bolmeSonucu = (sayi2 == 0)
                            ? " Hata: Bir Sayı Sıfıra Bölünmez. "
                            : "Sonuç: " + (sayi2 / sayi1);
                    System.out.println(bolmeSonucu);
                    break;
                default:
                    System.out.println(" Beklenmedik Bir hata Oluştu. ");
                    break;
            }

        }while (secim !=0);

        oku.close();
    }
}

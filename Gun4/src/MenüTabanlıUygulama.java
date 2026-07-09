import java.util.Scanner;

public class MenüTabanlıUygulama {
    public static void main(String[]args){
        Scanner oku = new Scanner(System.in);
        int secim;

        do{
            System.out.println(" \n --ANA MENÜ-- ");
            System.out.println(" 1.Profil Bilgilerini Göster ");
            System.out.println(" 2. Ayarlar ");
            System.out.println(" 0. Güvenli Çıkış ");
            System.out.print(" Seçiminizz: ");

            secim = oku.nextInt();

            switch (secim){
                case 1:
                    System.out.println(" Profiliniz: Yiğit - YBS Öğrencisi ");
                    break;
                case 2:
                    System.out.println(" Ayarlar Menüsündesiniz... ");
                    break;
                case 0:
                    System.out.println(" Sistemden Çıkış Yapıldı. Hoşça kalın. ");
                    break;
                default:
                    System.out.println(" Hata: Geçersiz Bir Yaptınız. Tekrar Deneyiniz");

            }

        }while (secim != 0);

        oku.close();
    }
}

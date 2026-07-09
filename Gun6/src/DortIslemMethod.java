public class DortIslemMethod {

    public static double topla(double sayi1, double sayi2){
        return sayi1 + sayi2;
    }

    public static double cikar(double sayi1, double sayi2){
        return sayi1 - sayi2;
    }
    public static double carp(double sayi1, double sayi2){
        return sayi1 * sayi2;
    }
    public static double bol(double sayi1 , double sayi2){
        int numara1 = (int)sayi1 ;
        int numara2 = (int)sayi2;
        if (numara2 == 0){
            System.out.println("Hata, Bir Sayı 0'a Bölünmez");
            return 0;
        }
        return numara1 / numara2;
    }
public static void main(String[]args){

        double birinciSayi = 10;
        double ikinciSayi = 4;

        System.out.println("-- 4 İşlem Sonuçları --");

    double toplamSonucu = topla(birinciSayi, ikinciSayi);
    double cikarmaSonucu = cikar(birinciSayi, ikinciSayi);
    double carpimSonucu = carp(birinciSayi, ikinciSayi);
    double bolumSonucu = bol(birinciSayi, ikinciSayi);

    System.out.println("Toplama (10 + 4) =" + toplamSonucu);
    System.out.println("Çıkarma (10 - 4) =" + cikarmaSonucu);
    System.out.println("Çarpma (10  * 4) =" + carpimSonucu);
    System.out.println("Bölme (10 / 4) =" + bolumSonucu);

    System.out.println("----------");

    System.out.println("Sıfıra Bölme Testi (10 / 0)");
    bol(10,5);
    }
}

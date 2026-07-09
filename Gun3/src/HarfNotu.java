import java.util.Scanner;

public class HarfNotu {
    public static void main(String[]args){
        Scanner oku = new Scanner(System.in);

        double vize;
        double finall;
        double ortalama;

        System.out.println(" Vize Notunu Giriniz ");
        vize = oku.nextDouble();

        System.out.println(" Final Notunu Giriniz ");
        finall = oku.nextDouble();

        ortalama = vize*0.4 + finall*0.6;

        System.out.println(" Ortalamanız " + ortalama);

        if(ortalama >= 90 && ortalama <= 100){
            System.out.println(" Harf Notunuz: AA ");
        }
        else if(ortalama >= 80 && ortalama <= 90){
            System.out.println(" Harf Notunuz: BB");
        }
        else if(ortalama >= 70 && ortalama <= 80){
            System.out.println("Harf Notunuz: CC ");
        }
        else if(ortalama < 70){
            System.out.println(" Kaldınız. ");
            System.out.println(" Harf Notunuz: FF ");
        }
        else{
            System.out.println(" Uygun Harf Notu Bulunamadı. ");
        }
    }
}

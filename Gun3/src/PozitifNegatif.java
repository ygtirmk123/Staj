import java.util.Scanner;

public class PozitifNegatif {
    public static void main(String[]args){
        Scanner oku = new Scanner(System.in);
        System.out.println(" Bir Sayı Giriniz ");
        int sayi = oku.nextInt();
        if(sayi>0){
            System.out.println(" Sayı Pozitif ");
        } else if(sayi<0) {
            System.out.println(" Sayı Negatif ");
        } else {
            System.out.println(" Tekrar Sayı Giriniz ");
        }
    }
}

import java.util.Scanner;

public class DaireninAlani {
    public static void main(String[]args){
        Scanner oku = new Scanner(System.in);
        System.out.println("Dairenin yarıçap değerini giriniz: ");
        int r = oku.nextInt();

        double alan = Math.PI * r *r;
        double cevre = 2 * Math.PI * r;

        System.out.println("dairenin Alanı: " + alan);
        System.out.println("Dairenin Çevresi: " + cevre);

        oku.close();
    }
}

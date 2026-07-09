public class RecursiveFaktoriyel {
    public static void main(String[]args){
        int sayi = 3;
        long sonuc = faktoriyelHesapla(sayi);
        System.out.println(sayi + ".sayısının faktoriyeli = " + sonuc);
    }
    public static long  faktoriyelHesapla(int n){
        if(n <= 1){
            return 1;
        }
        return n * faktoriyelHesapla(n - 1);
    }
}

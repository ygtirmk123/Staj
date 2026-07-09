public class RecursiveFibonacci {
    public static void main(String[]args){
        int sira = 6;
        long sonuc = fibonacciHesapla(sira);
        System.out.println("fibonacci dizisinin " + sira + ".elemanı = " +sonuc);
    }
    public static long fibonacciHesapla(int n){
        if(n <= 1){
            return n;
        }
        return fibonacciHesapla(n - 1) + fibonacciHesapla(n - 2);
    }
}

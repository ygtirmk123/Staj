public class OrtalamaHesaplama {

    public static double ucSayininOrtalamasi(double vize, double fin, double butunleme){
        double toplam = vize + fin + butunleme;
        double ortalama = toplam / 3;
        return ortalama;
    }

    public static void main(String[]args){
        double vize = 15;
        double fin = 20;
        double butunleme = 80;

        double genelOrtalama = ucSayininOrtalamasi(vize, fin, butunleme);

        System.out.println("Sınavların Ortalaması: " + genelOrtalama);

    }
}

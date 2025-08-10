import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //degiskenleri gir
        int mat, fizik, kimya, turkce, tarih, muzik;

        //kullanicidan veri alma
        Scanner input = new Scanner(System.in);

        System.out.print("Matematik notunuzu giriniz:");
        mat = input.nextInt();

        System.out.print("Fizik notunuzu giriniz:");
        fizik=input.nextInt();

        System.out.print("Kimya notunuzu giriniz:");
        kimya=input.nextInt();

        System.out.print("Turkce notunuzu giriniz:");
        turkce=input.nextInt();

        System.out.print("Tarih notunuzu giriniz:");
        tarih=input.nextInt();

        System.out.print("Muzik notunuzu giriniz:");
        muzik=input.nextInt();

        int toplam = (fizik + mat + kimya + turkce + tarih + muzik);
        double sonuc = toplam/ 6.0;
        System.out.println("Ortalamaniz:" + sonuc);

        if(sonuc> 60){
            System.out.println("GEÇTİ");
        }else{
            System.out.println("KALDİ");
        }

    }
}
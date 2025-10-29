import java .util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double Nluas, Nkeliling, alas, tinggi, sisiA, sisiB,sisiC;

        System.out.print("Masukkan Alas Segitiga");
        alas = input.nextDouble();
        System.out.print("Masukkan Tinggi Segitiga");
        tinggi = input.nextDouble();
        System.out.print("Masukkan Sisi A Segitiga");
        sisiA= input.nextDouble();
        System.out.print("Masukkan Sisi B Segitiga");
        sisiB= input.nextDouble();
        System.out.print("Masukkan Sisi C Segitiga");
        sisiC= input.nextDouble();
        
        Nluas = 0.5*alas*tinggi;
        Nkeliling = sisiA+sisiB+sisiC;

        System.err.println("hasil perhitungan");
        System.err.println("luas segitiga=" +Nluas);
        System.err.println("keliling segitiga=" +Nkeliling);

        input.close();
        
    }
}

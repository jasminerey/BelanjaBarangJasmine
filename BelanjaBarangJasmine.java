import java.util.Scanner;

public class BelanjaBarangJasmine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan nama barang: ");
        String namabarang1 = input.nextLine();
        System.out.println("Masukkan harga");
        int harga1 = input.nextInt();
        input.nextLine();
        System.out.println("Masukkan nama barang2");
        String namabarang2 = input.nextLine ();
        System.out.println("Masukkan harga2");
        int harga2 = input.nextInt();

        System.out.println("======");
        System.out.println("Barang yang dibeli : "+namabarang1+", "+namabarang2);
        System.out.println("Harga barang : "+harga1+", "+harga2);

    }
}

import java.util.Scanner;

public class latihanPerulangan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalBelanja = 0;
        int i = 1;
        String lanjut;

        do {
            System.out.print("Masukkan nama barang ke-" + i + "  : ");
            String namaBarang = scanner.nextLine();

            System.out.print("Masukkan harga barang ke-" + i + " : Rp");
            double hargaBarang = scanner.nextDouble();

            totalBelanja += hargaBarang;
            i++;

            scanner.nextLine();

            System.out.print("Apakah masih ada barang yang ingin dibeli? (y/t): ");
            lanjut = scanner.nextLine();

            System.out.println("-----------------------------------------");

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("Total item dibeli : " + (i - 1));
        System.out.println("TOTAL BELANJA     : Rp" + totalBelanja);
        System.out.println("=========================================");
        System.out.println("      Terima kasih telah berbelanja!     ");

        scanner.close();
    }
}

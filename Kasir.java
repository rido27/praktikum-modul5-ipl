import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) {
        Barang barang = new Barang("GeForce GTX 1060Ti", 3000, 10);
        BarangView view = new BarangView();
        BarangController controller = new BarangController(barang, view);

        controller.updateView();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println();
                System.out.println("1. Melakukan pembelian");
                System.out.println("0. Keluar");

                Integer pilihan = bacaAngka(scanner, "Pilih menu:");
                if (pilihan == null || pilihan == 0) {
                    break;
                }
                if (pilihan != 1) {
                    System.out.println("Pilihan tidak valid.");
                    continue;
                }

                Integer qty = bacaAngka(scanner, "Masukkan jumlah pembelian:");
                if (qty == null) {
                    break;
                }
                controller.transaksiPembelian(qty);
            }
        }
    }

    private static Integer bacaAngka(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            if (!scanner.hasNext()) {
                return null;
            }
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            scanner.next();
            System.out.println("Input harus berupa angka. Silakan coba lagi.");
        }
    }
}

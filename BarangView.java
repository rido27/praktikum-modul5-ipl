import java.text.NumberFormat;
import java.util.Locale;

public class BarangView {
    public void tampilkanBarang(Barang barang) {
        System.out.println("Nama Barang: " + barang.getNama());
        System.out.println("Harga: " + formatRupiah(barang.getHarga()));
        System.out.println("Stok: " + barang.getStok() + " unit");
    }

    public void tampilkanPembayaran(int total) {
        System.out.println("Total Pembayaran: " + formatRupiah(total));
    }

    public void tampilkanPesan(String pesan) {
        System.out.println(pesan);
    }

    private String formatRupiah(int jumlah) {
        NumberFormat format = NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));
        return "Rp" + format.format(jumlah);
    }
}

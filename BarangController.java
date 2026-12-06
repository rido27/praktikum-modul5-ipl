public class BarangController {
    private final Barang model;
    private final BarangView view;

    public BarangController(Barang model, BarangView view) {
        this.model = model;
        this.view = view;
    }

    public void updateView() {
        view.tampilkanBarang(model);
    }

    public void transaksiPembelian(int qty) {
        if (qty <= 0) {
            view.tampilkanPesan("Jumlah pembelian harus lebih besar dari 0.");
            return;
        }

        if (qty > model.getStok()) {
            view.tampilkanPesan("Stok tidak mencukupi.");
            return;
        }

        int total = model.hitungPembayaran(qty);
        model.kurangiStok(qty);
        view.tampilkanPembayaran(total);
        view.tampilkanPesan("Transaksi berhasil.");
        updateView();
    }
}

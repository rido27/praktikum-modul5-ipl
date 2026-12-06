public class Barang {
    private String nama;
    private int harga;
    private int stok;

    public Barang(String nama, int harga, int stok) {
        this.nama = nama;
        setHarga(harga);
        setStok(stok);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih besar dari 0.");
        }
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        this.stok = stok;
    }

    public int hitungPembayaran(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Jumlah pembelian harus lebih besar dari 0.");
        }
        return Math.multiplyExact(qty, harga);
    }

    public void kurangiStok(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Jumlah pengurangan stok harus lebih besar dari 0.");
        }
        if (qty > stok) {
            throw new IllegalArgumentException("Stok tidak mencukupi.");
        }
        stok -= qty;
    }
}

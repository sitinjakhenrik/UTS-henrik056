class Produk {

    // atribut private
    private String buku;
    private int idBuku;
    private double harga;

    // constructor
    public Produk(String buku, int idBuku, double harga) {
        this.buku = buku;
        this.idBuku = idBuku;
        this.harga = harga;
    }

    // getter buku
    public String getBuku() {
        return buku;
    }

    // getter id buku
    public int getIdBuku() {
        return idBuku;
    }

    // getter harga
    public double getHarga() {
        return harga;
    }

    // setter buku
    public void setBuku(String buku) {
        this.buku = buku;
    }
}
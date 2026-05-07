class Keranjang {

    // atribut private
    private int jumlahBuku;
    private double harga;

    // constructor
    public Keranjang(int jumlahBuku, double harga) {
        this.jumlahBuku = jumlahBuku;
        this.harga = harga;
    }

    public void jumlahBuku() {
        System.out.println("Jumlah Buku : " + jumlahBuku);
    }

    public void totalHarga() {
        double total = jumlahBuku * harga;
        System.out.println("Total Harga : " + total);
    }
}

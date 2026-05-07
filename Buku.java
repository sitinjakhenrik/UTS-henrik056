class Buku extends Produk {
     private String buku;
    private int idBuku;
    private double harga;

    
    public Buku(String buku, int idBuku, double harga) {
        super(buku, idBuku, harga);
        
    }

    // method tampil data
    public void tampilkanData() {
        System.out.println("Nama Buku : " + getBuku());
        System.out.println("ID Buku   : " + getIdBuku());
        System.out.println("Harga     : " + getHarga());
    }
}


abstract class tokoBuku{
    private int id;
    String namaBuku;

    public tokoBuku(int id, String namaBuku){
        this.id = id;
        this.namaBuku = namaBuku;

    }
    public void tampilkannamaBuku(){
        System.out.println("namaBuku: " + namaBuku);
    }
}
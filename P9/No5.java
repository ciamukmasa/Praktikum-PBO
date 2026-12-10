
package P9;

class Produk {
    public String judul;
    public String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " | " + penulis;
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + super.getInfoProduk();
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Game : " + super.getInfoProduk();
    }
}


public class No5 {
    public static void main(String[] args) {
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("Uncharted", "Neil Druckmann");

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
    
}

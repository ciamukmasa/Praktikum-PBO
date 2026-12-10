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
    public int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + super.getInfoProduk() + " - " + jumlahHalaman + " Halaman.";
    }
}

class Games extends Produk {
    public int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Game : " + super.getInfoProduk() + " ~ " + waktuMain + " Jam.";
    }
}
public class No6 {
    public static void main(String[] args) {
        Komik komik1 = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games game1 = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
    
}

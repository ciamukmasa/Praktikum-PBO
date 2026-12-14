package P10;

class Induk {
    public String namaInduk;
    public int kodeInduk;

    public Induk(String namaInduk, int kodeInduk) {
        this.namaInduk = namaInduk;
        this.kodeInduk = kodeInduk;
    }

    public String info() {
        return "Nama Induk: " + namaInduk + ", Kode Induk: " + kodeInduk;
    }
}

class Anak extends Induk {
    public String namaAnak;
    public String kategoriAnak;

    public Anak(String namaInduk, int kodeInduk, String namaAnak, String kategoriAnak) {
        super(namaInduk, kodeInduk);
        this.namaAnak = namaAnak;
        this.kategoriAnak = kategoriAnak;
    }

    @Override
    public String info() {
        return "Nama Induk: " + namaInduk
             + ", Kode Induk: " + kodeInduk
             + ", Nama Anak: " + namaAnak
             + ", Kategori Anak: " + kategoriAnak;
    }
}

public class No3 {
    public static void main(String[] args) {
        Anak objekAnak = new Anak("Fakultas Teknik", 10, "Teknik Informatika", "S1");
        System.out.println(objekAnak.info());
    }
}


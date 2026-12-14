package P10;
abstract class IndukAbstrak {
    private String namaInduk;
    private int kodeInduk;

    public IndukAbstrak(String namaInduk, int kodeInduk) {
        this.namaInduk = namaInduk;
        this.kodeInduk = kodeInduk;
    }

    public String getNamaInduk() {
        return namaInduk;
    }

    public void setNamaInduk(String namaInduk) {
        this.namaInduk = namaInduk;
    }

    public int getKodeInduk() {
        return kodeInduk;
    }

    public void setKodeInduk(int kodeInduk) {
        this.kodeInduk = kodeInduk;
    }

    public abstract String info();
}

class AnakAbstrak extends IndukAbstrak {
    private String namaAnak;

    public AnakAbstrak(String namaInduk, int kodeInduk, String namaAnak) {
        super(namaInduk, kodeInduk);
        this.namaAnak = namaAnak;
    }

    @Override
    public String info() {
        return "Nama Induk: " + getNamaInduk()
             + ", Kode Induk: " + getKodeInduk()
             + ", Nama Anak: " + namaAnak;
    }
}

public class No6 {
    public static void main(String[] args) {
        IndukAbstrak obj = new AnakAbstrak("Superclass Abstract", 7, "Subclass Konkret");
        System.out.println(obj.info());
    }
}


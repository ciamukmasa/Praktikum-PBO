package P10;

class IndukProtected {
    protected String namaInduk;
    protected int kodeInduk;

    public IndukProtected(String namaInduk, int kodeInduk) {
        this.namaInduk = namaInduk;
        this.kodeInduk = kodeInduk;
    }

    public String info() {
        return "Nama Induk: " + namaInduk + ", Kode Induk: " + kodeInduk;
    }
}

class AnakProtected extends IndukProtected {
    protected String namaAnak;

    public AnakProtected(String namaInduk, int kodeInduk, String namaAnak) {
        super(namaInduk, kodeInduk);
        this.namaAnak = namaAnak;
    }

    @Override
    public String info() {
        return "Nama Induk: " + namaInduk
             + ", Kode Induk: " + kodeInduk
             + ", Nama Anak: " + namaAnak;
    }
}

public class No4 {
    public static void main(String[] args) {
        AnakProtected anak = new AnakProtected("Induk A", 1, "Anak A");
        System.out.println(anak.info());
    }
}

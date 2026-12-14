package P10;
class IndukEncap {
    private String namaInduk;
    private int kodeInduk;

    public IndukEncap() {
    }

    public IndukEncap(String namaInduk, int kodeInduk) {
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

    public String info() {
        return "Nama Induk: " + namaInduk + ", Kode Induk: " + kodeInduk;
    }
}

class AnakEncap extends IndukEncap {
    private String namaAnak;

    public AnakEncap(String namaInduk, int kodeInduk, String namaAnak) {
        super(namaInduk, kodeInduk);
        this.namaAnak = namaAnak;
    }

    public String getNamaAnak() {
        return namaAnak;
    }

    public void setNamaAnak(String namaAnak) {
        this.namaAnak = namaAnak;
    }

    @Override
    public String info() {
        return "Nama Induk: " + getNamaInduk()
             + ", Kode Induk: " + getKodeInduk()
             + ", Nama Anak: " + namaAnak;
    }
}

public class No5 {
    public static void main(String[] args) {
        AnakEncap anak = new AnakEncap("Induk Awal", 100, "Anak Awal");
        anak.setNamaInduk("Induk Baru");
        anak.setKodeInduk(200);
        System.out.println(anak.info());
    }
}

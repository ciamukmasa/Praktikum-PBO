
package P9;

class Hewan {
    public String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {
    public String display() {
        return nama;
    }
}

public class No4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        kucing.nama = "Mochi";
        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
    
}

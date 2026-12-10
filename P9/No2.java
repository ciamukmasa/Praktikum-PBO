package P9;

class Segitiga {
    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

class LuasSegitiga extends Segitiga {
    public LuasSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public void cetakLuas() {
        System.out.println("Luas segitiga: " + hitungLuas());
    }
}

public class No2 {
    public static void main(String[] args) {
        LuasSegitiga s = new LuasSegitiga(10, 6);
        s.cetakLuas();
    }
    
}

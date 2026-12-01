package P8;


public class PersegiPanjang {
    double panjang, lebar;

    public PersegiPanjang(double p, double l) {
        panjang = p;
        lebar = l;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}

class HitungLuasHitam {
    public double hitungSelisih(PersegiPanjang besar, PersegiPanjang kecil) {
        return besar.hitungLuas() - kecil.hitungLuas();
    }
}
    


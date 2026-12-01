package P8;

public class DataNilai {
    double rataRata;

    public DataNilai(double rataRata) {
        this.rataRata = rataRata;
    }
}

class HitungRataRata {
    public DataNilai prosesRataRata(double[] nilai) {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        double hasil = total / nilai.length;
        return new DataNilai(hasil);
    }
}
    


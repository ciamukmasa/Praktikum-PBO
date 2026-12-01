package P8;

public class Faktorial {
    public int hitung(int bilangan) {
        if (bilangan == 0 || bilangan == 1) {
            return 1;
        } else {
            return bilangan * hitung(bilangan - 1);
        }
    }
}


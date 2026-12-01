package P8;

public class Biner {
    public void konversi(int n) {
        if (n > 0) {
            konversi(n / 2);
            System.out.print(n % 2);
        }
    }
}
    


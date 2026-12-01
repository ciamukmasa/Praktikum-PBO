
package P8;

public class Pangkat {
    public int hitung(int basis, int eksponen) {
        int hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}


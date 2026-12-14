
package P10;

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Sedan", "Toyota Corolla", "Darat");
        Pesawat pesawat = new Pesawat("Boeing 737", "Garuda Indonesia", "Udara");
        KapalLaut kapal = new KapalLaut("Feri", "KM Kelud", "Laut");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}

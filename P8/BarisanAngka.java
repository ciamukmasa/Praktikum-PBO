package P8;

public class BarisanAngka {

    int[] angka;

    public BarisanAngka(int[] angka) {
        this.angka = angka;
    }

    public void tampilkan() {
        System.out.print("{");
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);
            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
    

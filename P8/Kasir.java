package P8;

public class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon;

    // Overload Constructor 1
    public Kasir(double harga) {
        this.hargaBarang = harga;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    // Overload Constructor 2
    public Kasir(double harga, int jumlah) {
        this.hargaBarang = harga;
        this.jumlahBarang = jumlah;
        this.diskon = 0;
    }

    // Overload Constructor 3
    public Kasir(double harga, int jumlah, double diskon) {
        this.hargaBarang = harga;
        this.jumlahBarang = jumlah;
        this.diskon = diskon;
    }

    public void cetakTotal() {
        double totalKotor = hargaBarang * jumlahBarang;
        double totalBersih = totalKotor - (totalKotor * diskon / 100);
        System.out.println("Harga: " + hargaBarang + ", Jumlah: " + jumlahBarang + ", Diskon: " + diskon + "%");
        System.out.println("Total Harga: " + totalBersih);
        System.out.println("-----------------------------------");
    }
}
    


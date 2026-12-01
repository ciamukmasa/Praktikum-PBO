package P8;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== MENJALANKAN LATIHAN PRAKTIKUM KELAS & OBJEK LANJUTAN ===");
        
        // 1. Faktorial
        System.out.println("\n--- 1. Program Faktorial ---");
        Faktorial fak = new Faktorial();
        System.out.print("Masukkan angka faktorial (misal 5): ");
        int angkaFak = scanner.nextInt();
        System.out.println("Hasil: " + fak.hitung(angkaFak));

        // 2. Pangkat
        System.out.println("\n--- 2. Program Pangkat ---");
        Pangkat png = new Pangkat();
        System.out.print("Masukkan basis: ");
        int basis = scanner.nextInt();
        System.out.print("Masukkan pangkat: ");
        int eks = scanner.nextInt();
        System.out.println("Hasil: " + png.hitung(basis, eks));

        // 3. Biner
        System.out.println("\n--- 3. Program Konversi Biner ---");
        Biner bin = new Biner();
        System.out.print("Masukkan bilangan bulat: ");
        int angkaBin = scanner.nextInt();
        System.out.print("Biner: ");
        if (angkaBin == 0) {
            System.out.println(0);
        } else {
            bin.konversi(angkaBin);
            System.out.println();
        }

        // 4. Kasir (Overload Constructor)
        System.out.println("\n--- 4. Program Kasir (Overload Constructor) ---");
        Kasir t1 = new Kasir(50000);
        Kasir t2 = new Kasir(20000, 3);
        Kasir t3 = new Kasir(100000, 2, 10);
        t1.cetakTotal();
        t2.cetakTotal();
        t3.cetakTotal();

        // 5. Luas Bidang Hitam (Objek sebagai Parameter)
        System.out.println("\n--- 5. Program Luas Bidang Hitam ---");
        PersegiPanjang pBesar = new PersegiPanjang(10, 5);
        PersegiPanjang pKecil = new PersegiPanjang(8, 4);
        HitungLuasHitam hlh = new HitungLuasHitam();
        System.out.println("Luas bidang hitam: " + hlh.hitungSelisih(pBesar, pKecil));

        // 6. Rata-rata (Objek sebagai Nilai Kembali)
        System.out.println("\n--- 6. Program Rata-rata (Return Object) ---");
        double[] dataNilai = {80, 85, 90, 75, 95};
        HitungRataRata hrr = new HitungRataRata();
        DataNilai hasilRata = hrr.prosesRataRata(dataNilai);
        System.out.println("Rata-rata nilai: " + hasilRata.rataRata);

        // 7. Barisan Angka (Pass-by-Reference)
        System.out.println("\n--- 7. Program Barisan Angka (Pass-by-Reference) ---");
        int[] dataBarisan = {6, 12, 24, 48, 96};
        BarisanAngka barisan = new BarisanAngka(dataBarisan);
        System.out.print("Barisan angka: ");
        barisan.tampilkan();
        
        scanner.close();
    }
}
    

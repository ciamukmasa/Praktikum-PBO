
package P9;

class Hewan {
    public void macamhewan() {
        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
    }
}

class Jenishewan extends Hewan {
    public void contohewan() {
        System.out.println("Contoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}

public class No1 {
    public static void main(String[] args) {
        Jenishewan j = new Jenishewan();
        j.macamhewan();
        j.contohewan();
    }
    
}

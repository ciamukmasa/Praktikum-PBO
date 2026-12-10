package P9;

class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class No3 {
    public static void main(String[] args) {
        Kubus kubus = new Kubus(4);
        System.out.println("Sisi kubus: " + kubus.getSisi());
        System.out.println("Volume kubus: " + kubus.hitungVolume()); // Output: 64.0
    }
}

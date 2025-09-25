package bangunruang;

public class Prisma extends BangunRuang {
    private double luasAlas, kelilingAlas, tinggi;

    public Prisma(double luasAlas, double kelilingAlas, double tinggi) {
        this.luasAlas = luasAlas;
        this.kelilingAlas = kelilingAlas;
        this.tinggi = tinggi;
    }

    @Override
    public double hitungVolume() {
        return luasAlas * tinggi;
    }

    @Override
    public double hitungLuasPermukaan() {
        return (2 * luasAlas) + (kelilingAlas * tinggi);
    }
}

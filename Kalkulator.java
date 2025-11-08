// Ini adalah file mentah yang akan kita dokumentasikan
public class Kalkulator {

    public int tambah(int angkaPertama, int angkaKedua) {
        return angkaPertama + angkaKedua;
    }

    public int kurang(int angkaPertama, int angkaKedua) {
        return angkaPertama - angkaKedua;
    }

    public double bagi(int pembilang, int penyebut) {
        if (penyebut == 0) {
            throw new ArithmeticException("Penyebut tidak boleh nol!");
        }
        return (double) pembilang / penyebut;
    }
}
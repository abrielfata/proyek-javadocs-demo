/**
 * Kelas Kalkulator menyediakan fungsi-fungsi dasar matematika.
 *
 * @author  Abriel Fata
 * @version 1.0
 * @since   2025-11-08 
 */
public class Kalkulator {

    /**
     * Metode ini digunakan untuk menjumlahkan dua bilangan bulat.
     *
     * @param angkaPertama Bilangan bulat pertama yang akan dijumlahkan.
     * @param angkaKedua   Bilangan bulat kedua yang akan dijumlahkan.
     * @return             Hasil penjumlahan.
     */
    public int tambah(int angkaPertama, int angkaKedua) {
        return angkaPertama + angkaKedua;
    }

    /**
     * Metode ini digunakan untuk mengurangkan dua bilangan bulat.
     *
     * @param angkaPertama Bilangan bulat utama (yang akan dikurangi).
     * @param angkaKedua   Bilangan bulat pengurang.
     * @return             Hasil pengurangan.
     */
    public int kurang(int angkaPertama, int angkaKedua) {
        return angkaPertama - angkaKedua;
    }

    /**
     * Metode ini digunakan untuk membagi dua bilangan bulat.
     *
     * @param pembilang Angka yang akan dibagi.
     * @param penyebut  Angka pembagi.
     * @return          Hasil bagi dalam bentuk double.
     * @throws ArithmeticException Jika penyebut adalah 0.
     */
    public double bagi(int pembilang, int penyebut) {
        if (penyebut == 0) {
            throw new ArithmeticException("Penyebut tidak boleh nol!");
        }
        return (double) pembilang / penyebut;
    }
}
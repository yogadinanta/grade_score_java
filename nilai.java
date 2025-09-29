import java.util.Scanner;

public class nilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan Nama Mahasiswa = ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nilai Tugas (20%) = ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS (30%) = ");
        double uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS (50%) = ");
        double uas = input.nextDouble();

        // Hitung nilai akhir
        double nilaiAkhir = (tugas * 0.2) + (uts * 0.3) + (uas * 0.5);

        // Tentukan huruf nilai
        char huruf;
        if (nilaiAkhir >= 80 && nilaiAkhir <= 100) {
            huruf = 'A';
        } else if (nilaiAkhir >= 70) {
            huruf = 'B';
        } else if (nilaiAkhir >= 60) {
            huruf = 'C';
        } else if (nilaiAkhir >= 50) {
            huruf = 'D';
        } else {
            huruf = 'E';
        }

        // Output hasil
        System.out.println("==================================================");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Akhir    : " + nilaiAkhir);
        System.out.println("Huruf          : " + huruf);

        input.close();
    }
}
public class Main {
    public static void main(String[] args) {
        // Membuat array 2 dimensi
        int[][] angka = {
            {2, 4, 6},
            {1, 3, 5},
            {7, 9, 11}
        };

        int total = 0;

        // a. Menampilkan isi matriks
        System.out.println("Isi Matriks:");
        for (int i = 0; i < angka.length; i++) {           // baris
            for (int j = 0; j < angka[i].length; j++) {    // kolom
                System.out.print(angka[i][j] + " ");
                total += angka[i][j]; // b. Menjumlahkan semua elemen
            }
            System.out.println(); // pindah ke baris berikutnya
        }

        // c. Menampilkan hasil penjumlahan
        System.out.println("\nJumlah semua elemen = " + total);
    }
}
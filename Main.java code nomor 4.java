public class Main {
    public static void main(String[] args) {
        // Deklarasi array
        int[] bilangan = new int[5];

        // Mengisi array dengan angka 1–5
        for (int i = 0; i < bilangan.length; i++) {
            bilangan[i] = i + 1;
        }

        // Menampilkan elemen dengan for-each loop
        System.out.println("Isi array:");
        for (int angka : bilangan) {
            System.out.println(angka);
        }
    }
}
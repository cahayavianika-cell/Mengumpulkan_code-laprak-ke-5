public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        System.out.println("Pola Zig-Zag:");

        // Baris atas (angka dengan indeks genap)
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                System.out.print(arr[i] + "   "); // beri jarak antar angka
            } else {
                System.out.print("    "); // beri spasi untuk posisi zigzag
            }
        }

        System.out.println(); // pindah ke baris baru

        // Baris bawah (angka dengan indeks ganjil)
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 != 0) {
                System.out.print(" " + arr[i] + "  "); // beri sedikit spasi kiri
            } else {
                System.out.print("    "); // kosongkan posisi angka genap
            }
        }
    }
}

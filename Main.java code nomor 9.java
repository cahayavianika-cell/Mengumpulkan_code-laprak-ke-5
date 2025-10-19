public class Main {
    public static void main(String[] args) {
        int[] data = new int[5];

        // Perulangan yang benar
        for(int i = 0; i < data.length; i++) {
            data[i] = i * 2;
        }

        // Menampilkan isi array
        for(int j = 0; j < data.length; j++) {
            System.out.println(data[j]);
        }
    }
}
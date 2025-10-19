public class Main {
    public static void main(String[] args) {
        // a. Membuat array String berisi 5 nama hewan
        String[] hewan = {"Kucing", "Anjing", "Kelinci", "Burung", "Ikan"};

        // b. Menggunakan for loop untuk mencetak semua nama hewan
        System.out.println("Daftar hewan di kebun binatang Bu Yuyun:");
        for (int i = 0; i < hewan.length; i++) {
            // c. Menampilkan hasil sesuai urutan penyimpanan
            System.out.println(hewan[i]);
        }
    }
}

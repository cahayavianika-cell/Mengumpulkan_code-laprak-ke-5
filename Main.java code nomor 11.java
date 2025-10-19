public class Main {
    public static void main(String[] args) {
        // a. Menyimpan beberapa objek Mahasiswa ke dalam array
        Mahasiswa[] data = {
            new Mahasiswa("King Zaki", 95),
            new Mahasiswa("Prince Ardi", 85),
            new Mahasiswa("Ajudan Farash", 60)
        };

        // b. Menampilkan semua data
        System.out.println("Data Mahasiswa:");
        for (Mahasiswa m : data) {
            System.out.println("Nama: " + m.getNama() + " - Nilai: " + m.getNilai());
        }

        // c. Mencari mahasiswa dengan nilai tertinggi
        Mahasiswa tertinggi = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i].getNilai() > tertinggi.getNilai()) {
                tertinggi = data[i];
            }
        }

        // Menampilkan hasil
        System.out.println("\nMahasiswa dengan nilai tertinggi: "
                + tertinggi.getNama() + " (" + tertinggi.getNilai() + ")");
    }
}
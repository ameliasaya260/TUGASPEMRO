import java.io.*;

public class Main {

    public static void main(String[] args) {

        
        Mahasiswa m1 = new Mahasiswa("Andi", "M001", "Teknik Informatika");
        Dosen d1 = new Dosen("Budi", "D001", "Pemrograman Java");
        Karyawan k1 = new Karyawan("Citra", "K001", "Tata Usaha");

        String namaFile = "data_anggota.txt";

        
        simpanMahasiswa(m1, namaFile);
        simpanDosen(d1, namaFile);
        simpanKaryawan(k1, namaFile);

        System.out.println("Data berhasil disimpan.\n");

        
        System.out.println("Data hasil baca file:");
        bacaAnggota(namaFile);
    }

    
    public static void simpanMahasiswa(Mahasiswa m, String namaFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile, true));
            bw.write(m.status + ";" + m.nama + ";" + m.id + ";" + m.jurusan);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data mahasiswa.");
        }
    }

    
    public static void simpanDosen(Dosen d, String namaFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile, true));
            bw.write(d.status + ";" + d.nama + ";" + d.id + ";" + d.mataKuliah);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data dosen.");
        }
    }

    
    public static void simpanKaryawan(Karyawan k, String namaFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile, true));
            bw.write(k.status + ";" + k.nama + ";" + k.id + ";" + k.bagian);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data karyawan.");
        }
    }

    
    public static void bacaAnggota(String namaFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(namaFile));
            String baris;

            while ((baris = br.readLine()) != null) {
                String[] data = baris.split(";");
                String status = data[0];
                String nama = data[1];
                String id = data[2];
                String keterangan = data[3];

                System.out.println("-----------------------------");

                if (status.equals("Mahasiswa")) {
                    Mahasiswa temp = new Mahasiswa(nama, id, keterangan);
                    temp.tampilkan();
                } else if (status.equals("Dosen")) {
                    Dosen temp = new Dosen(nama, id, keterangan);
                    temp.tampilkan();
                } else if (status.equals("Karyawan")) {
                    Karyawan temp = new Karyawan(nama, id, keterangan);
                    temp.tampilkan();
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Gagal membaca file.");
        }
    }
}
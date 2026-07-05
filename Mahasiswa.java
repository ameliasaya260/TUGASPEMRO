public class Mahasiswa extends Anggota {
    String jurusan;

    public Mahasiswa(String nama, String id, String jurusan) {
        super(nama, id, "Mahasiswa");
        this.jurusan = jurusan;
    }

    public void tampilkan() {
        super.tampilkan();
        System.out.println("Jurusan : " + jurusan);
    }
}
public class Dosen extends Anggota {
    String mataKuliah;

    public Dosen(String nama, String id, String mataKuliah) {
        super(nama, id, "Dosen");
        this.mataKuliah = mataKuliah;
    }

    public void tampilkan() {
        super.tampilkan();
        System.out.println("Mengajar : " + mataKuliah);
    }
}
public class Karyawan extends Anggota {
    String bagian;

    public Karyawan(String nama, String id, String bagian) {
        super(nama, id, "Karyawan");
        this.bagian = bagian;
    }

    public void tampilkan() {
        super.tampilkan();
        System.out.println("Bagian : " + bagian);
    }
}
public class Anggota {
    String nama;
    String id;
    String status;

    public Anggota(String nama, String id, String status) {
        this.nama = nama;
        this.id = id;
        this.status = status;
    }

    public void tampilkan() {
        System.out.println("Nama  : " + nama);
        System.out.println("ID    : " + id);
        System.out.println("Status : " + status);
    }
}
package datamahasiswamvc.model;

public class Mahasiswa {
    private String nim;
    private String nama;
    private int idJurusan;
    private int idKelas;
    private String namaJurusan;
    private String namaKelas;

    public Mahasiswa(String nim, String nama, int idJurusan, int idKelas) {
        this.nim = nim;
        this.nama = nama;
        this.idJurusan = idJurusan;
        this.idKelas = idKelas;
    }

    public Mahasiswa(String nim, String nama, int idJurusan, int idKelas,
                     String namaJurusan, String namaKelas) {
        this(nim, nama, idJurusan, idKelas);
        this.namaJurusan = namaJurusan;
        this.namaKelas = namaKelas;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public int getIdJurusan() { return idJurusan; }
    public void setIdJurusan(int idJurusan) { this.idJurusan = idJurusan; }
    public int getIdKelas() { return idKelas; }
    public void setIdKelas(int idKelas) { this.idKelas = idKelas; }
    public String getNamaJurusan() { return namaJurusan; }
    public String getNamaKelas() { return namaKelas; }
}

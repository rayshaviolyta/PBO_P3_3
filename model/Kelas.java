package datamahasiswamvc.model;

public class Kelas {
    private final int idKelas;
    private final String namaKelas;

    public Kelas(int idKelas, String namaKelas) {
        this.idKelas = idKelas;
        this.namaKelas = namaKelas;
    }

    public int getIdKelas() {
        return idKelas;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    @Override
    public String toString() {
        return namaKelas;
    }
}

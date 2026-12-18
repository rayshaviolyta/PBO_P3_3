package datamahasiswamvc.model;

public class Jurusan {
    private final int idJurusan;
    private final String namaJurusan;

    public Jurusan(int idJurusan, String namaJurusan) {
        this.idJurusan = idJurusan;
        this.namaJurusan = namaJurusan;
    }

    public int getIdJurusan() {
        return idJurusan;
    }

    public String getNamaJurusan() {
        return namaJurusan;
    }

    @Override
    public String toString() {
        return namaJurusan;
    }
}

package datamahasiswamvc.model;

import datamahasiswamvc.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {
    public List<Mahasiswa> getAll() throws SQLException {
        List<Mahasiswa> data = new ArrayList<>();
        String sql = "SELECT m.nim, m.nama, m.id_jurusan, m.id_kelas, " +
                     "j.nama_jurusan, k.nama_kelas " +
                     "FROM mahasiswa m " +
                     "LEFT JOIN jurusan j ON m.id_jurusan = j.id_jurusan " +
                     "LEFT JOIN kelas k ON m.id_kelas = k.id_kelas " +
                     "ORDER BY m.nim";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                data.add(new Mahasiswa(
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getInt("id_jurusan"),
                    rs.getInt("id_kelas"),
                    rs.getString("nama_jurusan"),
                    rs.getString("nama_kelas")
                ));
            }
        }
        return data;
    }

    public void insert(Mahasiswa m) throws SQLException {
        String sql = "INSERT INTO mahasiswa (nim, nama, id_jurusan, id_kelas) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNim());
            ps.setString(2, m.getNama());
            ps.setInt(3, m.getIdJurusan());
            ps.setInt(4, m.getIdKelas());
            ps.executeUpdate();
        }
    }

    public void update(Mahasiswa m) throws SQLException {
        String sql = "UPDATE mahasiswa SET nama = ?, id_jurusan = ?, id_kelas = ? WHERE nim = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNama());
            ps.setInt(2, m.getIdJurusan());
            ps.setInt(3, m.getIdKelas());
            ps.setString(4, m.getNim());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data dengan NIM tersebut tidak ditemukan.");
            }
        }
    }

    public void delete(String nim) throws SQLException {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data dengan NIM tersebut tidak ditemukan.");
            }
        }
    }
}

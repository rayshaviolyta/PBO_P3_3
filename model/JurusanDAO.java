package datamahasiswamvc.model;

import datamahasiswamvc.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JurusanDAO {
    public List<Jurusan> getAllJurusan() throws SQLException {
        List<Jurusan> daftar = new ArrayList<>();
        String sql = "SELECT id_jurusan, nama_jurusan FROM jurusan ORDER BY nama_jurusan";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new Jurusan(
                    rs.getInt("id_jurusan"),
                    rs.getString("nama_jurusan")
                ));
            }
        }
        return daftar;
    }

    public boolean tambahJurusan(String namaJurusan) throws SQLException {
        String sql = "INSERT INTO jurusan (nama_jurusan) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaJurusan);
            return ps.executeUpdate() > 0;
        }
    }
}

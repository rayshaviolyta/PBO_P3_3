package datamahasiswamvc.model;

import datamahasiswamvc.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KelasDAO {
    public List<Kelas> getAllKelas() throws SQLException {
        List<Kelas> daftar = new ArrayList<>();
        String sql = "SELECT id_kelas, nama_kelas FROM kelas ORDER BY nama_kelas";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new Kelas(
                    rs.getInt("id_kelas"),
                    rs.getString("nama_kelas")
                ));
            }
        }
        return daftar;
    }

    public boolean tambahKelas(String namaKelas) throws SQLException {
        String sql = "INSERT INTO kelas (nama_kelas) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, namaKelas);
            return ps.executeUpdate() > 0;
        }
    }
}

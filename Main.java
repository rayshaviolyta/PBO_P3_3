package datamahasiswamvc;

import datamahasiswamvc.config.DatabaseConnection;
import datamahasiswamvc.controller.MahasiswaController;
import datamahasiswamvc.model.MahasiswaDAO;
import datamahasiswamvc.view.MahasiswaView;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                DatabaseConnection.testConnection();

                MahasiswaView view = new MahasiswaView();
                MahasiswaDAO dao = new MahasiswaDAO();
                new MahasiswaController(view, dao);
                view.setVisible(true);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Koneksi database gagal.\n"
                        + "Pastikan MySQL aktif, database sudah dibuat, "
                        + "dan pengaturan DB_URL, DB_USER, serta DB_PASSWORD benar.\n\n"
                        + e.getMessage(),
                    "Kesalahan Koneksi",
                    JOptionPane.ERROR_MESSAGE
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Aplikasi gagal dijalankan:\n" + e.getMessage(),
                    "Kesalahan Aplikasi",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}

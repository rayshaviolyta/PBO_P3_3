package datamahasiswamvc.controller;

import datamahasiswamvc.model.*;
import datamahasiswamvc.view.MahasiswaView;
import javax.swing.event.ListSelectionEvent;
import java.sql.SQLException;
import java.util.List;

public class MahasiswaController {
    private final MahasiswaView view;
    private final MahasiswaDAO dao;
    private final JurusanDAO jurusanDAO = new JurusanDAO();
    private final KelasDAO kelasDAO = new KelasDAO();

    public MahasiswaController(MahasiswaView view, MahasiswaDAO dao) {
        this.view = view;
        this.dao = dao;
        view.btnTambah.addActionListener(e -> tambah());
        view.btnUbah.addActionListener(e -> ubah());
        view.btnHapus.addActionListener(e -> hapus());
        view.btnBersihkan.addActionListener(e -> view.clearForm());
        view.table.getSelectionModel().addListSelectionListener(this::pilihBaris);
        muatPilihan();
        tampilkanData();
    }

    private void muatPilihan() {
        try {
            List<Jurusan> jurusan = jurusanDAO.getAllJurusan();
            List<Kelas> kelas = kelasDAO.getAllKelas();
            view.cmbJurusan.removeAllItems();
            view.cmbKelas.removeAllItems();
            for (Jurusan j : jurusan) view.cmbJurusan.addItem(j);
            for (Kelas k : kelas) view.cmbKelas.addItem(k);
            if (jurusan.isEmpty()) view.showMessage("Tabel jurusan masih kosong. Tambahkan data jurusan terlebih dahulu.");
            if (kelas.isEmpty()) view.showMessage("Tabel kelas masih kosong. Tambahkan data kelas terlebih dahulu.");
        } catch (SQLException e) {
            view.showMessage("Gagal memuat pilihan jurusan/kelas:\n" + e.getMessage());
        }
    }

    private void tampilkanData() {
        try {
            view.tableModel.setRowCount(0);
            for (Mahasiswa m : dao.getAll()) {
                view.tableModel.addRow(new Object[]{
                    m.getNim(), m.getNama(),
                    m.getNamaJurusan() == null ? "(jurusan tidak ditemukan)" : m.getNamaJurusan(),
                    m.getNamaKelas() == null ? "(kelas tidak ditemukan)" : m.getNamaKelas()
                });
            }
        } catch (SQLException e) {
            view.showMessage("Gagal mengambil data mahasiswa:\n" + e.getMessage());
        }
    }

    private Mahasiswa bacaForm() {
        String nim = view.txtNim.getText().trim();
        String nama = view.txtNama.getText().trim();
        Jurusan jurusan = (Jurusan) view.cmbJurusan.getSelectedItem();
        Kelas kelas = (Kelas) view.cmbKelas.getSelectedItem();
        if (nim.isEmpty() || nama.isEmpty()) {
            view.showMessage("NIM dan nama wajib diisi.");
            return null;
        }
        if (jurusan == null || kelas == null) {
            view.showMessage("Pilih jurusan dan kelas terlebih dahulu.");
            return null;
        }
        return new Mahasiswa(nim, nama, jurusan.getIdJurusan(), kelas.getIdKelas());
    }

    private void tambah() {
        Mahasiswa m = bacaForm();
        if (m == null) return;
        try {
            dao.insert(m);
            view.showMessage("Data mahasiswa berhasil ditambahkan.");
            view.clearForm();
            tampilkanData();
        } catch (SQLException e) {
            view.showMessage("Gagal menambahkan data:\n" + e.getMessage());
        }
    }

    private void ubah() {
        if (view.table.getSelectedRow() < 0) {
            view.showMessage("Pilih data pada tabel yang ingin diubah.");
            return;
        }
        Mahasiswa m = bacaForm();
        if (m == null) return;
        try {
            dao.update(m);
            view.showMessage("Data mahasiswa berhasil diubah.");
            view.clearForm();
            tampilkanData();
        } catch (SQLException e) {
            view.showMessage("Gagal mengubah data:\n" + e.getMessage());
        }
    }

    private void hapus() {
        String nim = view.txtNim.getText().trim();
        if (nim.isEmpty() || view.table.getSelectedRow() < 0) {
            view.showMessage("Pilih data yang ingin dihapus dari tabel.");
            return;
        }
        if (!view.confirm("Yakin ingin menghapus data NIM " + nim + "?")) return;
        try {
            dao.delete(nim);
            view.showMessage("Data mahasiswa berhasil dihapus.");
            view.clearForm();
            tampilkanData();
        } catch (SQLException e) {
            view.showMessage("Gagal menghapus data:\n" + e.getMessage());
        }
    }

    private void pilihBaris(ListSelectionEvent event) {
        if (event.getValueIsAdjusting()) return;
        int selected = view.table.getSelectedRow();
        if (selected < 0) return;
        int row = view.table.convertRowIndexToModel(selected);
        String nim = String.valueOf(view.tableModel.getValueAt(row, 0));
        try {
            for (Mahasiswa m : dao.getAll()) {
                if (m.getNim().equals(nim)) {
                    view.txtNim.setText(m.getNim());
                    view.txtNama.setText(m.getNama());
                    pilihJurusan(m.getIdJurusan());
                    pilihKelas(m.getIdKelas());
                    view.txtNim.setEditable(false);
                    break;
                }
            }
        } catch (SQLException e) {
            view.showMessage("Gagal memilih data:\n" + e.getMessage());
        }
    }

    private void pilihJurusan(int id) {
        for (int i = 0; i < view.cmbJurusan.getItemCount(); i++) {
            if (view.cmbJurusan.getItemAt(i).getIdJurusan() == id) {
                view.cmbJurusan.setSelectedIndex(i);
                return;
            }
        }
    }

    private void pilihKelas(int id) {
        for (int i = 0; i < view.cmbKelas.getItemCount(); i++) {
            if (view.cmbKelas.getItemAt(i).getIdKelas() == id) {
                view.cmbKelas.setSelectedIndex(i);
                return;
            }
        }
    }
}

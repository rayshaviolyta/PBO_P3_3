package datamahasiswamvc.view;

import datamahasiswamvc.model.Jurusan;
import datamahasiswamvc.model.Kelas;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MahasiswaView extends JFrame {
    public final JTextField txtNim = new JTextField(25);
    public final JTextField txtNama = new JTextField(25);
    public final JComboBox<Jurusan> cmbJurusan = new JComboBox<>();
    public final JComboBox<Kelas> cmbKelas = new JComboBox<>();

    public final JButton btnTambah = new JButton("Tambah");
    public final JButton btnUbah = new JButton("Ubah");
    public final JButton btnHapus = new JButton("Hapus");
    public final JButton btnBersihkan = new JButton("Bersihkan");

    public final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"NIM", "Nama", "Jurusan", "Kelas"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    public final JTable table = new JTable(tableModel);

    public MahasiswaView() {
        setTitle("Aplikasi Data Mahasiswa (MVC - MySQL)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("FORM INPUT DATA MAHASISWA");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(12, 5, 5, 5));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "NIM", txtNim);
        addRow(form, gbc, 1, "Nama", txtNama);
        addRow(form, gbc, 2, "Jurusan", cmbJurusan);
        addRow(form, gbc, 3, "Kelas", cmbKelas);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttons.add(btnTambah); buttons.add(btnUbah);
        buttons.add(btnHapus); buttons.add(btnBersihkan);

        JPanel top = new JPanel(new BorderLayout());
        top.add(heading, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Data Mahasiswa"));

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(new JLabel("  Pilih baris tabel untuk mengubah atau menghapus data."), BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row,
                        String label, Component field) {
        gbc.gridy = row;
        gbc.gridx = 0; gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(field, gbc);
    }

    public void clearForm() {
        txtNim.setText("");
        txtNama.setText("");
        if (cmbJurusan.getItemCount() > 0) cmbJurusan.setSelectedIndex(0);
        if (cmbKelas.getItemCount() > 0) cmbKelas.setSelectedIndex(0);
        table.clearSelection();
        txtNim.setEditable(true);
        txtNim.requestFocusInWindow();
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public boolean confirm(String message) {
        return JOptionPane.showConfirmDialog(this, message, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}

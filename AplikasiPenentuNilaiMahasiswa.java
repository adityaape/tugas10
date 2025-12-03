import javax.swing.*;
import java.awt.event.*;

public class AplikasiPenentuNilaiMahasiswa extends JFrame {

    JTextField txtNama, txtTugas, txtUTS, txtUAS;
    JLabel lblOutNama, lblOutRata, lblOutGrade, lblOutHasil;

    public AplikasiPenentuNilaiMahasiswa() {
        setTitle("Aplikasi Penentu Nilai Mahasiswa");
        setLayout(null);
        setSize(600, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lNama = new JLabel("Nama Lengkap");
        lNama.setBounds(50, 20, 150, 25);
        add(lNama);

        txtNama = new JTextField();
        txtNama.setBounds(200, 20, 300, 25);
        add(txtNama);

        JLabel lTugas = new JLabel("Tugas Murni");
        lTugas.setBounds(50, 70, 150, 25);
        add(lTugas);

        txtTugas = new JTextField();
        txtTugas.setBounds(200, 70, 100, 25);
        add(txtTugas);

        JLabel lUTS = new JLabel("Nilai UTS");
        lUTS.setBounds(50, 110, 150, 25);
        add(lUTS);

        txtUTS = new JTextField();
        txtUTS.setBounds(200, 110, 100, 25);
        add(txtUTS);

        JLabel lUAS = new JLabel("Nilai UAS");
        lUAS.setBounds(50, 150, 150, 25);
        add(lUAS);

        txtUAS = new JTextField();
        txtUAS.setBounds(200, 150, 100, 25);
        add(txtUAS);

        lblOutNama = new JLabel("Nama : -");
        lblOutNama.setBounds(350, 70, 200, 25);
        add(lblOutNama);

        lblOutRata = new JLabel("Nilai Rata-rata : -");
        lblOutRata.setBounds(350, 110, 200, 25);
        add(lblOutRata);

        lblOutGrade = new JLabel("Grade : -");
        lblOutGrade.setBounds(350, 150, 200, 25);
        add(lblOutGrade);

        lblOutHasil = new JLabel("Hasil : -");
        lblOutHasil.setBounds(350, 190, 200, 25);
        add(lblOutHasil);

        JButton btnHitung = new JButton("Hitung");
        btnHitung.setBounds(80, 230, 100, 30);
        add(btnHitung);

        JButton btnBersih = new JButton("Bersihkan");
        btnBersih.setBounds(190, 230, 100, 30);
        add(btnBersih);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(300, 230, 100, 30);
        add(btnSimpan);

        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setBounds(410, 230, 100, 30);
        add(btnKeluar);

        btnHitung.addActionListener(e -> {
            double tugas = Double.parseDouble(txtTugas.getText());
            double uts = Double.parseDouble(txtUTS.getText());
            double uas = Double.parseDouble(txtUAS.getText());

            double rata = (tugas + uts + uas) / 3;
            String grade, hasil;

            if (rata >= 80) grade = "A";
            else if (rata >= 70) grade = "B";
            else if (rata >= 60) grade = "C";
            else grade = "D";

            hasil = (rata >= 60) ? "Lulus" : "Tidak Lulus";

            lblOutNama.setText("Nama : " + txtNama.getText());
            lblOutRata.setText("Nilai Rata-rata : " + rata);
            lblOutGrade.setText("Grade : " + grade);
            lblOutHasil.setText("Hasil : " + hasil);
        });

        btnBersih.addActionListener(e -> {
            txtNama.setText("");
            txtTugas.setText("");
            txtUTS.setText("");
            txtUAS.setText("");
            lblOutNama.setText("Nama : -");
            lblOutRata.setText("Nilai Rata-rata : -");
            lblOutGrade.setText("Grade : -");
            lblOutHasil.setText("Hasil : -");
        });

        btnSimpan.addActionListener(e -> JOptionPane.showMessageDialog(null, "Data berhasil disimpan!"));
        btnKeluar.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        new AplikasiPenentuNilaiMahasiswa().setVisible(true);
    }
}
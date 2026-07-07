/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package perpustakaan_kelompok4_tifrp24a;

/**
 *
 * @author Maulana Yusuf S
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.Calendar;
import java.sql.Date;

public class FormPeminjaman extends javax.swing.JFrame {

    private void tampilDataBuku() {
        //inisialisasi model tabel
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id buku"); //menambahkan kolom id buku ke model
        model.addColumn("Judul"); //menambahkan kolom judul ke model
        model.addColumn("Penulis"); //menambahkan kolom penulis ke model
        model.addColumn("Penerbit"); //menambahkan kolom penerbit ke model
        model.addColumn("Jumlah"); //menambahkan kolom jumlah ke model

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //mengambil data dari table buku, menggunakan * karena ingin mengambil semua kolom pada table buku
            String sql = "SELECT * FROM buku";
            Statement stmt = conn.createStatement(); //membuat objek statement untuk menjalankan query
            ResultSet rs = stmt.executeQuery(sql); //mengeksekusi query SELECT dan menyimpan hasilnya di ResultSet

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{ //menambahkan baris baru ke DefaultTableModel
                    rs.getInt("id_buku"), //mengambil nilai dari kolom id_buku sebagai Integer
                    rs.getString("judul"), //mengambil nilai dari kolom judul, penulis, penerbit sebagai String
                    rs.getString("penulis"),
                    rs.getString("penerbit"),
                    rs.getInt("jumlah") //mengambil nilai dari kolom "jumlah" sebagai integer
                });
            }
            tblBuku.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblBuku
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }

    private void tampilDataPeminjam() {
        //inisialisasi model tabel
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id peminjaman"); //menambahkan kolom id peminjam ke model
        model.addColumn("Judul"); //menambahkan kolom judul ke model
        model.addColumn("Tanggal pinjam"); //menambahkan kolom tanggal pinjam ke model
        model.addColumn("Batas kembali"); //menambahkan kolom batas kembali ke model
        model.addColumn("Tanggal kembali"); //menambahkan kolom tanggal kembali ke model
        model.addColumn("Denda"); //menambahkan kolom denda ke model
        model.addColumn("Status"); //menambahkan kolom status ke model

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //mengambil data dari table buku, menggunakan * karena ingin mengambil semua kolom pada table buku
            String sql = "SELECT p.id_peminjaman, b.judul, p.tanggal_pinjam, p.batas_kembali, p.tanggal_kembali, p.denda, p.status "
                    + "FROM peminjaman p "
                    + "JOIN buku b ON p.id_buku = b.id_buku ";
            Statement stmt = conn.createStatement(); //membuat objek statement untuk menjalankan query
            ResultSet rs = stmt.executeQuery(sql); //mengeksekusi query SELECT dan menyimpan hasilnya di ResultSet

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{ //menambahkan baris baru ke DefaultTableModel
                    rs.getInt("id_peminjaman"), //mengambil nilai dari kolom id_peminjaman sebagai Integer
                    rs.getString("judul"), //mengambil nilai dari kolom judul dan status sebagai String
                    rs.getDate("tanggal_pinjam"), //mengambil nilai dari tanggal pinjam, batas kembali, tanggal kembali sebagai date
                    rs.getDate("batas_kembali"),
                    rs.getDate("tanggal_kembali"),
                    rs.getDouble("denda"), //mengambil nilai dari denda sebagai double
                    rs.getString("status")
                });
            }
            tblPeminjaman.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblBuku
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }

    private void clearFormBukuPeminjaman() {
        tfIdBuku.setText("");
        tfJudul.setText("");
        tfPenerbit.setText("");
        tfPenulis.setText("");
        tfJumlah.setText("");
    }

    /**
     * Creates new form FormPeminjaman
     */
    public FormPeminjaman() {
        initComponents();
        tampilDataPeminjam();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        LblLogin = new javax.swing.JLabel();
        LblJudulBuku = new javax.swing.JLabel();
        tfJudulBukuCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuku = new javax.swing.JTable();
        LblAndaLoginSbg = new javax.swing.JLabel();
        tfUsername = new javax.swing.JTextField();
        LblIdPengguna = new javax.swing.JLabel();
        tfIdPengguna = new javax.swing.JTextField();
        btnPinjam = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPeminjaman = new javax.swing.JTable();
        LblJudul = new javax.swing.JLabel();
        LblPenulis = new javax.swing.JLabel();
        LblPenerbit = new javax.swing.JLabel();
        LblJumlahStok = new javax.swing.JLabel();
        tfJudul = new javax.swing.JTextField();
        tfPenulis = new javax.swing.JTextField();
        tfPenerbit = new javax.swing.JTextField();
        tfJumlah = new javax.swing.JTextField();
        LblIdBuku = new javax.swing.JLabel();
        tfIdBuku = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setBackground(new java.awt.Color(204, 204, 255));

        LblLogin.setFont(new java.awt.Font("Mhiora", 1, 24)); // NOI18N
        LblLogin.setForeground(new java.awt.Color(51, 51, 51));
        LblLogin.setText("Form peminjaman buku");

        LblJudulBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJudulBuku.setForeground(new java.awt.Color(51, 51, 51));
        LblJudulBuku.setText("Judul buku:");

        btnCari.setBackground(new java.awt.Color(153, 255, 153));
        btnCari.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnCari.setForeground(new java.awt.Color(51, 51, 51));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tblBuku.setBackground(new java.awt.Color(255, 204, 255));
        tblBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N
        tblBuku.setForeground(new java.awt.Color(51, 51, 51));
        tblBuku.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBuku);

        LblAndaLoginSbg.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblAndaLoginSbg.setForeground(new java.awt.Color(51, 51, 51));
        LblAndaLoginSbg.setText("Anda login sebagai:");

        LblIdPengguna.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblIdPengguna.setForeground(new java.awt.Color(51, 51, 51));
        LblIdPengguna.setText("Id pengguna:");

        btnPinjam.setBackground(new java.awt.Color(153, 255, 153));
        btnPinjam.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnPinjam.setForeground(new java.awt.Color(51, 51, 51));
        btnPinjam.setText("Pinjam");
        btnPinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPinjamActionPerformed(evt);
            }
        });

        btnKembali.setBackground(new java.awt.Color(255, 102, 102));
        btnKembali.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnKembali.setForeground(new java.awt.Color(51, 51, 51));
        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        tblPeminjaman.setBackground(new java.awt.Color(255, 204, 255));
        tblPeminjaman.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N
        tblPeminjaman.setForeground(new java.awt.Color(51, 51, 51));
        tblPeminjaman.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblPeminjaman);

        LblJudul.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJudul.setForeground(new java.awt.Color(51, 51, 51));
        LblJudul.setText("Judul buku:");

        LblPenulis.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenulis.setForeground(new java.awt.Color(51, 51, 51));
        LblPenulis.setText("Penulis:");

        LblPenerbit.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenerbit.setForeground(new java.awt.Color(51, 51, 51));
        LblPenerbit.setText("Penerbit:");

        LblJumlahStok.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJumlahStok.setForeground(new java.awt.Color(51, 51, 51));
        LblJumlahStok.setText("Jumlah stok:");

        tfJudul.setBackground(new java.awt.Color(242, 242, 242));
        tfJudul.setEnabled(false);

        tfPenulis.setEnabled(false);

        tfPenerbit.setEnabled(false);

        tfJumlah.setEnabled(false);

        LblIdBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblIdBuku.setForeground(new java.awt.Color(51, 51, 51));
        LblIdBuku.setText("Id buku:");

        tfIdBuku.setEnabled(false);

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addComponent(LblAndaLoginSbg)
                        .addGap(18, 18, 18)
                        .addComponent(tfUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(backgroundLayout.createSequentialGroup()
                            .addComponent(LblJudulBuku)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tfJudulBukuCari, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(backgroundLayout.createSequentialGroup()
                            .addComponent(LblIdPengguna)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tfIdPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnCari)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addComponent(btnKembali)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnPinjam))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, backgroundLayout.createSequentialGroup()
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblJudul)
                            .addComponent(LblPenulis)
                            .addComponent(LblPenerbit)
                            .addComponent(LblJumlahStok)
                            .addComponent(LblIdBuku))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfJudul)
                            .addComponent(tfPenulis)
                            .addComponent(tfPenerbit)
                            .addComponent(tfJumlah)
                            .addComponent(tfIdBuku))))
                .addGap(20, 20, 20))
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(297, 297, 297)
                .addComponent(LblLogin)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(LblLogin)
                .addGap(18, 18, 18)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblIdBuku)
                            .addComponent(tfIdBuku, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJudul)
                            .addComponent(tfJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenulis)
                            .addComponent(tfPenulis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenerbit)
                            .addComponent(tfPenerbit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari)))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblAndaLoginSbg)
                            .addComponent(tfUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfIdPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblIdPengguna))
                        .addGap(18, 18, 18)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJudulBuku)
                            .addComponent(tfJudulBukuCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJumlahStok)
                            .addComponent(tfJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnPinjam)
                            .addComponent(btnKembali))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        //mengambil kata kunci pencarian dari tfJudulBuku
        String kataKunci = tfJudulBukuCari.getText();
        //menginisialisasi model tabel untuk hasil pencarian
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id buku"); //menambahkan kolom id ke model
        model.addColumn("Judul"); //menambahkan kolom judul ke model
        model.addColumn("Penulis"); //menambahkan kolom penulis ke model
        model.addColumn("Penerbit"); //menambahkan kolom penerbit ke model
        model.addColumn("Jumlah"); //menambahkan kolom jumlah ke model

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //mengambil data dari table buku, menggunakan * karena ingin mengambil semua kolom pada table buku
            String sql = "SELECT * FROM buku WHERE judul LIKE?";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query sql
            //(%) adalah wildcard dalam SQL LIKE yang berarti pencocokan pola string
            pst.setString(1, "%" + kataKunci + "%"); //mencari judul yang mengandung kataKunci
            //mengeksekusi query
            ResultSet rs = pst.executeQuery();

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_buku"), //mengambil nilai dari kolom id_buku dan jumlah sebagai Integer
                    rs.getString("judul"), //mengambil nilai dari kolom judul, penulis, penerbit sebagai String
                    rs.getString("penulis"),
                    rs.getString("penerbit"),
                    rs.getInt("jumlah")
                });
            }
            tblBuku.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblBuku
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBukuMouseClicked
        //mendapatkan index baris yang dipilih
        int row = tblBuku.getSelectedRow();
        tfIdBuku.setText(tblBuku.getValueAt(row, 0).toString()); //mengisi tfIdBuku dari kolom 0
        tfJudul.setText(tblBuku.getValueAt(row, 1).toString()); //mengisi tfJudul dari kolom 1
        tfPenulis.setText(tblBuku.getValueAt(row, 2).toString()); //mengisi tfPenulis dari kolom 2
        tfPenerbit.setText(tblBuku.getValueAt(row, 3).toString()); //mengisi tfPenerbit dari kolom 3
        tfJumlah.setText(tblBuku.getValueAt(row, 4).toString()); //mengisi tfJumlah dari kolom 4
    }//GEN-LAST:event_tblBukuMouseClicked

    private void btnPinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPinjamActionPerformed
        // TODO add your handling code here:
        Connection conn = null; // Deklarasikan di luar try agar bisa diakses di finally
        PreparedStatement pst = null; // Deklarasikan di luar try agar bisa diakses di finally
        ResultSet rs = null; // Deklarasikan di luar try agar bisa diakses di finally
        try {
            //mengambil input dari text field
            String idPenggunaStr = tfIdPengguna.getText();
            String idBukuStr = tfIdBuku.getText();
            String judulBuku = tfJudul.getText();
            String penulis = tfPenulis.getText();
            String penerbit = tfPenerbit.getText();

            //validasi textfield harus diisi
            if (idPenggunaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Id pengguna belum terisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (idBukuStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih buku dari daftar buku yang tersedia.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            //konversi id ke integer
            int IdPenggunaInt = Integer.parseInt(idPenggunaStr);
            int IdBukuInt = Integer.parseInt(idBukuStr);

            //perhitungan tanggal pinjam dan batas kembali
            java.sql.Date tanggalPinjam = new java.sql.Date(System.currentTimeMillis()); //tanggal pinjam hari ini
            Calendar cal = Calendar.getInstance(); //buat objek kalender
            cal.setTime(tanggalPinjam); //set tanggal kalender ke tanggal pinjam
            cal.add(Calendar.DATE, 7); //7 hari untuk batas pengembalian
            java.sql.Date batasKembali = new java.sql.Date(cal.getTimeInMillis());

            double dendaAwal = 0.0; //denda awal 0.0 karena baru dipinjam

            //koneksi ke database
            conn = KoneksiDB.getConnection();

            //mengecek stok buku sebelum meminjam
            String stokSql = "SELECT jumlah FROM buku WHERE id_buku=?"; //query untuk mendapatkan jumlah stok buku
            pst = conn.prepareStatement(stokSql);
            pst.setInt(1, IdBukuInt);
            rs = pst.executeQuery();
            int stokBuku = 0;
            String stokJudul = judulBuku; 

            if (rs.next()) { //jika buku dengan ID tersebut ditemukan di database
                stokBuku = rs.getInt("jumlah"); //ambil jumlah stok buku
            }
            rs.close();
            if (stokBuku <= 0) { //jika stok 0 atau kurang dari 0
                JOptionPane.showMessageDialog(this, "Maaf, stok buku '" + stokJudul + "' tidak tersedia!", "Stok habis", JOptionPane.WARNING_MESSAGE);
                return; //hentikan peminjaman
            }

            //menambahkan data baru ke table peminjaman
            String sql = "INSERT INTO peminjaman (id_pengguna, id_buku, tanggal_pinjam, batas_kembali, denda, status) VALUES (?, ?, ?, ?, ?, 'dipinjam')";
            pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query
            pst.setInt(1, IdPenggunaInt); //parameter index dimulai dari 1, mengisi placeholder dengan judul buku dari tfJudul
            pst.setInt(2, IdBukuInt);
            pst.setDate(3, tanggalPinjam);
            pst.setDate(4, batasKembali);
            pst.setDouble(5, dendaAwal);
            //mengeksekusi query
            pst.executeUpdate();
            pst.close();

            //update stok buku -1
            String perbaruiStok = "UPDATE buku SET jumlah = jumlah -1 WHERE id_buku=?";
            pst = conn.prepareStatement(perbaruiStok);
            pst.setInt(1, IdBukuInt);
            int barisStok = pst.executeUpdate();

            if (barisStok > 0) {
                JOptionPane.showMessageDialog(this, "Peminjaman berhasil dan stok diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }

            clearFormBukuPeminjaman();
            tampilDataPeminjam();
            tampilDataBuku();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal meminjam buku: " + e.getMessage());
        }
    }//GEN-LAST:event_btnPinjamActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        //memeriksa apakah ada baris yang dipilih di tabel
        int barisUntukDikembalikan = tblPeminjaman.getSelectedRow(); //Mendapatkan indeks baris yang sedang dipilih di tblPeminjaman.
        if (barisUntukDikembalikan == -1) { //jika nilai yang diambil adalah -1, berarti tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih buku yang akan dikembalikan.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; // Hentikan eksekusi jika tidak ada baris yang dipilih
        }

        //ambil id  peminjaman dari baris yang dipilih dan validasi
        int idPeminjamanInt;
        try {

            idPeminjamanInt = Integer.parseInt(tblPeminjaman.getValueAt(barisUntukDikembalikan, 0).toString().trim());
        } catch (NumberFormatException e) {
            // jika ID yang diambil dari tabel bukan format angka yang valid, tangkap NumberFormatException.
            JOptionPane.showMessageDialog(this, "ID Peminjaman di tabel tidak valid.", "Error Input", JOptionPane.ERROR_MESSAGE);
            return; // Hentikan jika ID tidak valid
        }

        //tanggal pengembalian hari ini
        java.sql.Date tanggalPengembalian = new java.sql.Date(System.currentTimeMillis());

        //tarif denda per hari
        final double tarifDendaPerhari = 15000.0;

        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //batas kembali dan id buku untuk perhitungan denda dan update stok
            java.sql.Date tanggalHarusKembali = null; //variable menyimpan batas kemmbali
            int idBukuUntukUpdateStok = -1; //variable menyimpan id buku yang akan di perbarui stok

            //query untuk memilih batas_kembali dan id_buku dari tabel peminjaman
            //hanya mengambil data untuk id_peminjaman yang sesuai dan statusnya masih 'dipinjam'.
            String queryInfoPeminjaman = "SELECT batas_kembali, id_buku FROM peminjaman WHERE id_peminjaman = ? AND status = 'dipinjam'";
            try (PreparedStatement pstSelect = conn.prepareStatement(queryInfoPeminjaman)) {
                //mengatur parameter pertama (?) di query SELECT dengan nilai idPeminjamanInt.
                pstSelect.setInt(1, idPeminjamanInt);

                try (ResultSet rs = pstSelect.executeQuery()) { // Jalankan query SELECT
                    //jika record ditemukan (record peminjaman dengan ID tersebut dan status 'dipinjam'):
                    if (rs.next()) {
                        tanggalHarusKembali = rs.getDate("batas_kembali"); //ambil tanggal batas kembali
                        idBukuUntukUpdateStok = rs.getInt("id_buku"); //dapatkan ID buku untuk update stok
                    } else {
                        //jika data peminjaman telah dikembalikan
                        JOptionPane.showMessageDialog(this, "Buku sudah dikembalikan.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                        return; // Hentikan proses
                    }
                }
            }

            //hitung denda dan tentukan status pengembalian
            double dendaFinal = 0.0; //nilai denda akhir, default 0.0(jika tepat waktu)
            String statusFinal = "Dikembalikan"; //saat button kembali di klik maka status menjadi kembali
            long hariTerlambat = 0;  //jumlah hari keterlambatan

            if (tanggalPengembalian.after(tanggalHarusKembali)) {
                //jika tanggal pengembalian lebih lambat dari tanggal harus kembali
                long selisihMillis = tanggalPengembalian.getTime() - tanggalHarusKembali.getTime();
                //menghitung selisih waktu dalam mili detik
                hariTerlambat = selisihMillis / (1000 * 60 * 60 * 24); //konversi milidetik ke hari
                //membagi selisih millisecond dengan jumlah millisecond dalam sehari

                if (hariTerlambat == 0 && selisihMillis > 0) {
                    hariTerlambat = 1;
                }

                dendaFinal = hariTerlambat * tarifDendaPerhari; //menghitung total denda

                //informasi pengembalian
                JOptionPane.showMessageDialog(this, "Buku terlambat " + hariTerlambat + " hari.\nDenda: Rp " + (int) dendaFinal, "Denda Dikenakan", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Buku berhasil dikembalikan tepat waktu.", "Pengembalian", JOptionPane.INFORMATION_MESSAGE);
            }

            //memperbarui table peminjaman
            String sqlUpdatePeminjaman = "UPDATE peminjaman SET tanggal_kembali = ?, denda = ?, status = ? WHERE id_peminjaman = ?";
            try (PreparedStatement pstUpdatePeminjaman = conn.prepareStatement(sqlUpdatePeminjaman)) {
                pstUpdatePeminjaman.setDate(1, tanggalPengembalian);
                pstUpdatePeminjaman.setDouble(2, dendaFinal);
                pstUpdatePeminjaman.setString(3, statusFinal); // Status akan 'Dikembalikan'
                pstUpdatePeminjaman.setInt(4, idPeminjamanInt);
                pstUpdatePeminjaman.executeUpdate(); //mengeksekusi query

            }

            //update stok buku +1
            String sqlUpdateStok = "UPDATE buku SET jumlah = jumlah + 1 WHERE id_buku = ?";
            try (PreparedStatement pstUpdateStok = conn.prepareStatement(sqlUpdateStok)) {
                pstUpdateStok.setInt(1, idBukuUntukUpdateStok);
                pstUpdateStok.executeUpdate();
            }

            tampilDataPeminjam(); // Refresh tabel peminjaman

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengembalikan buku: " + e.getMessage());
        }
    }//GEN-LAST:event_btnKembaliActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormPeminjaman.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormPeminjaman().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblAndaLoginSbg;
    private javax.swing.JLabel LblIdBuku;
    private javax.swing.JLabel LblIdPengguna;
    private javax.swing.JLabel LblJudul;
    private javax.swing.JLabel LblJudulBuku;
    private javax.swing.JLabel LblJumlahStok;
    private javax.swing.JLabel LblLogin;
    private javax.swing.JLabel LblPenerbit;
    private javax.swing.JLabel LblPenulis;
    private javax.swing.JPanel background;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnPinjam;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblBuku;
    private javax.swing.JTable tblPeminjaman;
    private javax.swing.JTextField tfIdBuku;
    private javax.swing.JTextField tfIdPengguna;
    private javax.swing.JTextField tfJudul;
    private javax.swing.JTextField tfJudulBukuCari;
    private javax.swing.JTextField tfJumlah;
    private javax.swing.JTextField tfPenerbit;
    private javax.swing.JTextField tfPenulis;
    private javax.swing.JTextField tfUsername;
    // End of variables declaration//GEN-END:variables
}

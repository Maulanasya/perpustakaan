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
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DashboardAdmin extends javax.swing.JFrame {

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

    private void clearFormBuku() {
        tfJudul.setText("");
        tfPenerbit.setText("");
        tfPenulis.setText("");
        tfJumlahStok.setText("");
    }

    private void tampilDataPengguna() {
        //inisialisasi model tabel
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id pengguna"); //menambahkan kolom id pengguna ke model
        model.addColumn("Nama lengkap"); //menambahkan kolom nama lengkap ke model
        model.addColumn("No telepon"); //menambahkan kolom no telepon ke model
        model.addColumn("Jenis kelamin"); //menambahkan kolom jenis kelamin ke model
        model.addColumn("Username"); //menambahkan kolom username ke model
        model.addColumn("Peran"); //menambahkan kolom peran ke model

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //mengambil data dari table buku, menggunakan * karena ingin mengambil semua kolom pada table buku
            String sql = "SELECT id_pengguna, nama_lengkap, telepon, jenis_kelamin, username, role FROM pengguna";
            Statement stmt = conn.createStatement(); //membuat objek statement untuk menjalankan query
            ResultSet rs = stmt.executeQuery(sql); //mengeksekusi query SELECT dan menyimpan hasilnya di ResultSet

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{ //menambahkan baris baru ke DefaultTableModel
                    rs.getInt("id_pengguna"), //mengambil nilai dari kolom id_pengguna sebagai Integer
                    rs.getString("nama_lengkap"), //mengambil nilai dari kolom nama lengkap, username, role, telepon, jenis_kelamin sebagai String
                    rs.getString("telepon"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("username"),
                    rs.getString("role")
                });
            }
            tblPengguna.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblBuku
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }

    private void clearFormPengguna() {
        tfNamaLengkap.setText("");
        tfNoTelepon.setText("");
        rbJenisKelamin.clearSelection();
        tfUsername.setText("");
        tfPassword.setText("");
        cbbPeran.setSelectedIndex(0);
    }

    private void tampilDataPeminjam() {
        //inisialisasi model tabel
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id peminjaman"); //menambahkan kolom id peminjam ke model
        model.addColumn("Nama lengkap"); //menambahkan kolom nama peminjam ke model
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
            String sql = "SELECT id_peminjaman, pg.nama_lengkap, b.judul, p.tanggal_pinjam, p.batas_kembali, p.tanggal_kembali, p.denda, p.status "
                    + "FROM peminjaman p "
                    + "JOIN buku b ON p.id_buku = b.id_buku "
                    + "JOIN pengguna pg ON p.id_pengguna = pg.id_pengguna";
            Statement stmt = conn.createStatement(); //membuat objek statement untuk menjalankan query
            ResultSet rs = stmt.executeQuery(sql); //mengeksekusi query SELECT dan menyimpan hasilnya di ResultSet

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{ //menambahkan baris baru ke DefaultTableModel
                    rs.getInt("id_peminjaman"), //mengambil nilai dari kolom id_peminjaman sebagai Integer
                    rs.getString("nama_lengkap"), //mengambil nilai dari kolom nama lengkap, judul, dan status sebagai String
                    rs.getString("judul"),
                    rs.getDate("tanggal_pinjam"), //mengambil nilai dari tanggal pinjam, batas kembali, tanggal kembali sebagai date
                    rs.getDate("batas_kembali"),
                    rs.getDate("tanggal_kembali"),
                    rs.getDouble("denda"), //mengambil nilai dari denda sebagai double
                    rs.getString("status")
                });
            }
            tblLaporan.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblBuku
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }

    /**
     * Creates new form DashboardAdmin
     */
    public DashboardAdmin() {
        initComponents();
        cbbPeran.setModel(new DefaultComboBoxModel<>(new String[]{
            "Pilih peran", "admin", "peminjam"
        }));
        tampilDataPengguna();
        tampilDataBuku();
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

        rbJenisKelamin = new javax.swing.ButtonGroup();
        background = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        daftarBuku = new javax.swing.JPanel();
        LblJudul = new javax.swing.JLabel();
        tfJudul = new javax.swing.JTextField();
        LblPenulis = new javax.swing.JLabel();
        tfPenulis = new javax.swing.JTextField();
        LblPenerbit = new javax.swing.JLabel();
        tfPenerbit = new javax.swing.JTextField();
        LblJumlahStok = new javax.swing.JLabel();
        btnKurang = new javax.swing.JButton();
        tfJumlahStok = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuku = new javax.swing.JTable();
        FormPeminjaman = new javax.swing.JPanel();
        tfNamaLengkap = new javax.swing.JTextField();
        LblNamaLengkap = new javax.swing.JLabel();
        LblNoTelp = new javax.swing.JLabel();
        tfNoTelepon = new javax.swing.JTextField();
        LblJenisKelamin = new javax.swing.JLabel();
        rbLakiLaki = new javax.swing.JRadioButton();
        rbPerempuan = new javax.swing.JRadioButton();
        tfUsername = new javax.swing.JTextField();
        LblUsername = new javax.swing.JLabel();
        LblPassword = new javax.swing.JLabel();
        tfPassword = new javax.swing.JPasswordField();
        LblPeran = new javax.swing.JLabel();
        cbbPeran = new javax.swing.JComboBox<>();
        btnHapusPg = new javax.swing.JButton();
        btnEditPg = new javax.swing.JButton();
        btnTambahPg = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPengguna = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        LblNama = new javax.swing.JLabel();
        tfLaporanNama = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblLaporan = new javax.swing.JTable();
        btnKeluar = new javax.swing.JButton();
        LblDashboardAdmin = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setBackground(new java.awt.Color(204, 204, 255));

        jTabbedPane1.setBackground(new java.awt.Color(204, 255, 255));
        jTabbedPane1.setForeground(new java.awt.Color(51, 51, 51));
        jTabbedPane1.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        daftarBuku.setBackground(new java.awt.Color(204, 255, 255));

        LblJudul.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJudul.setForeground(new java.awt.Color(51, 51, 51));
        LblJudul.setText("Judul:");

        LblPenulis.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenulis.setForeground(new java.awt.Color(51, 51, 51));
        LblPenulis.setText("Penulis:");

        LblPenerbit.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenerbit.setForeground(new java.awt.Color(51, 51, 51));
        LblPenerbit.setText("Penerbit:");

        LblJumlahStok.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJumlahStok.setForeground(new java.awt.Color(51, 51, 51));
        LblJumlahStok.setText("Jumlah stok:");

        btnKurang.setBackground(new java.awt.Color(255, 102, 102));
        btnKurang.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        btnKurang.setForeground(new java.awt.Color(51, 51, 51));
        btnKurang.setText("-");
        btnKurang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKurangActionPerformed(evt);
            }
        });

        btnTambah.setBackground(new java.awt.Color(153, 255, 153));
        btnTambah.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        btnTambah.setForeground(new java.awt.Color(51, 51, 51));
        btnTambah.setText("+");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(255, 102, 102));
        btnHapus.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(51, 51, 51));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnEdit.setBackground(new java.awt.Color(255, 255, 102));
        btnEdit.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnEdit.setForeground(new java.awt.Color(51, 51, 51));
        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnSimpan.setBackground(new java.awt.Color(153, 255, 153));
        btnSimpan.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(51, 51, 51));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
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

        javax.swing.GroupLayout daftarBukuLayout = new javax.swing.GroupLayout(daftarBuku);
        daftarBuku.setLayout(daftarBukuLayout);
        daftarBukuLayout.setHorizontalGroup(
            daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(daftarBukuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblJumlahStok)
                    .addComponent(LblPenerbit)
                    .addComponent(LblPenulis)
                    .addComponent(LblJudul))
                .addGap(18, 18, 18)
                .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(tfPenulis, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tfPenerbit, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tfJudul)
                    .addGroup(daftarBukuLayout.createSequentialGroup()
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSimpan))
                    .addGroup(daftarBukuLayout.createSequentialGroup()
                        .addComponent(btnKurang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfJumlahStok, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTambah)
                        .addGap(149, 149, 149)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 599, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        daftarBukuLayout.setVerticalGroup(
            daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(daftarBukuLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(daftarBukuLayout.createSequentialGroup()
                        .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJudul)
                            .addComponent(tfJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenulis)
                            .addComponent(tfPenulis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenerbit)
                            .addComponent(tfPenerbit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJumlahStok)
                            .addComponent(tfJumlahStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTambah)
                            .addComponent(btnKurang))
                        .addGap(55, 55, 55)
                        .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnEdit)
                            .addComponent(btnHapus)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Kelola buku", daftarBuku);

        FormPeminjaman.setBackground(new java.awt.Color(204, 255, 255));
        FormPeminjaman.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        LblNamaLengkap.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblNamaLengkap.setForeground(new java.awt.Color(51, 51, 51));
        LblNamaLengkap.setText("Nama Lengkap:");

        LblNoTelp.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblNoTelp.setForeground(new java.awt.Color(51, 51, 51));
        LblNoTelp.setText("No Telepon:");

        LblJenisKelamin.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJenisKelamin.setForeground(new java.awt.Color(51, 51, 51));
        LblJenisKelamin.setText("Jenis Kelamin:");

        rbJenisKelamin.add(rbLakiLaki);
        rbLakiLaki.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        rbLakiLaki.setForeground(new java.awt.Color(51, 51, 51));
        rbLakiLaki.setText("Laki-Laki");

        rbJenisKelamin.add(rbPerempuan);
        rbPerempuan.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        rbPerempuan.setForeground(new java.awt.Color(51, 51, 51));
        rbPerempuan.setText("Perempuan");

        LblUsername.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblUsername.setForeground(new java.awt.Color(51, 51, 51));
        LblUsername.setText("Username:");

        LblPassword.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPassword.setForeground(new java.awt.Color(51, 51, 51));
        LblPassword.setText("Password:");

        LblPeran.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPeran.setForeground(new java.awt.Color(51, 51, 51));
        LblPeran.setText("Peran:");

        cbbPeran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnHapusPg.setBackground(new java.awt.Color(255, 102, 102));
        btnHapusPg.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnHapusPg.setForeground(new java.awt.Color(51, 51, 51));
        btnHapusPg.setText("Hapus");
        btnHapusPg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusPgActionPerformed(evt);
            }
        });

        btnEditPg.setBackground(new java.awt.Color(255, 255, 102));
        btnEditPg.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnEditPg.setForeground(new java.awt.Color(51, 51, 51));
        btnEditPg.setText("Edit");
        btnEditPg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPgActionPerformed(evt);
            }
        });

        btnTambahPg.setBackground(new java.awt.Color(153, 255, 153));
        btnTambahPg.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnTambahPg.setForeground(new java.awt.Color(51, 51, 51));
        btnTambahPg.setText("Tambah");
        btnTambahPg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahPgActionPerformed(evt);
            }
        });

        tblPengguna.setBackground(new java.awt.Color(255, 204, 255));
        tblPengguna.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N
        tblPengguna.setForeground(new java.awt.Color(51, 51, 51));
        tblPengguna.setModel(new javax.swing.table.DefaultTableModel(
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
        tblPengguna.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPenggunaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblPengguna);

        javax.swing.GroupLayout FormPeminjamanLayout = new javax.swing.GroupLayout(FormPeminjaman);
        FormPeminjaman.setLayout(FormPeminjamanLayout);
        FormPeminjamanLayout.setHorizontalGroup(
            FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FormPeminjamanLayout.createSequentialGroup()
                        .addComponent(btnHapusPg, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditPg, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnTambahPg))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(FormPeminjamanLayout.createSequentialGroup()
                            .addComponent(LblPeran)
                            .addGap(73, 73, 73)
                            .addComponent(cbbPeran, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(tfPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, FormPeminjamanLayout.createSequentialGroup()
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LblNamaLengkap)
                                    .addComponent(LblNoTelp)
                                    .addComponent(LblJenisKelamin)
                                    .addComponent(LblUsername)
                                    .addComponent(LblPassword))
                                .addGap(18, 18, 18)
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tfNamaLengkap)
                                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                                        .addComponent(rbLakiLaki, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rbPerempuan, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(tfNoTelepon)
                                    .addComponent(tfUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 571, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        FormPeminjamanLayout.setVerticalGroup(
            FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNamaLengkap)
                            .addComponent(tfNamaLengkap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNoTelp)
                            .addComponent(tfNoTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJenisKelamin)
                            .addComponent(rbLakiLaki)
                            .addComponent(rbPerempuan))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblUsername)
                            .addComponent(tfUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblPassword))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbbPeran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblPeran))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTambahPg)
                            .addComponent(btnEditPg)
                            .addComponent(btnHapusPg)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Kelola pengguna", FormPeminjaman);

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));

        LblNama.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblNama.setForeground(new java.awt.Color(51, 51, 51));
        LblNama.setText("Nama:");

        btnCari.setBackground(new java.awt.Color(153, 255, 153));
        btnCari.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnCari.setForeground(new java.awt.Color(51, 51, 51));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tblLaporan.setBackground(new java.awt.Color(255, 204, 255));
        tblLaporan.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N
        tblLaporan.setForeground(new java.awt.Color(51, 51, 51));
        tblLaporan.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tblLaporan);

        btnKeluar.setBackground(new java.awt.Color(255, 102, 102));
        btnKeluar.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnKeluar.setForeground(new java.awt.Color(51, 51, 51));
        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 966, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(7, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(LblNama)
                                .addGap(18, 18, 18)
                                .addComponent(tfLaporanNama, javax.swing.GroupLayout.PREFERRED_SIZE, 909, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnKeluar, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblNama)
                    .addComponent(tfLaporanNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnCari)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnKeluar)
                .addGap(22, 22, 22))
        );

        jTabbedPane1.addTab("Laporan peminjaman", jPanel1);

        LblDashboardAdmin.setFont(new java.awt.Font("Mhiora", 1, 24)); // NOI18N
        LblDashboardAdmin.setForeground(new java.awt.Color(51, 51, 51));
        LblDashboardAdmin.setText("Dashboard admin");

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(387, 387, 387)
                .addComponent(LblDashboardAdmin)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(LblDashboardAdmin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void btnKurangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKurangActionPerformed
        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //mengambil teks dari textfield
            String currentStokText = tfJumlahStok.getText();
            int currentStok; //variable untuk menyimpan nilai stok dalam bentuk angka

            if (currentStokText.isEmpty()) {
                currentStok = 0; //jika tfJumlah kosong, variabel currentStok akan diatur ke 0
            } else {
                //mengkonversi teks dari JTextField ke angka (integer)
                currentStok = Integer.parseInt(currentStokText);
            }

            //mengurangi nilai stok
            currentStok--; //nilai currentStok akan dikurangi sebesar 1

            //logika untuk memastikan stok tidak kurang dari 0
            if (currentStok < 0) {
                currentStok = 0;
            }
            //menampilkan kembali nilai yang sudah ditambahkan ke JTextField
            tfJumlahStok.setText(String.valueOf(currentStok));

        } catch (NumberFormatException ex) {
            //tangani jika input di tfStok bukan angka
            JOptionPane.showMessageDialog(null, "Jumlah stok harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
            tfJumlahStok.setText("0"); //set kembali ke 0 jika error input
        }
    }//GEN-LAST:event_btnKurangActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //mengambil teks dari textfield
            String currentStokText = tfJumlahStok.getText();
            int currentStok; //variable untuk menyimpan nilai stok dalam bentuk angka

            if (currentStokText.isEmpty()) {
                currentStok = 0; //jika tfJumlah kosong, variabel currentStok akan diatur ke 0
            } else {
                //mengkonversi teks dari JTextField ke angka (integer)
                currentStok = Integer.parseInt(currentStokText);
            }

            //menambahkan nilai stok
            currentStok++; //nilai currentStok akan ditambahkan sebesar 1
            //menampilkan kembali nilai yang sudah ditambahkan ke JTextField
            tfJumlahStok.setText(String.valueOf(currentStok));

        } catch (NumberFormatException ex) {
            //tangani jika input di tfStok bukan angka
            JOptionPane.showMessageDialog(null, "Jumlah stok harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
            tfJumlahStok.setText("0"); //set kembali ke 0 jika error input
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        //memeriksa apakah ada baris yang dipilih di tabel
        int barisUntukDihapus = tblBuku.getSelectedRow();
        if (barisUntukDihapus == -1) { //jika nilai yang diambil adalah -1, berarti tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih baris buku yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }

        // konfirmasi pengguna
        int confirm = JOptionPane.showConfirmDialog(null, "Apakah anda yakin ingin menghapus buku ini?", "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {

            //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
            try {
                //koneksi ke database
                Connection conn = KoneksiDB.getConnection();
                //menghapus data dari table buku dengan placeholder (?)
                String sql = "DELETE FROM buku WHERE judul=?";
                PreparedStatement pst = conn.prepareStatement(sql);  //membuat PreparedStatement dari query
                //mengatur parameter query
                pst.setString(1, tfJudul.getText()); //mengisi placeholder dengan judul buku dari tfJudul
                //mengeksekusi query
                pst.executeUpdate();
                tampilDataBuku(); //refresh tblBuku
                clearFormBuku(); //hapus text field melalui private void dengan class clearFormBuku
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal menghapus buku: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        //memeriksa apakah ada baris yang dipilih di tabel
        int barisUntukDiedit = tblBuku.getSelectedRow();
        if (barisUntukDiedit == -1) { //jika nilai yang diambil adalah -1, berarti tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih baris buku yang akan diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //memperbarui data dari table buku dengan placeholder (?)
            String sql = "UPDATE buku SET judul=?, penulis=?, penerbit=?, jumlah=? WHERE id_buku=?";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query
            pst.setString(1, tfJudul.getText()); //mengisi placeholder dengan judul buku dari tfJudul, judul yang setelah di edit
            pst.setString(2, tfPenulis.getText());
            pst.setString(3, tfPenerbit.getText());
            pst.setString(4, tfJumlahStok.getText());

            //mendapatkan ID buku yang akan diupdate dari tabel
            int selectedRow = tblBuku.getSelectedRow();
            String idBukuUpdate = tblBuku.getValueAt(selectedRow, 0).toString();
            pst.setInt(5, Integer.parseInt(idBukuUpdate));
            //mengeksekusi query
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Buku berhasil di edit");
            clearFormBuku(); //hapus text field melalui private void dengan class clearFormBuku
            tampilDataBuku(); //refresh tblBuku

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal memperbarui buku: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        //validasi textfield harus diisi
        if (tfJudul.getText().isEmpty()
                || tfPenulis.getText().isEmpty() // || Operator OR/Atau
                || tfPenerbit.getText().isEmpty()
                || tfJumlahStok.getText().isEmpty()) {
            // kode yang dieksekusi jika kondisi di atas bernilai true
            JOptionPane.showMessageDialog(this, "Semua field harus diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //menambahkan data baru ke table buku
            String sql = "INSERT INTO buku (judul, penulis, penerbit, jumlah) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query
            pst.setString(1, tfJudul.getText()); //parameter index dimulai dari 1, mengisi placeholder dengan judul buku dari tfJudul
            pst.setString(2, tfPenulis.getText());
            pst.setString(3, tfPenerbit.getText());
            pst.setInt(4, Integer.parseInt(tfJumlahStok.getText()));
            //mengeksekusi query
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Buku berhasil disimpan");
            clearFormBuku(); //hapus text field melalui private void dengan class clearFormBuku
            tampilDataBuku(); //refresh tblBuku

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan buku: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBukuMouseClicked
        //mendapatkan index baris yang dipilih
        int row = tblBuku.getSelectedRow();
        //mulai dari kolom 1 karena kolom 0 itu id_buku kita tidak memasukkan id buku pada text field
        tfJudul.setText(tblBuku.getValueAt(row, 1).toString()); //mengisi tfJudul dari kolom 1
        tfPenulis.setText(tblBuku.getValueAt(row, 2).toString()); //mengisi tfPenulis dari kolom 2
        tfPenerbit.setText(tblBuku.getValueAt(row, 3).toString()); //mengisi tfPenerbit dari kolom 3
        tfJumlahStok.setText(tblBuku.getValueAt(row, 4).toString()); //mengisi tfJumlah dari kolom 4
    }//GEN-LAST:event_tblBukuMouseClicked

    private void btnHapusPgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusPgActionPerformed
        //memeriksa apakah ada baris yang dipilih di tabel
        int barisUntukDihapus = tblPengguna.getSelectedRow(); //Mendapatkan indeks baris yang sedang dipilih di tblPeminjaman.
        if (barisUntukDihapus == -1) { //jika nilai yang diambil adalah -1, berarti tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih baris pengguna yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }

        // konfirmasi pengguna
        int confirm = JOptionPane.showConfirmDialog(null, "Apakah anda yakin ingin menghapus akun ini?", "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {

            //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
            try {
                //koneksi ke database
                Connection conn = KoneksiDB.getConnection();
                //menghapus data dari table pengguna dengan placeholder (?)
                String sql = "DELETE FROM pengguna WHERE username=?";
                PreparedStatement pst = conn.prepareStatement(sql);  //membuat PreparedStatement dari query
                //mengatur parameter query
                pst.setString(1, tfUsername.getText()); //mengisi placeholder dengan username dari tfUsername
                //mengeksekusi query
                pst.executeUpdate();
                tampilDataPengguna(); //refresh tblpengguna
                clearFormPengguna(); //hapus text field melalui private void dengan class clearFormPengguna
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal menghapus pengguna: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusPgActionPerformed

    private void btnEditPgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditPgActionPerformed
        //memeriksa apakah ada baris yang dipilih di tabel
        int barisUntukDihapus = tblPengguna.getSelectedRow(); //Mendapatkan indeks baris yang sedang dipilih di tblPeminjaman.
        if (barisUntukDihapus == -1) { //jika nilai yang diambil adalah -1, berarti tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih baris pengguna yang akan diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi jika ada baris yang dipilih
        }

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //memperbarui data dari table pengguna dengan placeholder (?)
            String sql = "UPDATE pengguna SET nama_lengkap=?, telepon=?, jenis_kelamin=?, username=?, role=? WHERE id_pengguna=?";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query sql
            pst.setString(1, tfNamaLengkap.getText()); //mengisi placeholder dengan nama lengkap dari tfNamaLengkap, nama lengkap yang setelah di edit
            pst.setString(2, tfNoTelepon.getText());

            String jenisKelamin = "";
            if (rbLakiLaki.isSelected()) {
                jenisKelamin = "Laki-Laki";
            } else if (rbPerempuan.isSelected()) {
                jenisKelamin = "Perempuan";
            }
            pst.setString(3, jenisKelamin);

            pst.setString(4, tfUsername.getText());
            pst.setString(5, cbbPeran.getSelectedItem().toString());

            //mendapatkan ID pengguna yang akan diupdate dari tabel
            int selectedRow = tblPengguna.getSelectedRow();
            String idPenggunaUpdate = tblPengguna.getValueAt(selectedRow, 0).toString();
            pst.setInt(6, Integer.parseInt(idPenggunaUpdate));
            //mengeksekusi query
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Pengguna berhasil di edit");
            clearFormPengguna(); //hapus text field melalui private void dengan class clearFormBuku
            tampilDataPengguna(); //refresh tblpengguna

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal memperbarui pengguna: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditPgActionPerformed

    private void btnTambahPgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahPgActionPerformed
        //mengambil input dari textfield dan radio button
        String nama_lengkap = tfNamaLengkap.getText();
        String telepon = tfNoTelepon.getText();
        String username = tfUsername.getText();
        String password = String.valueOf(tfPassword.getPassword());
        String role = cbbPeran.getSelectedItem().toString();
        String jenis_kelamin = "";
        if (rbLakiLaki.isSelected()) {
            jenis_kelamin = "Laki-Laki";
        } else if (rbPerempuan.isSelected()) {
            jenis_kelamin = "Perempuan";
        }

        //validasi input
        if (nama_lengkap.isEmpty() || telepon.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }
        if (!telepon.matches("\\d{12}")) {
            JOptionPane.showMessageDialog(this, "No telepon harus berisi 12 digit angka.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }
        if (role.equals("Pilh role")) {
            JOptionPane.showMessageDialog(this, "Silahkan pilih role.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return; //menghentikan eksekusi
        }

        //try-catch jika try ada kesalahan/error maka eksekusi akan langsung loncat ke catch
        try {
            //koneksi ke database
            Connection conn = KoneksiDB.getConnection();
            //menambahkan data baru ke table pengguna
            String sql = "INSERT INTO pengguna (username, nama_lengkap, password, role, telepon, jenis_kelamin) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query sql
            pst.setString(1, username); //parameter index dimulai dari 1, mengisi placeholder dengan username dari tfusername
            pst.setString(2, nama_lengkap);
            pst.setString(3, password);
            String pilihRole = cbbPeran.getSelectedItem().toString();
            pst.setString(4, pilihRole);
            pst.setString(5, telepon);
            pst.setString(6, jenis_kelamin);
            //mengeksekusi query
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan");
            clearFormPengguna(); //hapus text field, radio button, dan combo box melalui private void dengan class clearForm
            tampilDataPengguna(); //refresh tblPengguna

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal daftar: " + e.getMessage());
        }
    }//GEN-LAST:event_btnTambahPgActionPerformed

    private void tblPenggunaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPenggunaMouseClicked
        //mendapatkan index baris yang dipilih
        int row = tblPengguna.getSelectedRow();
        //mulai dari kolom 1 karena kolom 0 itu id_buku kita tidak memasukkan id buku pada text field
        tfNamaLengkap.setText(tblPengguna.getValueAt(row, 1).toString()); //mengisi tfNamaLengkap dari kolom 1
        tfNoTelepon.setText(tblPengguna.getValueAt(row, 2).toString()); //mengisi tfNoTelepon dari kolom 2

        String jenisKelamin = tblPengguna.getValueAt(row, 3).toString();
        if ("Laki-Laki".equalsIgnoreCase(jenisKelamin)) {
            rbLakiLaki.setSelected(true);
            rbPerempuan.setSelected(false);
        } else if ("Perempuan".equalsIgnoreCase(jenisKelamin)) {
            rbLakiLaki.setSelected(false);
            rbPerempuan.setSelected(true);
        } else {
            rbLakiLaki.setSelected(false);
            rbPerempuan.setSelected(false);
        }

        tfUsername.setText(tblPengguna.getValueAt(row, 4).toString()); //mengisi tfUsername dari kolom 4
        tfPassword.setText(""); //kosongkan password
        cbbPeran.setSelectedItem(tblPengguna.getValueAt(row, 5).toString());
    }//GEN-LAST:event_tblPenggunaMouseClicked

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        //mengambil kata kunci pencarian dari tfNamaLengkap
        String kataKunci = tfLaporanNama.getText();
        //menginisialisasi model tabel untuk hasil pencarian
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Id peminjaman"); //menambahkan kolom id peminjam ke model
        model.addColumn("Nama lengkap"); //menambahkan kolom nama peminjam ke model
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
            //mengambil data dari table peminjaman(p), buku(b), pengguna(pg)
            String sql = "SELECT p.id_peminjaman, pg.nama_lengkap, b.judul, p.tanggal_pinjam, p.batas_kembali, p.tanggal_kembali, p.denda, p.status "
                    + "FROM peminjaman p "
                    + "JOIN buku b ON p.id_buku = b.id_buku "
                    + "JOIN pengguna pg ON p.id_pengguna = pg.id_pengguna WHERE pg.nama_lengkap LIKE?";
            PreparedStatement pst = conn.prepareStatement(sql); //membuat PreparedStatement dari query sql
            //(%) adalah wildcard dalam SQL LIKE yang berarti pencocokan pola string
            pst.setString(1, "%" + kataKunci + "%"); //mencari judul yang mengandung kataKunci
            //mengeksekusi query
            ResultSet rs = pst.executeQuery();

            //mengisi Data ke model tabel dari ResultSet
            while (rs.next()) {
                model.addRow(new Object[]{ //menambahkan baris baru ke DefaultTableModel
                    rs.getInt("id_peminjaman"), //mengambil nilai dari kolom id_peminjaman sebagai Integer
                    rs.getString("nama_lengkap"), //mengambil nilai dari kolom nama lengkap, judul, dan status sebagai String
                    rs.getString("judul"),
                    rs.getDate("tanggal_pinjam"), //mengambil nilai dari tanggal pinjam, batas kembali, tanggal kembali sebagai date
                    rs.getDate("batas_kembali"),
                    rs.getDate("tanggal_kembali"),
                    rs.getDouble("denda"), //mengambil nilai dari denda sebagai double
                    rs.getString("status")
                });
            }
            tblLaporan.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblDaftarBuku
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnKeluarActionPerformed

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
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashboardAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel FormPeminjaman;
    private javax.swing.JLabel LblDashboardAdmin;
    private javax.swing.JLabel LblJenisKelamin;
    private javax.swing.JLabel LblJudul;
    private javax.swing.JLabel LblJumlahStok;
    private javax.swing.JLabel LblNama;
    private javax.swing.JLabel LblNamaLengkap;
    private javax.swing.JLabel LblNoTelp;
    private javax.swing.JLabel LblPassword;
    private javax.swing.JLabel LblPenerbit;
    private javax.swing.JLabel LblPenulis;
    private javax.swing.JLabel LblPeran;
    private javax.swing.JLabel LblUsername;
    private javax.swing.JPanel background;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnEditPg;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnHapusPg;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKurang;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnTambahPg;
    private javax.swing.JComboBox<String> cbbPeran;
    private javax.swing.JPanel daftarBuku;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.ButtonGroup rbJenisKelamin;
    private javax.swing.JRadioButton rbLakiLaki;
    private javax.swing.JRadioButton rbPerempuan;
    private javax.swing.JTable tblBuku;
    private javax.swing.JTable tblLaporan;
    private javax.swing.JTable tblPengguna;
    private javax.swing.JTextField tfJudul;
    private javax.swing.JTextField tfJumlahStok;
    private javax.swing.JTextField tfLaporanNama;
    private javax.swing.JTextField tfNamaLengkap;
    private javax.swing.JTextField tfNoTelepon;
    private javax.swing.JPasswordField tfPassword;
    private javax.swing.JTextField tfPenerbit;
    private javax.swing.JTextField tfPenulis;
    private javax.swing.JTextField tfUsername;
    // End of variables declaration//GEN-END:variables
}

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

public class DashboardPeminjam extends javax.swing.JFrame {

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
            
            //string SQL query untuk mengambil data peminjaman
            String sql = "SELECT p.id_peminjaman, b.judul, p.tanggal_pinjam, p.batas_kembali, p.tanggal_kembali, p.denda, p.status "
                    + "FROM peminjaman p " //mengambil data dari tabel 'peminjaman' dengan alias 'p'.
                    + "JOIN buku b ON p.id_buku = b.id_buku "; //menggabungkan dengan tabel 'buku' (alias 'b')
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

    private String panggilUsername;
    private String panggilId;
    /**
     * Creates new form DashboardPeminjam
     */
    public DashboardPeminjam(String username, String idPeminjaman) {
        initComponents();
        this.panggilUsername = username;
        this.panggilId = idPeminjaman;
        tampilDataPeminjam();
        tfIdPengguna.setText(username);
        tfUsername.setText(idPeminjaman);
                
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
        LblDashboardPeminjam = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        daftarBuku = new javax.swing.JPanel();
        LblCariBuku = new javax.swing.JLabel();
        LblUsername = new javax.swing.JLabel();
        tfJudulBuku = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDaftarBuku = new javax.swing.JTable();
        FormPeminjaman = new javax.swing.JPanel();
        LblAndaLoginSbg = new javax.swing.JLabel();
        tfUsername = new javax.swing.JTextField();
        LblIdPengguna = new javax.swing.JLabel();
        tfIdPengguna = new javax.swing.JTextField();
        LblJudulBuku = new javax.swing.JLabel();
        tfJudulBukuCari = new javax.swing.JTextField();
        btnCari1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBuku = new javax.swing.JTable();
        LblIdBuku = new javax.swing.JLabel();
        tfIdBuku = new javax.swing.JTextField();
        LblJudul = new javax.swing.JLabel();
        tfJudul = new javax.swing.JTextField();
        LblPenulis = new javax.swing.JLabel();
        tfPenulis = new javax.swing.JTextField();
        LblPenerbit = new javax.swing.JLabel();
        tfPenerbit = new javax.swing.JTextField();
        LblJumlahStok = new javax.swing.JLabel();
        tfJumlah = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPeminjaman = new javax.swing.JTable();
        btnKembali = new javax.swing.JButton();
        btnPinjam = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setBackground(new java.awt.Color(204, 204, 255));

        LblDashboardPeminjam.setFont(new java.awt.Font("Mhiora", 1, 24)); // NOI18N
        LblDashboardPeminjam.setForeground(new java.awt.Color(51, 51, 51));
        LblDashboardPeminjam.setText("Dashboard peminjam");

        jTabbedPane1.setBackground(new java.awt.Color(204, 255, 255));
        jTabbedPane1.setForeground(new java.awt.Color(51, 51, 51));
        jTabbedPane1.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        daftarBuku.setBackground(new java.awt.Color(204, 255, 255));

        LblCariBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblCariBuku.setForeground(new java.awt.Color(51, 51, 51));
        LblCariBuku.setText("Cari buku yang Anda inginkan");

        LblUsername.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblUsername.setForeground(new java.awt.Color(51, 51, 51));
        LblUsername.setText("Judul buku:");

        btnCari.setBackground(new java.awt.Color(153, 255, 153));
        btnCari.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnCari.setForeground(new java.awt.Color(51, 51, 51));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        tblDaftarBuku.setBackground(new java.awt.Color(255, 204, 255));
        tblDaftarBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N
        tblDaftarBuku.setForeground(new java.awt.Color(51, 51, 51));
        tblDaftarBuku.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblDaftarBuku);

        javax.swing.GroupLayout daftarBukuLayout = new javax.swing.GroupLayout(daftarBuku);
        daftarBuku.setLayout(daftarBukuLayout);
        daftarBukuLayout.setHorizontalGroup(
            daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(daftarBukuLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 960, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari)
                    .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblCariBuku)
                        .addGroup(daftarBukuLayout.createSequentialGroup()
                            .addComponent(LblUsername)
                            .addGap(18, 18, 18)
                            .addComponent(tfJudulBuku, javax.swing.GroupLayout.PREFERRED_SIZE, 866, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        daftarBukuLayout.setVerticalGroup(
            daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, daftarBukuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(LblCariBuku)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(daftarBukuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblUsername)
                    .addComponent(tfJudulBuku, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCari)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Daftar buku", daftarBuku);

        FormPeminjaman.setBackground(new java.awt.Color(204, 255, 255));
        FormPeminjaman.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        LblAndaLoginSbg.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblAndaLoginSbg.setForeground(new java.awt.Color(51, 51, 51));
        LblAndaLoginSbg.setText("Anda login sebagai:");

        tfUsername.setEnabled(false);

        LblIdPengguna.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblIdPengguna.setForeground(new java.awt.Color(51, 51, 51));
        LblIdPengguna.setText("Id pengguna:");

        tfIdPengguna.setEnabled(false);

        LblJudulBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJudulBuku.setForeground(new java.awt.Color(51, 51, 51));
        LblJudulBuku.setText("Judul buku:");

        btnCari1.setBackground(new java.awt.Color(153, 255, 153));
        btnCari1.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnCari1.setForeground(new java.awt.Color(51, 51, 51));
        btnCari1.setText("Cari");
        btnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCari1ActionPerformed(evt);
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
        jScrollPane2.setViewportView(tblBuku);

        LblIdBuku.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblIdBuku.setForeground(new java.awt.Color(51, 51, 51));
        LblIdBuku.setText("Id buku:");

        tfIdBuku.setEnabled(false);

        LblJudul.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJudul.setForeground(new java.awt.Color(51, 51, 51));
        LblJudul.setText("Judul buku:");

        tfJudul.setBackground(new java.awt.Color(242, 242, 242));
        tfJudul.setEnabled(false);

        LblPenulis.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenulis.setForeground(new java.awt.Color(51, 51, 51));
        LblPenulis.setText("Penulis:");

        tfPenulis.setEnabled(false);

        LblPenerbit.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblPenerbit.setForeground(new java.awt.Color(51, 51, 51));
        LblPenerbit.setText("Penerbit:");

        tfPenerbit.setEnabled(false);

        LblJumlahStok.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        LblJumlahStok.setForeground(new java.awt.Color(51, 51, 51));
        LblJumlahStok.setText("Jumlah stok:");

        tfJumlah.setEnabled(false);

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
        jScrollPane3.setViewportView(tblPeminjaman);

        btnKembali.setBackground(new java.awt.Color(255, 102, 102));
        btnKembali.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnKembali.setForeground(new java.awt.Color(51, 51, 51));
        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        btnPinjam.setBackground(new java.awt.Color(153, 255, 153));
        btnPinjam.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnPinjam.setForeground(new java.awt.Color(51, 51, 51));
        btnPinjam.setText("Pinjam");
        btnPinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPinjamActionPerformed(evt);
            }
        });

        btnKeluar.setBackground(new java.awt.Color(255, 102, 102));
        btnKeluar.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnKeluar.setForeground(new java.awt.Color(51, 51, 51));
        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        btnRefresh.setBackground(new java.awt.Color(255, 255, 102));
        btnRefresh.setFont(new java.awt.Font("Trebuchet MS", 1, 12)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(51, 51, 51));
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout FormPeminjamanLayout = new javax.swing.GroupLayout(FormPeminjaman);
        FormPeminjaman.setLayout(FormPeminjamanLayout);
        FormPeminjamanLayout.setHorizontalGroup(
            FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnCari1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LblAndaLoginSbg)
                                    .addComponent(LblIdPengguna)
                                    .addComponent(LblJudulBuku))
                                .addGap(18, 18, 18)
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tfJudulBukuCari)
                                    .addComponent(tfIdPengguna)
                                    .addComponent(tfUsername))))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 508, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FormPeminjamanLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnRefresh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKembali)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPinjam))
                            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LblJudul)
                                    .addComponent(LblPenulis)
                                    .addComponent(LblPenerbit)
                                    .addComponent(LblJumlahStok)
                                    .addComponent(LblIdBuku))
                                .addGap(18, 18, 18)
                                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tfJudul)
                                    .addComponent(tfPenulis)
                                    .addComponent(tfPenerbit)
                                    .addComponent(tfJumlah)
                                    .addComponent(tfIdBuku)))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FormPeminjamanLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnKeluar)))
                .addContainerGap())
        );
        FormPeminjamanLayout.setVerticalGroup(
            FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FormPeminjamanLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblIdBuku)
                            .addComponent(tfIdBuku, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJudul)
                            .addComponent(tfJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenulis)
                            .addComponent(tfPenulis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblPenerbit)
                            .addComponent(tfPenerbit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblAndaLoginSbg)
                            .addComponent(tfUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfIdPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblIdPengguna))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJudulBuku)
                            .addComponent(tfJudulBukuCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnCari1)))
                .addGap(12, 12, 12)
                .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FormPeminjamanLayout.createSequentialGroup()
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJumlahStok)
                            .addComponent(tfJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(FormPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnPinjam)
                            .addComponent(btnKembali)
                            .addComponent(btnRefresh))
                        .addGap(21, 21, 21)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnKeluar)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Form peminjaman", FormPeminjaman);

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblDashboardPeminjam)
                .addGap(367, 367, 367))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(LblDashboardPeminjam)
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

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        //mengambil kata kunci pencarian dari tfJudulBuku
        String kataKunci = tfJudulBuku.getText();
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
            tblDaftarBuku.setModel(model); //menetapkan DefaultTableModel yang sudah terisi data ke tblDaftarBuku
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan daftar buku: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCari1ActionPerformed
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
    }//GEN-LAST:event_btnCari1ActionPerformed

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBukuMouseClicked
        //mendapatkan index baris yang dipilih
        int row = tblBuku.getSelectedRow();
        tfIdBuku.setText(tblBuku.getValueAt(row, 0).toString()); //mengisi tfIdBuku dari kolom 0
        tfJudul.setText(tblBuku.getValueAt(row, 1).toString()); //mengisi tfJudul dari kolom 1
        tfPenulis.setText(tblBuku.getValueAt(row, 2).toString()); //mengisi tfPenulis dari kolom 2
        tfPenerbit.setText(tblBuku.getValueAt(row, 3).toString()); //mengisi tfPenerbit dari kolom 3
        tfJumlah.setText(tblBuku.getValueAt(row, 4).toString()); //mengisi tfJumlah dari kolom 4
    }//GEN-LAST:event_tblBukuMouseClicked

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

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        tampilDataPeminjam();
    }//GEN-LAST:event_btnRefreshActionPerformed

    /**
     * @param args the command line arguments
     */
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel FormPeminjaman;
    private javax.swing.JLabel LblAndaLoginSbg;
    private javax.swing.JLabel LblCariBuku;
    private javax.swing.JLabel LblDashboardPeminjam;
    private javax.swing.JLabel LblIdBuku;
    private javax.swing.JLabel LblIdPengguna;
    private javax.swing.JLabel LblJudul;
    private javax.swing.JLabel LblJudulBuku;
    private javax.swing.JLabel LblJumlahStok;
    private javax.swing.JLabel LblPenerbit;
    private javax.swing.JLabel LblPenulis;
    private javax.swing.JLabel LblUsername;
    private javax.swing.JPanel background;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCari1;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnPinjam;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JPanel daftarBuku;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblBuku;
    private javax.swing.JTable tblDaftarBuku;
    private javax.swing.JTable tblPeminjaman;
    private javax.swing.JTextField tfIdBuku;
    private javax.swing.JTextField tfIdPengguna;
    private javax.swing.JTextField tfJudul;
    private javax.swing.JTextField tfJudulBuku;
    private javax.swing.JTextField tfJudulBukuCari;
    private javax.swing.JTextField tfJumlah;
    private javax.swing.JTextField tfPenerbit;
    private javax.swing.JTextField tfPenulis;
    private javax.swing.JTextField tfUsername;
    // End of variables declaration//GEN-END:variables
}

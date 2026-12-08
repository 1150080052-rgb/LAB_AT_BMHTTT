package week_05;

/** Cửa sổ chính LAB 5 - mở các form bài 5.1 - 5.5, kết nối SQL Server và xem lịch sử. */
public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_md5 = new javax.swing.JButton();
        btn_sha = new javax.swing.JButton();
        btn_file = new javax.swing.JButton();
        btn_ssl = new javax.swing.JButton();
        btn_bcrypt = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 5 - Hàm băm");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        jLabel1.setText("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        add(jLabel1, 20, 15, 640, 38);

        jLabel2.setText("Chọn bài để mở form tương ứng:");
        add(jLabel2, 20, 58, 640, 22);

        btn_md5.setText("5.1 MD5");
        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        add(btn_md5, 20, 90, 200, 30);

        btn_sha.setText("5.2 SHA");
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        add(btn_sha, 230, 90, 200, 30);

        btn_file.setText("5.3 File Hash");
        btn_file.addActionListener(this::btn_fileActionPerformed);
        add(btn_file, 440, 90, 200, 30);

        btn_ssl.setText("5.4 Chứng chỉ X.509");
        btn_ssl.addActionListener(this::btn_sslActionPerformed);
        add(btn_ssl, 20, 130, 200, 30);

        btn_bcrypt.setText("5.5 BCrypt");
        btn_bcrypt.addActionListener(this::btn_bcryptActionPerformed);
        add(btn_bcrypt, 230, 130, 200, 30);

        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        add(btn_sql, 20, 180, 200, 30);

        btn_history.setText("Xem lịch sử băm");
        btn_history.addActionListener(this::btn_historyActionPerformed);
        add(btn_history, 230, 180, 200, 30);

        jLabel3.setText("SV: Trần Trung Hiếu - MSSV: 1150080052");
        jLabel3.setForeground(new java.awt.Color(90, 90, 90));
        add(jLabel3, 20, 222, 640, 22);

        getContentPane().setPreferredSize(new java.awt.Dimension(665, 255));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    /** Giao diện Nimbus giống mặc định của NetBeans GUI Builder. */
    static void setNimbusLookAndFeel() {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(frm_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    public static void main(String args[]) {
        setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    private javax.swing.JButton btn_bcrypt;
    private javax.swing.JButton btn_file;
    private javax.swing.JButton btn_history;
    private javax.swing.JButton btn_md5;
    private javax.swing.JButton btn_sha;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_ssl;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
}

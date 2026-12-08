package week_05;

import javax.swing.JOptionPane;

/** Bài 5.2 - Form băm SHA-1 / SHA-256 / SHA-512. */
public class frm_SHA extends javax.swing.JFrame {

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        btn_sha = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_sha1 = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txt_sha256 = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txt_sha512 = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SHA Hash");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        add(jLabel1, 20, 15, 620, 34);

        jLabel2.setText("Plaintext:");
        add(jLabel2, 20, 60, 100, 22);
        txt_plaintext.setLineWrap(true);
        jScrollPane1.setViewportView(txt_plaintext);
        add(jScrollPane1, 125, 60, 520, 60);

        btn_sha.setText("SHA Hash");
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        add(btn_sha, 125, 130, 130, 30);

        jLabel3.setText("SHA-1:");
        add(jLabel3, 20, 175, 100, 22);
        setupResult(txt_sha1);
        jScrollPane2.setViewportView(txt_sha1);
        add(jScrollPane2, 125, 175, 520, 40);

        jLabel4.setText("SHA-256:");
        add(jLabel4, 20, 225, 100, 22);
        setupResult(txt_sha256);
        jScrollPane3.setViewportView(txt_sha256);
        add(jScrollPane3, 125, 225, 520, 40);

        jLabel5.setText("SHA-512:");
        add(jLabel5, 20, 275, 100, 22);
        setupResult(txt_sha512);
        jScrollPane4.setViewportView(txt_sha512);
        add(jScrollPane4, 125, 275, 520, 60);

        lbl_status.setText("Nhập văn bản rồi bấm SHA Hash.");
        add(lbl_status, 125, 342, 520, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(670, 395));
        pack();
    }

    private void setupResult(javax.swing.JTextArea area) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }

    private javax.swing.JButton btn_sha;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JTextArea txt_sha1;
    private javax.swing.JTextArea txt_sha256;
    private javax.swing.JTextArea txt_sha512;
}

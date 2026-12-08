package week_05;

import javax.swing.JOptionPane;

/** Bài 5.1 - Form băm MD5. */
public class frm_MD5 extends javax.swing.JFrame {

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        btn_md5 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("MD5 Hash");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("HÀM BĂM MD5");
        add(jLabel1, 20, 15, 620, 34);

        jLabel2.setText("Plaintext:");
        add(jLabel2, 20, 60, 100, 22);

        txt_plaintext.setLineWrap(true);
        jScrollPane1.setViewportView(txt_plaintext);
        add(jScrollPane1, 125, 60, 520, 70);

        btn_md5.setText("MD5 Hash");
        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        add(btn_md5, 125, 140, 130, 30);

        jLabel3.setText("(kết quả: 128 bit = 32 ký tự HEX)");
        add(jLabel3, 265, 144, 380, 22);

        jLabel4.setText("MD5:");
        add(jLabel4, 20, 185, 100, 22);

        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        add(txt_hash, 125, 182, 520, 28);

        lbl_status.setText("Nhập văn bản rồi bấm MD5 Hash.");
        add(lbl_status, 125, 218, 520, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(670, 270));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }

    private javax.swing.JButton btn_md5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JTextArea txt_plaintext;
}

package week_05;

import java.security.cert.X509Certificate;
import javax.swing.JOptionPane;

/** Bài 5.4 - Tạo chứng chỉ X.509 tự ký (RSA 2048 + SHA256withRSA). */
public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate;   // chứng chỉ vừa tạo

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_cn = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_o = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_ou = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_l = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_st = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txt_c = new javax.swing.JTextField();
        btn_generate = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_info = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_certificate = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("X.509 Certificate");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        add(jLabel1, 20, 15, 640, 34);

        jLabel2.setText("CN (tên miền):");
        add(jLabel2, 20, 60, 100, 22);
        txt_cn.setText("lab5.local");
        add(txt_cn, 125, 57, 200, 28);

        jLabel3.setText("O (tổ chức):");
        add(jLabel3, 345, 60, 90, 22);
        txt_o.setText("Truong Dai hoc");
        add(txt_o, 440, 57, 230, 28);

        jLabel4.setText("OU (đơn vị):");
        add(jLabel4, 20, 95, 100, 22);
        txt_ou.setText("Khoa CNTT");
        add(txt_ou, 125, 92, 200, 28);

        jLabel5.setText("L (thành phố):");
        add(jLabel5, 345, 95, 90, 22);
        txt_l.setText("Ho Chi Minh");
        add(txt_l, 440, 92, 230, 28);

        jLabel6.setText("ST (tỉnh):");
        add(jLabel6, 20, 130, 100, 22);
        txt_st.setText("Ho Chi Minh");
        add(txt_st, 125, 127, 200, 28);

        jLabel7.setText("C (quốc gia):");
        add(jLabel7, 345, 130, 90, 22);
        txt_c.setText("VN");
        add(txt_c, 440, 127, 60, 28);

        btn_generate.setText("Generate Certificate");
        btn_generate.addActionListener(this::btn_generateActionPerformed);
        add(btn_generate, 125, 168, 180, 30);

        btn_save.setText("Save Certificate");
        btn_save.addActionListener(this::btn_saveActionPerformed);
        add(btn_save, 315, 168, 160, 30);

        jLabel8.setText("Thông tin:");
        add(jLabel8, 20, 210, 100, 22);
        txt_info.setEditable(false);
        txt_info.setLineWrap(true);
        txt_info.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane1.setViewportView(txt_info);
        add(jScrollPane1, 125, 210, 545, 110);

        jLabel9.setText("PEM:");
        add(jLabel9, 20, 330, 100, 22);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane2.setViewportView(txt_certificate);
        add(jScrollPane2, 125, 330, 545, 150);

        lbl_status.setText("Nhập thông tin rồi bấm Generate Certificate.");
        add(lbl_status, 125, 487, 545, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(695, 540));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }

    private javax.swing.JButton btn_generate;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextField txt_c;
    private javax.swing.JTextArea txt_certificate;
    private javax.swing.JTextField txt_cn;
    private javax.swing.JTextArea txt_info;
    private javax.swing.JTextField txt_l;
    private javax.swing.JTextField txt_o;
    private javax.swing.JTextField txt_ou;
    private javax.swing.JTextField txt_st;
}

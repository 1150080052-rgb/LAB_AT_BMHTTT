package week_05;

import javax.swing.JOptionPane;

/** Bài 5.5 - Băm mật khẩu bằng BCrypt, đăng ký / đăng nhập với SQL Server. */
public class frm_BCrypt extends javax.swing.JFrame {

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        btn_hash = new javax.swing.JButton();
        btn_verify = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hash = new javax.swing.JTextArea();
        btn_register = new javax.swing.JButton();
        btn_login = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        lbl_result = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BCrypt Password");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("BĂM MẬT KHẨU BẰNG BCRYPT");
        add(jLabel1, 20, 15, 620, 34);

        jLabel2.setText("Username:");
        add(jLabel2, 20, 60, 100, 22);
        txt_user.setText("sinhvien01");
        add(txt_user, 125, 57, 250, 28);

        jLabel3.setText("Password:");
        add(jLabel3, 20, 95, 100, 22);
        add(txt_password, 125, 92, 250, 28);

        jLabel4.setText("(ít nhất 8 ký tự)");
        add(jLabel4, 385, 95, 250, 22);

        btn_hash.setText("Hash Password");
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        add(btn_hash, 125, 130, 140, 30);

        btn_verify.setText("Verify Password");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        add(btn_verify, 275, 130, 150, 30);

        jLabel5.setText("BCrypt hash:");
        add(jLabel5, 20, 175, 100, 22);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane1.setViewportView(txt_hash);
        add(jScrollPane1, 125, 172, 520, 46);

        btn_register.setText("Register SQL");
        btn_register.addActionListener(this::btn_registerActionPerformed);
        add(btn_register, 125, 228, 140, 30);

        btn_login.setText("Login SQL");
        btn_login.addActionListener(this::btn_loginActionPerformed);
        add(btn_login, 275, 228, 150, 30);

        jLabel6.setText("Kết quả:");
        add(jLabel6, 20, 275, 100, 22);
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        add(lbl_result, 125, 267, 380, 38);

        lbl_status.setText("Nhập mật khẩu rồi bấm Hash Password.");
        add(lbl_status, 125, 310, 520, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(670, 360));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }

    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_login;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextArea txt_hash;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_user;
}

package week_05;

import javax.swing.JOptionPane;

/** Form nhập thông tin và kiểm tra kết nối SQL Server. */
public class frm_KetNoiSQL extends javax.swing.JFrame {

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_server = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_database = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        btn_test = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kết nối Microsoft SQL Server");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("KẾT NỐI MICROSOFT SQL SERVER");
        add(jLabel1, 20, 15, 450, 34);

        jLabel2.setText("Server:");
        add(jLabel2, 20, 63, 100, 22);
        txt_server.setText("127.0.0.1");
        add(txt_server, 125, 60, 320, 28);

        jLabel3.setText("Port:");
        add(jLabel3, 20, 98, 100, 22);
        txt_port.setText("14333");
        add(txt_port, 125, 95, 120, 28);

        jLabel4.setText("Database:");
        add(jLabel4, 20, 133, 100, 22);
        txt_database.setText("LAB5_HamBam");
        add(txt_database, 125, 130, 320, 28);

        jLabel5.setText("User:");
        add(jLabel5, 20, 168, 100, 22);
        txt_user.setText("lab5_user");
        add(txt_user, 125, 165, 320, 28);

        jLabel6.setText("Password:");
        add(jLabel6, 20, 203, 100, 22);
        add(txt_password, 125, 200, 320, 28);

        btn_test.setText("Test Connection");
        btn_test.addActionListener(this::btn_testActionPerformed);
        add(btn_test, 125, 242, 150, 30);

        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);
        add(btn_history, 285, 242, 130, 30);

        lbl_status.setText("Chưa kết nối.");
        add(lbl_status, 20, 282, 450, 40);

        getContentPane().setPreferredSize(new java.awt.Dimension(490, 335));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }

    private javax.swing.JButton btn_history;
    private javax.swing.JButton btn_test;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextField txt_database;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_port;
    private javax.swing.JTextField txt_server;
    private javax.swing.JTextField txt_user;
}

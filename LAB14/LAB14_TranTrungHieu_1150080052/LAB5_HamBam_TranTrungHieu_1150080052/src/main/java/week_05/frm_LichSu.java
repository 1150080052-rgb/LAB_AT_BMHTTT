package week_05;

/** Hiện 50 dòng mới nhất của bảng dbo.HashHistory. */
public class frm_LichSu extends javax.swing.JFrame {

    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    /** Đọc 50 dòng mới nhất từ SQL Server và hiện lên JTable. */
    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.HashHistory.");
        } catch (java.sql.SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
        // Cột "Giá trị băm" rộng hơn để dễ đọc
        if (tbl_history.getColumnCount() == 6) {
            int[] widths = {40, 140, 70, 50, 110, 350};
            for (int i = 0; i < widths.length; i++) {
                tbl_history.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
            }
        }
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_history = new javax.swing.JTable();
        btn_refresh = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lịch sử thao tác (SQL Server)");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("LỊCH SỬ THAO TÁC - BẢNG DBO.HASHHISTORY");
        add(jLabel1, 20, 15, 760, 34);

        jScrollPane1.setViewportView(tbl_history);
        add(jScrollPane1, 20, 55, 760, 260);

        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(this::btn_refreshActionPerformed);
        add(btn_refresh, 20, 325, 110, 30);

        lbl_status.setText("Đang tải...");
        add(lbl_status, 140, 329, 640, 22);

        getContentPane().setPreferredSize(new java.awt.Dimension(800, 370));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadData();
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }

    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTable tbl_history;
}

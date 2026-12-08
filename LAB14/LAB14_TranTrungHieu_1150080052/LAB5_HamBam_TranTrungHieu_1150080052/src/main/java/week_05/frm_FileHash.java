package week_05;

import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/** Bài 5.3 - Kiểm tra tính toàn vẹn tệp bằng SHA-256. */
public class frm_FileHash extends javax.swing.JFrame {

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_path = new javax.swing.JTextField();
        btn_choose = new javax.swing.JButton();
        btn_hash = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        btn_verify = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        lbl_result = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("File Hash - SHA-256");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        add(jLabel1, 20, 15, 620, 34);

        jLabel2.setText("Tệp:");
        add(jLabel2, 20, 60, 100, 22);
        add(txt_path, 125, 57, 520, 28);

        btn_choose.setText("Choose File");
        btn_choose.addActionListener(this::btn_chooseActionPerformed);
        add(btn_choose, 125, 95, 115, 30);

        btn_hash.setText("File Hash");
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        add(btn_hash, 250, 95, 115, 30);

        btn_save.setText("Save Hash");
        btn_save.addActionListener(this::btn_saveActionPerformed);
        add(btn_save, 375, 95, 115, 30);

        btn_verify.setText("Verify Hash");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        add(btn_verify, 500, 95, 120, 30);

        jLabel3.setText("SHA-256:");
        add(jLabel3, 20, 140, 100, 22);
        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        add(txt_hash, 125, 137, 520, 28);

        jLabel4.setText("Kết quả:");
        add(jLabel4, 20, 185, 100, 22);
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        add(lbl_result, 125, 175, 300, 41);

        lbl_status.setText("Bấm Choose File để chọn tệp.");
        add(lbl_status, 125, 222, 520, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(670, 275));
        pack();
    }

    private void add(java.awt.Component c, int x, int y, int w, int h) {
        getContentPane().add(c);
        c.setBounds(x, y, w, h);
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        frm_Menu.setNimbusLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }

    private javax.swing.JButton btn_choose;
    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JTextField txt_path;
}

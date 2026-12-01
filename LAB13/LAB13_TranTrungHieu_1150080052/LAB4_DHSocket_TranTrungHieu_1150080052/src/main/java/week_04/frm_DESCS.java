package week_04;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/** Mã hóa / giải mã DES bằng khóa DES lấy từ A.txt hoặc B.txt (suy ra từ khóa chung Diffie-Hellman). */
public class frm_DESCS extends JFrame {

    private final JTextField txt_key = new JTextField(20);
    private final JButton btn_alicekey = new JButton("Open Alice's Key");
    private final JButton btn_bobkey = new JButton("Open Bob's Key");
    private final JTextArea txt_plaintext = new JTextArea(3, 50);
    private final JTextArea txt_ciphertext = new JTextArea(3, 50);
    private final JButton btn_encrypt = new JButton("Encrypt");
    private final JButton btn_decrypt = new JButton("Decrypt");
    private final JButton btn_save = new JButton("Save to File");
    private final JButton btn_open = new JButton("Open File");
    private final JLabel lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");

    public frm_DESCS() {
        setTitle("DESCS - DES với khóa Diffie-Hellman - Trần Trung Hiếu - 1150080052");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        JLabel title = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        txt_plaintext.setLineWrap(true);
        txt_ciphertext.setLineWrap(true);

        JPanel keyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        keyRow.add(new JLabel("Key (HEX):"));
        keyRow.add(txt_key);
        keyRow.add(btn_alicekey);
        keyRow.add(btn_bobkey);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.add(btn_encrypt);
        btnRow.add(btn_decrypt);
        btnRow.add(btn_save);
        btnRow.add(btn_open);

        addRow(title, 0);
        addRow(keyRow, 1);
        addRow(new JLabel("Plaintext:"), 2);
        addRow(new JScrollPane(txt_plaintext), 3);
        addRow(new JLabel("Ciphertext:"), 4);
        addRow(new JScrollPane(txt_ciphertext), 5);
        addRow(btnRow, 6);
        addRow(lbl_status, 7);

        btn_alicekey.addActionListener(e -> loadKey("A.txt", "Alice"));
        btn_bobkey.addActionListener(e -> loadKey("B.txt", "Bob"));
        btn_encrypt.addActionListener(e -> encrypt());
        btn_decrypt.addActionListener(e -> decrypt());
        btn_save.addActionListener(e -> {
            String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
            if (path != null) {
                lbl_status.setText("Đã lưu: " + path);
            }
        });
        btn_open.addActionListener(e -> {
            String path = FileTextIO.openText(this, txt_ciphertext);
            if (path != null) {
                lbl_status.setText("Đã mở: " + path);
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(Component c, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 10, 4, 10);
        g.gridx = 0;
        g.gridy = y;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        add(c, g);
    }

    private void loadKey(String file, String owner) {
        try {
            txt_key.setText(LocalExchange.loadText(file));
            lbl_status.setText("Đã nạp khóa DES của " + owner + " từ " + file + ".");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void encrypt() {
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(txt_plaintext.getText(), txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void decrypt() {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this,
                    "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}

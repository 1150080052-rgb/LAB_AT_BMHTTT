package week_04;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Form dùng chung cho Alice và Bob (Diffie-Hellman).
 * initiator = true  -> Alice: chọn p, g, ghi A.pub, đọc B.pub, ghi A.txt.
 * initiator = false -> Bob: đọc A.pub để dùng CÙNG p, g, ghi B.pub, đọc A.pub, ghi B.txt.
 * Khóa riêng chỉ nằm trong bộ nhớ (myKeys), không ghi ra tệp.
 */
public class frm_DHParty extends JFrame {

    private final String me;
    private final String peer;
    private final boolean initiator;
    private final String myPub;
    private final String peerPub;
    private final String myTxt;

    private KeyPair myKeys;
    private PublicKey peerKey;
    private byte[] secret;

    private final JTextArea txt_mykey = newArea();
    private final JTextArea txt_peerkey = newArea();
    private final JTextArea txt_secret = newArea();
    private final JTextField txt_fingerprint = newField();
    private final JTextField txt_deskey = newField();
    private final JButton btn_generate;
    private final JButton btn_display;
    private final JButton btn_secret = new JButton("Make Secret Key");
    private final JButton btn_encryptkey = new JButton("Encrypt Secret Key");
    private final JLabel lbl_status = new JLabel("Sẵn sàng.");

    public frm_DHParty(String me, String peer, boolean initiator) {
        this.me = me;
        this.peer = peer;
        this.initiator = initiator;
        this.myPub = initiator ? "A.pub" : "B.pub";
        this.peerPub = initiator ? "B.pub" : "A.pub";
        this.myTxt = initiator ? "A.txt" : "B.txt";
        this.btn_generate = new JButton(me + "'s Key Generate");
        this.btn_display = new JButton(peer + "'s Key Display");

        setTitle(me + " - Diffie-Hellman - Trần Trung Hiếu - 1150080052");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        JLabel title = new JLabel(me.toUpperCase() + " - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel fp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        fp.add(txt_fingerprint);
        fp.add(new JLabel("   (so sánh với form bên kia: phải giống nhau)"));

        lbl_status.setPreferredSize(new Dimension(560, 44));

        row(0, title, null);
        row(1, btn_generate, new JLabel("→ lưu data_lab4\\" + myPub));
        row(2, new JLabel(me + " public key:"), new JScrollPane(txt_mykey));
        row(3, btn_display, new JLabel("← đọc data_lab4\\" + peerPub));
        row(4, new JLabel(peer + " public key:"), new JScrollPane(txt_peerkey));
        row(5, btn_secret, null);
        row(6, new JLabel("Shared secret:"), new JScrollPane(txt_secret));
        row(7, new JLabel("Vân tay SHA-256:"), fp);
        row(8, btn_encryptkey, new JLabel("→ tạo khóa DES, lưu data_lab4\\" + myTxt));
        row(9, new JLabel("Khóa DES (HEX):"), txt_deskey);
        row(10, lbl_status, null);

        btn_generate.addActionListener(e -> generate());
        btn_display.addActionListener(e -> display());
        btn_secret.addActionListener(e -> makeSecret());
        btn_encryptkey.addActionListener(e -> encryptKey());

        pack();
        setLocation(initiator ? 10 : 680, 60); // Alice bên trái, Bob bên phải để thấy cả hai
    }

    private static JTextArea newArea() {
        JTextArea a = new JTextArea(2, 38);
        a.setLineWrap(true);
        a.setEditable(false);
        return a;
    }

    private static JTextField newField() {
        JTextField f = new JTextField(20);
        f.setEditable(false);
        return f;
    }

    private void row(int y, Component left, Component right) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 10, 4, 10);
        c.gridy = y;
        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        if (right == null) {
            c.gridwidth = 2;
            add(left, c);
            return;
        }
        add(left, c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        add(right, c);
    }

    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    private void generate() {
        try {
            if (initiator) {
                myKeys = CryptoUtil.generateDhKeyPair();                  // Alice chọn tham số p, g
                peerKey = null;                                           // khóa cũ của Bob không còn hợp lệ
                txt_peerkey.setText("");
            } else {
                PublicKey aliceKey = LocalExchange.loadPublicKey(peerPub);
                myKeys = CryptoUtil.generateDhKeyPair(aliceKey);          // Bob dùng CÙNG p, g của Alice
            }
            LocalExchange.savePublicKey(myPub, myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa " + me + ", lưu " + LocalExchange.path(myPub) + " "
                    + HistoryDao.tryInsert(me, "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert(me, "GENERATE_KEY", "FAIL");
            error(ex);
        }
    }

    private void display() {
        try {
            peerKey = LocalExchange.loadPublicKey(peerPub);
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của " + peer + ". "
                    + HistoryDao.tryInsert(me, "READ_" + peerPub.toUpperCase(), "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert(me, "READ_" + peerPub.toUpperCase(), "FAIL");
            error(ex);
        }
    }

    private void makeSecret() {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this,
                    "Cần bấm " + me + "'s Key Generate và " + peer + "'s Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                    + HistoryDao.tryInsert(me, "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert(me, "MAKE_SECRET", "FAIL");
            error(ex);
        }
    }

    private void encryptKey() {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText(myTxt, desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path(myTxt) + " "
                    + HistoryDao.tryInsert(me, "SAVE_" + myTxt.toUpperCase(), "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert(me, "SAVE_" + myTxt.toUpperCase(), "FAIL");
            error(ex);
        }
    }
}

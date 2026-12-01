package week_04;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Bài 4.2 - Client socket có giao diện: bắt tay Diffie-Hellman, rồi gửi thông điệp mã hóa AES-GCM. */
public class frm_socket_Client extends JFrame {

    private final JTextField txt_host = new JTextField("127.0.0.1", 12);
    private final JTextField txt_port = new JTextField(String.valueOf(SocketProtocol.DEFAULT_PORT), 6);
    private final JButton btn_connect = new JButton("Connect");
    private final JButton btn_disconnect = new JButton("Disconnect");
    private final JTextArea txt_message = new JTextArea(3, 64);
    private final JButton btn_send = new JButton("Send to Server");
    private final JTextArea txt_log = new JTextArea(7, 64);
    private final JLabel lbl_status = new JLabel("Chưa kết nối.");

    private SocketProtocol.Channel channel;   // null = chưa kết nối

    public frm_socket_Client() {
        setTitle("Socket Client - DH + AES-GCM - Trần Trung Hiếu - 1150080052");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel conn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        conn.add(new JLabel("Server IP:"));
        conn.add(txt_host);
        conn.add(new JLabel("Port:"));
        conn.add(txt_port);
        conn.add(btn_connect);
        conn.add(btn_disconnect);

        JPanel sendRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sendRow.add(btn_send);

        txt_message.setLineWrap(true);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(new EmptyBorder(10, 10, 4, 10));
        JComponent[] parts = {
            title, conn, new JLabel("Thông điệp:"), new JScrollPane(txt_message), sendRow,
            new JLabel("Nhật ký phía Client:"), new JScrollPane(txt_log)
        };
        for (JComponent c : parts) {
            c.setAlignmentX(LEFT_ALIGNMENT);
            body.add(c);
        }
        lbl_status.setBorder(new EmptyBorder(4, 10, 8, 10));

        add(body, BorderLayout.CENTER);
        add(lbl_status, BorderLayout.SOUTH);

        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        btn_connect.addActionListener(e -> connect());
        btn_send.addActionListener(e -> send());
        btn_disconnect.addActionListener(e -> disconnect());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeQuietly();
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    private void closeQuietly() {
        try {
            if (channel != null) {
                channel.close();
            }
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
    }

    private void connect() {
        Socket socket = new Socket();
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            socket.connect(new InetSocketAddress(host, port), 5000);       // tối đa 5 giây
            channel = SocketProtocol.client(socket);                       // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            try {
                socket.close();
            } catch (Exception ignored) {
            }
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void send() {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void disconnect() {
        closeQuietly();
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}

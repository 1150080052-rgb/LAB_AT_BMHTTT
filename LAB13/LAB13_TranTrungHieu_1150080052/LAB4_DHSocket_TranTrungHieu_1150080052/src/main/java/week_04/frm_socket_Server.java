package week_04;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

/** Bài 4.2 - Server socket có giao diện (chạy ServerWorker ở luồng nền). */
public class frm_socket_Server extends JFrame {

    private final JTextField txt_port = new JTextField(String.valueOf(SocketProtocol.DEFAULT_PORT), 8);
    private final JButton btn_start = new JButton("Start");
    private final JButton btn_stop = new JButton("Stop");
    private final JTextArea txt_log = new JTextArea(14, 64);
    private final JLabel lbl_status = new JLabel("Server chưa chạy.");
    private ServerWorker worker;     // server chạy ở luồng nền

    public frm_socket_Server() {
        setTitle("Socket Server - DH + AES-GCM - Trần Trung Hiếu - 1150080052");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controls.add(new JLabel("Port:"));
        controls.add(txt_port);
        controls.add(btn_start);
        controls.add(btn_stop);

        JLabel note = new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBorder(new EmptyBorder(10, 10, 4, 10));
        for (java.awt.Component c : new java.awt.Component[] {title, controls, note}) {
            ((javax.swing.JComponent) c).setAlignmentX(LEFT_ALIGNMENT);
            top.add(c);
        }

        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        lbl_status.setBorder(new EmptyBorder(4, 10, 8, 10));

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(txt_log), BorderLayout.CENTER);
        add(lbl_status, BorderLayout.SOUTH);

        btn_stop.setEnabled(false);
        btn_start.addActionListener(e -> startServer());
        btn_stop.addActionListener(e -> stopServer());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (worker != null) {
                    worker.stop();          // giải phóng cổng khi đóng cửa sổ
                }
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void startServer() {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void stopServer() {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}

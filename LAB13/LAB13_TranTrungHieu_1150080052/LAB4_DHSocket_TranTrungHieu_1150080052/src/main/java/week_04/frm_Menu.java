package week_04;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/** Menu chính của LAB 4. Mở các form từ đây để dùng chung một kết nối SQL Server (lịch sử được ghi vào DB). */
public class frm_Menu extends JFrame {

    public frm_Menu() {
        setTitle("LAB 4 - Diffie-Hellman và Socket - Trần Trung Hiếu - 1150080052");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel hint = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):", SwingConstants.CENTER);

        JPanel head = new JPanel(new GridLayout(2, 1, 0, 6));
        head.setBorder(new EmptyBorder(14, 14, 6, 14));
        head.add(title);
        head.add(hint);

        JPanel grid = new JPanel(new GridLayout(0, 2, 12, 12));
        grid.setBorder(new EmptyBorder(8, 14, 16, 14));
        grid.add(button("4.1 Alice", () -> new frm_Alice().setVisible(true)));
        grid.add(button("4.1 Bob", () -> new frm_Bob().setVisible(true)));
        grid.add(button("4.1 DESCS", () -> new frm_DESCS().setVisible(true)));
        grid.add(button("4.2 Socket Server", () -> new frm_socket_Server().setVisible(true)));
        grid.add(button("4.2 Socket Client", () -> new frm_socket_Client().setVisible(true)));
        grid.add(button("Kết nối SQL Server", () -> new frm_KetNoiSQL().setVisible(true)));
        grid.add(button("Xem lịch sử", () -> new frm_LichSu().setVisible(true)));

        add(head, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private static JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setPreferredSize(new Dimension(220, 32));
        b.addActionListener(e -> action.run());
        return b;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}

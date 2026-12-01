package week_04;

import java.awt.EventQueue;

public class frm_Alice extends frm_DHParty {

    public frm_Alice() {
        super("Alice", "Bob", true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_Alice().setVisible(true));
    }
}

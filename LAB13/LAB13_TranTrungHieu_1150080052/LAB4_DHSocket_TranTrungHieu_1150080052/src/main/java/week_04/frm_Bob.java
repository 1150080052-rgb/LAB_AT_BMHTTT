package week_04;

import java.awt.EventQueue;

public class frm_Bob extends frm_DHParty {

    public frm_Bob() {
        super("Bob", "Alice", false);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}

package mytest;

import javax.swing.JFrame;

public class RegAndLog extends JFrame {
    public RegAndLog() {
        setBounds(400, 300, 700, 260);
        RLview rl = new RLview();
        add(rl);
        setDefaultCloseOperation(2);
        setVisible(true);
        setResizable(false);
    }

    public static void main(String[] args) {
        RegAndLog window = new RegAndLog();
        window.setTitle("欢迎来到坦克大战");
    }
}

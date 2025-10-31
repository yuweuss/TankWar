package tank2;

import mytest.RegAndLog;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StartFrame extends JFrame implements KeyListener {
    ImageIcon imgBack = new ImageIcon("images/back.jpg");
    ImageIcon imgSelect = new ImageIcon("images/select.jpg");
    ImageIcon imgbutton1 = new ImageIcon("images/bf1.jpg");
    ImageIcon imgbutton2 = new ImageIcon("images/bf2.jpg");
    ImageIcon runTank1 = new ImageIcon("images/runTank11.png");
    ImageIcon runTank2 = new ImageIcon("images/runTank12.png");

    JLabel jlBack;
    JLabel jlSelect1;
    JLabel jlButton1;
    JLabel jlButton2;
    JLabel jlRunTank1;
    JLabel jlRunTank2;
    int choose;
    static String userName;
    JButton jb;

    public static String getUserName() {
        return userName;
    }

    public StartFrame() {
        this.jlBack = new JLabel(this.imgBack);
        this.jlSelect1 = new JLabel(this.imgSelect);
        this.jlButton1 = new JLabel(this.imgbutton1);
        this.jlButton2 = new JLabel(this.imgbutton2);
        this.jlRunTank1 = new JLabel(this.runTank1);
        this.jlRunTank2 = new JLabel(this.runTank2);
        this.jb = new JButton(this.imgbutton1);
        this.jlSelect1.setFocusable(true);
        this.jlSelect1.addKeyListener(this);

        this.jlButton1.setBounds(330, 370, 140, 40);
        this.jlButton1.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                new Thread(new Music("music/choose.wav")).start();
                jlSelect1.setBounds(260, 368, 70, 40);
            }

            public void mousePressed(MouseEvent e) {
                // 获取玩家姓名
                String name = JOptionPane.showInputDialog("请输入玩家姓名：");
                if (name == null || name.trim().isEmpty()) {
                    userName = "匿名玩家";
                } else {
                    userName = name;
                }

                dispose();
                Music.closeSound();
                new GameFrame(); // 进入游戏
            }
        });

        this.jlButton2.setBounds(331, 450, 140, 40);
        this.jlButton2.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                new Thread(new Music("music/choose.wav")).start();
                jlSelect1.setBounds(260, 448, 70, 40);
            }

            public void mousePressed(MouseEvent e) {
                dispose();
                Music.closeSound();
                new DoubleFrame(); // 进入双人对战游戏
            }
        });

        this.add(jlSelect1);
        this.add(jlButton1);
        this.add(jlButton2);
        this.add(jlRunTank1);
        this.add(jlRunTank2);
        this.getContentPane().add(this.jlBack);
        this.jlBack.setBounds(60, 20, imgBack.getIconWidth(), imgBack.getIconHeight());
        ((JPanel) this.getContentPane()).setOpaque(false);
        this.getLayeredPane().add(this.jlBack, Integer.valueOf(-1));

        this.setBackground(Color.black);
        this.setLayout(null); // 设置为null布局，便于自定义控件位置
        this.setTitle("欢迎来到坦克大战");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        // 动画效果：坦克来回跑动
        Thread tankRun = new Thread(new Runnable() {
            int x1 = -481;
            int y1 = 5;
            int x2 = 800;
            int y2 = 5;
            boolean dir = true;

            public void run() {
                while (true) {
                    if (dir) {
                        x1 += 5;
                        jlRunTank1.setBounds(x1, y1, 481, 90);
                    }

                    if (x1 > 770) {
                        dir = false;
                        x1 = -481;
                    }

                    if (!dir) {
                        x2 -= 5;
                        jlRunTank2.setBounds(x2, y2, 481, 90);
                    }

                    if (x2 < -481) {
                        dir = true;
                        x2 = 800;
                    }

                    try {
                        Thread.sleep(30L);
                    } catch (Exception var2) {
                    }

                    repaint();
                }
            }
        });
        tankRun.start();
    }

    public static void main(String[] args) {
        Music.openSound();
        new StartFrame();
        new RegAndLog(); // 如果有注册和登录的需求
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) { // 上
            new Thread(new Music("music/choose.wav")).start();
            jlSelect1.setBounds(260, 368, 70, 40);
            choose = 1;
        }

        if (e.getKeyCode() == KeyEvent.VK_S) { // 下
            new Thread(new Music("music/choose.wav")).start();
            jlSelect1.setBounds(260, 448, 70, 40);
            choose = 2;
        }

        if (e.getKeyCode() == KeyEvent.VK_ENTER && choose == 1) {
            new Thread(new Music("music/choose.wav")).start();
            userName = JOptionPane.showInputDialog("请输入玩家姓名：");
            if (userName == null || userName.trim().isEmpty()) {
                userName = "匿名玩家"; // 默认用户名
            }
            dispose();
            Music.closeSound();
            new GameFrame(); // 进入游戏
        }

        if (e.getKeyCode() == KeyEvent.VK_ENTER && choose == 2) {
            dispose();
            Music.closeSound();
            new DoubleFrame(); // 进入双人对战游戏
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}

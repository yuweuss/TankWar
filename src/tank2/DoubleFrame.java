package tank2;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import tank2.DoubleTank1.Direction;

public class DoubleFrame extends JFrame implements Runnable, ActionListener {
    static DoubleTank1 dt1;
    static DoubleTank2 dt2;
    static List<DoubleMissile1> missiles1;
    static List<DoubleMissile2> missiles2;
    static List<Explode> explodes;
    Arm arm = new Arm();
    public static Boolean play;

    private boolean countdownActive = false;
    private int countdownNumber = 3;
    private float scale = 1.0f;
    private boolean scaleUp = true;
    private volatile boolean gameOver = false; // 控制游戏循环安全

    static {
        dt1 = new DoubleTank1(150, 200, Direction.STOP);
        dt2 = new DoubleTank2(590, 200, DoubleTank2.Direction.STOP);
        missiles1 = new ArrayList<>();
        missiles2 = new ArrayList<>();
        explodes = new ArrayList<>();
        play = false;
    }

    public DoubleFrame() {
        this.createMenu();
        this.addKeyListener(dt1);
        this.addKeyListener(dt2);
        this.setSize(800, 600);
        this.setTitle("双人对战");
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JPanel jp = new JPanel() {
            {
                this.setBackground(Color.gray);
            }

            public void paint(Graphics g) {
                super.paint(g);

                g.drawString("玩家1攻击力：" + DoubleMissile1.getFit(), 10, 30);
                g.drawString("玩家1血量：" + dt1.getLife(), 10, 60);
                g.drawRect(10, 80, 200, 15);
                g.fillRect(10, 80, dt1.getLife(), 15);

                g.drawString("玩家2攻击力：" + DoubleMissile2.getFit(), 675, 30);
                g.drawString("玩家2血量：" + dt2.getLife(), 680, 60);
                g.drawRect(580, 80, 200, 15);
                g.fillRect(580 + (200 - dt2.getLife()), 80, dt2.getLife(), 15);

                if (countdownActive) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setColor(Color.RED);
                    g2.setFont(g2.getFont().deriveFont(72f * scale));
                    FontMetrics fm = g2.getFontMetrics();
                    String text = String.valueOf(countdownNumber);
                    int w = fm.stringWidth(text);
                    int h = fm.getHeight();
                    g2.drawString(text, (getWidth() - w) / 2, (getHeight() + h) / 2 - fm.getDescent());

                    if (scaleUp) {
                        scale += 0.05f;
                        if (scale >= 1.5f) scaleUp = false;
                    } else {
                        scale -= 0.05f;
                        if (scale <= 1.0f) scaleUp = true;
                    }
                } else {
                    dt1.draw(g);
                    dt1.eat(arm);
                    dt1.collideWithTanks(dt2);

                    dt2.draw(g);
                    dt2.eat(arm);
                    dt2.collideWithTanks(dt1);

                    arm.draw(g);

                    for (DoubleMissile1 m1 : missiles1) {
                        m1.draw(g);
                        m1.hitTank(dt2);
                    }
                    for (DoubleMissile2 m2 : missiles2) {
                        m2.draw(g);
                        m2.hitTank(dt1);
                    }
                    for (Explode e : explodes) {
                        e.draw(g);
                    }
                }
            }
        };
        this.add(jp);

        new Thread(this).start(); // 启动游戏循环
    }

    public static void main(String[] args) {
        new DoubleFrame();
    }

    public void createMenu() {
        JMenuBar jmb = new JMenuBar();
        JMenu jm1 = new JMenu("游戏");
        JMenu jm2 = new JMenu("帮助");

        JMenuItem jmi1 = new JMenuItem("背景音乐开/关");
        JMenuItem jmi3 = new JMenuItem("返回到主界面");
        JMenuItem jmi2 = new JMenuItem("关于游戏");

        jm1.add(jmi1);
        jm1.add(jmi3);
        jm2.add(jmi2);

        jmb.add(jm1);
        jmb.add(jm2);
        this.setJMenuBar(jmb);

        jmi1.addActionListener(this);
        jmi1.setActionCommand("music");
        jmi2.addActionListener(this);
        jmi2.setActionCommand("help");
        jmi3.addActionListener(this);
        jmi3.setActionCommand("back");
    }

    public void run() {
        while (!gameOver) {
            try {
                Thread.sleep(20L);
                this.repaint();

                if (!countdownActive && !gameOver) {
                    if (dt1.getLife() <= 0 || dt2.getLife() <= 0) {
                        gameOver = true; // 停止循环
                        SwingUtilities.invokeLater(this::showGameOverDialog);
                    }
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void showGameOverDialog() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "有玩家被击毁！是否重新开始游戏？",
                "游戏结束",
                JOptionPane.YES_NO_OPTION
        );

        if (response == JOptionPane.YES_OPTION) {
            restartGame();
        } else {
            this.dispose();
            new StartFrame();
        }
    }

    private void restartGame() {
        this.removeKeyListener(dt1);
        this.removeKeyListener(dt2);

        dt1 = new DoubleTank1(150, 200, DoubleTank1.Direction.STOP);
        dt2 = new DoubleTank2(590, 200, DoubleTank2.Direction.STOP);

        this.addKeyListener(dt1);
        this.addKeyListener(dt2);

        missiles1.clear();
        missiles2.clear();
        explodes.clear();
        arm = new Arm();

        startCountdown();

        gameOver = false;
        new Thread(this).start(); // 重新启动循环
    }

    private void startCountdown() {
        countdownActive = true;
        countdownNumber = 3;
        scale = 1.0f;
        scaleUp = true;

        new Thread(() -> {
            try {
                while (countdownNumber > 0) {
                    repaint();
                    Thread.sleep(1000);
                    countdownNumber--;
                }
                countdownActive = false;
                repaint();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "music":
                play = !play;
                if (play) Music.openSound();
                else Music.closeSound();
                break;
            case "help":
                JOptionPane.showMessageDialog(null,
                        "玩家1操作：W、向上，A、向左，S、向下，D、向右，J、发射炮弹\n" +
                                "玩家2操作：↑、向上，↓、向下，←、向左，→、向右，P、发射炮弹",
                        "提示", JOptionPane.INFORMATION_MESSAGE);
                break;
            case "back":
                Object[] options = {"确定", "取消"};
                int response = JOptionPane.showOptionDialog(this,
                        "您确认要返回到主界面！",
                        "返回主界面",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null, options, options[0]);
                if (response == 0) {
                    gameOver = true; // 停止循环
                    this.dispose();
                    new StartFrame();
                }
                break;
        }
    }
}

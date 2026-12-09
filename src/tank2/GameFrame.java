//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Icon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import tank2.Tank.Direction;

public class GameFrame extends JFrame implements ActionListener, Runnable {
    static int enemyNumber = 2;
    static int round = 1;
    static int difficulty = 0;
    static List<Tank> tanks = new ArrayList();
    static List<Missile> missiles = new ArrayList();
    static List<Explode> explodes = new ArrayList();
    static List<Wall> walls = new ArrayList();
    static List<HardWall> hWalls = new ArrayList();
    static List<Tree> trees = new ArrayList();
    static List<River> rivers = new ArrayList();
    public static boolean play = false;
    public static boolean printable = true;
    static Home home = new Home();
    static Tank hero;

    static {
        hero = new Tank(220, 480, true, Direction.STOP);
    }

    public static void setDifficulty(int difficulty1) {
        difficulty = difficulty1;
    }

    public GameFrame() {
        Map.changeMap(difficulty);
        tanks.add(new Tank(80, 50, false, Direction.D));
        this.addKeyListener(hero);
        this.createMenu();
        this.setTitle("坦克大战");
        this.setVisible(true);
        this.setSize(1500, 900);
        this.setResizable(false);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(3);
        Thread th = new Thread(this);
        th.start();
        JPanel jp = new JPanel() {
            {
                this.setBackground(Color.gray);
            }

            public void paint(Graphics g) {
                super.paint(g);
                g.drawString("你的分数：" + Missile.getCount(), 10, 20);
                g.drawString("你的生命值：" + GameFrame.hero.getLife(), 10, 40);
                g.drawString("敌人对你的伤害：" + Missile.getHurt(), 10, 60);
                g.drawString("第：" + GameFrame.round + " 轮战斗" + "，敌人总数：" + GameFrame.tanks.size(), 10, 80);
                g.drawRect(50, 675, 1400, 30);
                g.fillRect(50, 675, GameFrame.hero.getLife() * 14, 30);
                GameFrame.hero.draw(g);
                GameFrame.home.draw(g);
                GameFrame.hero.collideWithTanks(GameFrame.tanks);
                GameFrame.hero.collideWithHome(GameFrame.home);

                int i;
                Missile tx;
                int n;
                Wall w;
                HardWall hw;
                for(i = 0; i < GameFrame.missiles.size(); ++i) {
                    tx = (Missile)GameFrame.missiles.get(i);
                    tx.draw(g);
                    tx.hitTanks(GameFrame.tanks);
                    tx.hitTank(GameFrame.hero);
                    tx.hitHome();

                    for(n = 0; n < GameFrame.walls.size(); ++n) {
                        w = (Wall)GameFrame.walls.get(n);
                        tx.hitWalls(w);
                    }

                    for(n = 0; n < GameFrame.hWalls.size(); ++n) {
                        hw = (HardWall)GameFrame.hWalls.get(n);
                        tx.hitWalls(hw);
                    }
                }

                Tank t;
                for(i = 0; i < GameFrame.tanks.size(); ++i) {
                    t = (Tank)GameFrame.tanks.get(i);
                    t.draw(g);

                    for(n = 0; n < GameFrame.walls.size(); ++n) {
                        w = (Wall)GameFrame.walls.get(n);
                        w.draw(g);
                        t.collideWall(w);
                        GameFrame.hero.collideWall(w);
                    }

                    for(n = 0; n < GameFrame.hWalls.size(); ++n) {
                        hw = (HardWall)GameFrame.hWalls.get(n);
                        hw.draw(g);
                        t.collideHardWall(hw);
                        GameFrame.hero.collideHardWall(hw);
                    }

                    for(n = 0; n < GameFrame.rivers.size(); ++n) {
                        River river = (River)GameFrame.rivers.get(n);
                        river.draw(g);
                        t.collideRiver(river);
                        GameFrame.hero.collideRiver(river);
                    }

                    for(n = 0; n < GameFrame.trees.size(); ++n) {
                        Tree tree = (Tree)GameFrame.trees.get(n);
                        tree.draw(g);
                    }

                    t.collideWithTanks(GameFrame.tanks);
                    t.collideWithHome(GameFrame.home);
                }

                for(i = 0; i < GameFrame.explodes.size(); ++i) {
                    Explode e = (Explode)GameFrame.explodes.get(i);
                    e.draw(g);
                }

                if (GameFrame.tanks.size() == 0 && GameFrame.round < 6) {
                    for(i = 0; i < GameFrame.enemyNumber * 2; ++i) {
                        tx = null;
                        if (i < 2) {
                            t = new Tank(100 + 70 * i, 50, false, Direction.L);
                        } else if (i > 3) {
                            t = new Tank(510, i * 50 + 20, false, Direction.R);
                        } else {
                            t = new Tank(50 + i * 50, 500, false, Direction.U);
                        }

                        GameFrame.tanks.add(t);
                    }

                    ++GameFrame.enemyNumber;
                    ++GameFrame.round;
                }

            }
        };
        this.add(jp);
    }

    public void createMenu() {
        JMenuBar jmb = new JMenuBar();
        JMenu jm1 = new JMenu("游戏");
        JMenu jm2 = new JMenu("历史记录");
        JMenu jm3 = new JMenu("帮助");
        JMenu jm4 = new JMenu("游戏难度");
        JMenuItem jmi1 = new JMenuItem("暂停/继续");
        JMenuItem jmi2 = new JMenuItem("继续");
        JMenuItem jmi10 = new JMenuItem("重新开始");
        JMenuItem jmi3 = new JMenuItem("背景音乐开/关");
        JMenuItem jmi11 = new JMenuItem("返回到主界面");
        JMenuItem jmi4 = new JMenuItem("最高记录");
        JMenuItem jmi5 = new JMenuItem("玩家得分记录");
        JMenuItem jmi6 = new JMenuItem("关于游戏");
        JMenuItem jmi12 = new JMenuItem("自定义地图");
        JMenuItem jmi7 = new JMenuItem("普通模式");
        JMenuItem jmi8 = new JMenuItem("人间模式");
        JMenuItem jmi9 = new JMenuItem("地狱模式");
        jmb.add(jm1);
        jmb.add(jm2);
        jmb.add(jm4);
        jmb.add(jm3);
        jm1.add(jmi1);
        jm1.add(jmi10);
        jm1.add(jmi3);
        jm1.add(jmi11);
        jm2.add(jmi4);
        jm2.add(jmi5);
        jm3.add(jmi6);
        jm3.add(jmi12);
        jm4.add(jmi7);
        jm4.add(jmi8);
        jm4.add(jmi9);
        jmi1.addActionListener(this);
        jmi1.setAccelerator(KeyStroke.getKeyStroke("P"));
        jmi1.setActionCommand("stop");
        jmi2.addActionListener(this);
        jmi2.setActionCommand("continue");
        jmi3.addActionListener(this);
        jmi3.setAccelerator(KeyStroke.getKeyStroke("F2"));
        jmi3.setActionCommand("music");
        jmi4.addActionListener(this);
        jmi4.setActionCommand("rank");
        jmi5.addActionListener(this);
        jmi5.setActionCommand("history");
        jmi6.addActionListener(this);
        jmi6.setActionCommand("help");
        jmi7.addActionListener(this);
        jmi7.setActionCommand("difficulty1");
        jmi8.addActionListener(this);
        jmi8.setActionCommand("difficulty2");
        jmi9.addActionListener(this);
        jmi9.setActionCommand("difficulty3");
        jmi10.addActionListener(this);
        jmi10.setAccelerator(KeyStroke.getKeyStroke("F1"));
        jmi10.setActionCommand("restart");
        jmi11.addActionListener(this);
        jmi11.setActionCommand("back");
        jmi12.addActionListener(this);
        jmi12.setActionCommand("diy");
        this.setJMenuBar(jmb);
    }

    public static void main(String[] args) {
        new GameFrame();
    }

    public void run() {
        for(; printable; this.repaint()) {
            try {
                if (Missile.getCount() == 31 || !hero.isLive()) {
                    printable = false;
                    if (Missile.getCount() == 31) {
                        (new Thread(new Music("music/win.wav"))).start();
                        JOptionPane.showMessageDialog((Component)null, "赢得胜利！");
                        this.maxScore();
                    }

                    if (!hero.isLive()) {
                        (new Thread(new Music("music/lose.wav"))).start();
                        JOptionPane.showMessageDialog((Component)null, "游戏结束！");
                        this.maxScore();
                    }

                    try {
                        FileWriter fw = new FileWriter("txt/score.txt", true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write("\t\t" + StartFrame.getUserName() + "获得的分数为：" + Missile.getCount() + "\n");
                        bw.close();
                        fw.close();
                    } catch (Exception var3) {
                        var3.printStackTrace();
                    }
                }

                Thread.sleep(20L);
            } catch (Exception var4) {
                var4.printStackTrace();
            }
        }

    }

    public void maxScore() {
        String str = MaxScore.readTxt();
        String[] newstr = str.split(":");
        int b = Integer.parseInt(newstr[1]);
        if (Missile.getCount() > b) {
            b = Missile.getCount();
            MaxScore.write(StartFrame.getUserName(), b);
            if (StartFrame.getUserName().equals("匿名玩家")) {
                JOptionPane.showMessageDialog((Component)null, "恭喜您获得了最高分" + b);
            } else {
                JOptionPane.showMessageDialog((Component)null, StartFrame.getUserName() + "，" + "恭喜您获得了最高分" + b);
            }
        }

    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("stop")) {
            if (printable) {
                printable = false;
            } else {
                printable = true;
                (new Thread(this)).start();
            }
        }

        if (e.getActionCommand().equals("music")) {
            play = !play;
            if (play) {
                Music.openSound();
            } else {
                Music.closeSound();
            }
        }

        Object[] options;
        int response;
        if (e.getActionCommand().equals("restart")) {
            printable = false;
            options = new Object[]{"确定", "取消"};
            response = JOptionPane.showOptionDialog(this, "您确认要开始新游戏！", "", 0, 3, (Icon)null, options, options[0]);
            if (response == 0) {
                printable = true;
                Home.setLive(true);
                hero.setLife(100);
                hero.setLive(true);
                hero.setTankLocation(220, 480, Direction.STOP);
                Missile.count = 0;
                round = 1;
                enemyNumber = 1;
                Tank.setNspeed(3);
                Tank.setTankColor(0);
                Home.setHomeLocation(680, 330);
                Missile.setMissileColor(0);
                Missile.setNspeed(4);
                Missile.setHurt(20);
                tanks.clear();
                missiles.clear();
                walls.clear();
                hWalls.clear();
                rivers.clear();
                trees.clear();
                setDifficulty(0);
                this.dispose();
                new GameFrame();
            } else {
                printable = true;
                (new Thread(this)).start();
            }
        }

        if (e.getActionCommand().equals("back")) {
            printable = false;
            options = new Object[]{"确定", "取消"};
            response = JOptionPane.showOptionDialog(this, "您确认要返回到主界面！", "", 0, 3, (Icon)null, options, options[0]);
            if (response == 0) {
                Home.setLive(true);
                hero.setLife(100);
                hero.setLive(true);
                hero.setTankLocation(220, 480, Direction.STOP);
                Missile.count = 0;
                round = 1;
                enemyNumber = 1;
                Tank.setNspeed(3);
                Tank.setTankColor(0);
                Home.setHomeLocation(290, 250);
                Missile.setMissileColor(0);
                Missile.setNspeed(4);
                Missile.setHurt(20);
                tanks.clear();
                missiles.clear();
                walls.clear();
                hWalls.clear();
                rivers.clear();
                trees.clear();
                setDifficulty(0);
                Music.openSound();
                this.dispose();
                new StartFrame();
                printable = true;
            } else {
                printable = true;
                (new Thread(this)).start();
            }
        }

        if (e.getActionCommand().equals("difficulty1")) {
            tanks.clear();
            missiles.clear();
            walls.clear();
            Tank.setNspeed(7);
            Tank.setTankColor(1);
            Missile.setNspeed(8);
            Missile.setMissileColor(1);
            setDifficulty(1);
            Home.setHomeLocation(665, 700);
            hero.setTankLocation(200, 460, Direction.STOP);
            this.dispose();
            new GameFrame();
        }

        if (e.getActionCommand().equals("difficulty2")) {
            tanks.clear();
            missiles.clear();
            walls.clear();
            Tank.setNspeed(9);
            Tank.setTankColor(2);
            Missile.setNspeed(10);
            Missile.setHurt(30);
            Missile.setMissileColor(2);
            Home.setHomeLocation(420, 400);
            hero.setTankLocation(220, 480, Direction.STOP);
            setDifficulty(2);
            this.dispose();
            new GameFrame();
        }

        if (e.getActionCommand().equals("difficulty3")) {
            tanks.clear();
            missiles.clear();
            Tank.setNspeed(11);
            Tank.setTankColor(3);
            Missile.setNspeed(12);
            Missile.setMissileColor(3);
            Missile.setHurt(40);
            Home.setHomeLocation(370, 345);
            hero.setTankLocation(200, 480, Direction.STOP);
            setDifficulty(3);
            this.dispose();
            new GameFrame();
        }

        if (e.getActionCommand().equals("history")) {
            try {
                new ScoreFrame();
            } catch (IOException var5) {
                var5.printStackTrace();
            }
        }

        if (e.getActionCommand().equals("rank")) {
            String str = MaxScore.readTxt();
            String[] newstr = str.split(":");
            int b = Integer.parseInt(newstr[1]);
            if (newstr[0].equals("")) {
                JOptionPane.showMessageDialog((Component)null, "匿名玩家获得了最高分：" + b);
            } else {
                JOptionPane.showMessageDialog((Component)null, newstr[0] + "获得了最高分：" + b);
            }
        }

        if (e.getActionCommand().equals("help")) {
            printable = false;
            JOptionPane.showMessageDialog((Component)null, "W:向上，A:向左，S:向下，D:向右，J:发射炮弹，R:加血,P:暂停\n开发者：第二十一组\n联系管理员：xxxxxxxxx", "提示", 1);
            printable = true;
            (new Thread(this)).start();
        }

        if (e.getActionCommand().equals("diy")) {
            tanks.clear();
            missiles.clear();
            walls.clear();
            hWalls.clear();
            rivers.clear();
            trees.clear();
            Home.setLive(true);
            hero.setLive(true);
            this.dispose();
            new DiyMapFrame();
        }

    }
}

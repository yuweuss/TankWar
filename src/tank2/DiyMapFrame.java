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
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import tank2.Tank.Direction;

public class DiyMapFrame extends JFrame implements Runnable, KeyListener, ActionListener {
    Tank drawTank;
    Home home;
    boolean press;
    boolean enter1;
    boolean enter2;
    boolean enter3;
    boolean enter4;
    boolean enter5;
    Clear clear;
    JMenuBar jmb;
    JMenu jm1;
    JMenu jm2;
    JMenuItem jmi1;
    JMenuItem jmi2;
    JMenuItem jmi3;

    public DiyMapFrame() {
        this.drawTank = new Tank(350, 230, true, Direction.STOP);
        this.home = new Home();
        Home.setHomeLocation(-50, -50);
        this.press = true;
        this.enter1 = true;
        this.enter2 = true;
        this.enter3 = true;
        this.enter4 = true;
        this.enter5 = true;
        this.clear = new Clear();
        this.jmb = new JMenuBar();
        this.jm1 = new JMenu("游戏");
        this.jm2 = new JMenu("帮助");
        this.jmi1 = new JMenuItem("开始游戏");
        this.jmi2 = new JMenuItem("关于自定义");
        this.jmi3 = new JMenuItem("返回游戏");
        this.setJMenuBar(this.jmb);
        this.jm1.add(this.jmi1);
        this.jm1.add(this.jmi3);
        this.jm2.add(this.jmi2);
        this.jmi1.setActionCommand("start");
        this.jmi1.addActionListener(this);
        this.jmi1.setAccelerator(KeyStroke.getKeyStroke("F1"));
        this.jmi2.setActionCommand("diy");
        this.jmi2.addActionListener(this);
        this.jmi3.setActionCommand("back");
        this.jmi3.addActionListener(this);
        this.jmi3.setAccelerator(KeyStroke.getKeyStroke("F2"));
        this.jmb.add(this.jm1);
        this.jmb.add(this.jm2);
        this.addKeyListener(this.drawTank);
        this.addKeyListener(this);
        this.setTitle("自定义地图");
        this.setSize(1500, 900);
        this.setVisible(true);
        this.setLocationRelativeTo((Component)null);
        Thread t = new Thread(this);
        t.start();
        JPanel jp = new JPanel() {
            {
                this.setBackground(Color.gray);
            }

            public void paint(Graphics g) {
                super.paint(g);
                g.drawString("普通墙的个数：" + GameFrame.walls.size(), 10, 20);
                g.drawString("金属墙的个数：" + GameFrame.hWalls.size(), 10, 40);
                g.drawString("河流的个数：" + GameFrame.rivers.size(), 10, 60);
                g.drawString("草丛的个数：" + GameFrame.trees.size(), 10, 80);

                int n;
                Wall w;
                for(n = 0; n < GameFrame.walls.size(); ++n) {
                    w = (Wall)GameFrame.walls.get(n);
                    w.draw(g);
                }

                for(n = 0; n < GameFrame.walls.size(); ++n) {
                    w = (Wall)GameFrame.walls.get(n);
                    if (DiyMapFrame.this.drawTank.getRect().intersects(w.getRect())) {
                        DiyMapFrame.this.enter1 = false;
                        DiyMapFrame.this.clear.type(1, w);
                        break;
                    }

                    DiyMapFrame.this.enter1 = true;
                }

                if (!DiyMapFrame.this.enter1 && GameFrame.walls.size() == 0) {
                    DiyMapFrame.this.enter1 = true;
                }

                HardWall hw;
                for(n = 0; n < GameFrame.hWalls.size(); ++n) {
                    hw = (HardWall)GameFrame.hWalls.get(n);
                    hw.draw(g);
                }

                for(n = 0; n < GameFrame.hWalls.size(); ++n) {
                    hw = (HardWall)GameFrame.hWalls.get(n);
                    if (DiyMapFrame.this.drawTank.getRect().intersects(hw.getRect())) {
                        DiyMapFrame.this.enter2 = false;
                        DiyMapFrame.this.clear.type(2, hw);
                        break;
                    }

                    DiyMapFrame.this.enter2 = true;
                }

                if (!DiyMapFrame.this.enter2 && GameFrame.hWalls.size() == 0) {
                    DiyMapFrame.this.enter2 = true;
                }

                River river;
                for(n = 0; n < GameFrame.rivers.size(); ++n) {
                    river = (River)GameFrame.rivers.get(n);
                    river.draw(g);
                }

                for(n = 0; n < GameFrame.rivers.size(); ++n) {
                    river = (River)GameFrame.rivers.get(n);
                    if (DiyMapFrame.this.drawTank.getRect().intersects(river.getRect())) {
                        DiyMapFrame.this.enter3 = false;
                        DiyMapFrame.this.clear.type(3, river);
                        break;
                    }

                    DiyMapFrame.this.enter3 = true;
                }

                if (!DiyMapFrame.this.enter3 && GameFrame.rivers.size() == 0) {
                    DiyMapFrame.this.enter3 = true;
                }

                Tree tree;
                for(n = 0; n < GameFrame.trees.size(); ++n) {
                    tree = (Tree)GameFrame.trees.get(n);
                    tree.draw(g);
                }

                for(n = 0; n < GameFrame.trees.size(); ++n) {
                    tree = (Tree)GameFrame.trees.get(n);
                    if (DiyMapFrame.this.drawTank.getRect().intersects(tree.getRect())) {
                        DiyMapFrame.this.enter4 = false;
                        DiyMapFrame.this.clear.type(4, tree);
                        break;
                    }

                    DiyMapFrame.this.enter4 = true;
                }

                if (!DiyMapFrame.this.enter4 && GameFrame.trees.size() == 0) {
                    DiyMapFrame.this.enter4 = true;
                }

                if (DiyMapFrame.this.drawTank.getRect().intersects(DiyMapFrame.this.home.getRect())) {
                    DiyMapFrame.this.enter5 = false;
                    DiyMapFrame.this.clear.type(5, DiyMapFrame.this.home);
                } else {
                    DiyMapFrame.this.enter5 = true;
                }

                if (DiyMapFrame.this.enter1 && DiyMapFrame.this.enter2 && DiyMapFrame.this.enter3 && DiyMapFrame.this.enter4 && DiyMapFrame.this.enter5) {
                    DiyMapFrame.this.press = true;
                } else {
                    DiyMapFrame.this.press = false;
                }

                DiyMapFrame.this.home.draw(g);
                DiyMapFrame.this.drawTank.draw(g);
            }
        };
        this.add(jp);
    }

    public void run() {
        while(true) {
            try {
                Thread.sleep(20L);
            } catch (Exception var2) {
            }

            this.repaint();
        }
    }

    public static void main(String[] args) {
        new DiyMapFrame();
    }

    public void keyTyped(KeyEvent e) {
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 72 && this.press) {
            GameFrame.walls.add(new Wall(this.drawTank.getX(), this.drawTank.getY()));
            (new Thread(new Music("music/set.wav"))).start();
        }

        if (e.getKeyCode() == 74 && this.press) {
            GameFrame.hWalls.add(new HardWall(this.drawTank.getX(), this.drawTank.getY()));
            (new Thread(new Music("music/set.wav"))).start();
        }

        if (e.getKeyCode() == 75 && this.press) {
            GameFrame.rivers.add(new River(this.drawTank.getX(), this.drawTank.getY()));
            (new Thread(new Music("music/set.wav"))).start();
        }

        if (e.getKeyCode() == 76 && this.press) {
            GameFrame.trees.add(new Tree(this.drawTank.getX(), this.drawTank.getY()));
            (new Thread(new Music("music/set.wav"))).start();
        }

        if (e.getKeyCode() == 71 && this.press) {
            Home.setHomeLocation(this.drawTank.getX(), this.drawTank.getY());
            (new Thread(new Music("music/set.wav"))).start();
        }

        if (e.getKeyCode() == 32) {
            (new Thread(new Music("music/setMove.wav"))).start();
            this.clear.removeTrash();
        }

    }

    public void keyReleased(KeyEvent e) {
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("start")) {
            this.dispose();
            GameFrame.setDifficulty(4);
            GameFrame.hero.setLive(true);
            GameFrame.hero.setLife(100);
            GameFrame.printable = true;
            new GameFrame();
        }

        if (e.getActionCommand().equals("back")) {
            this.dispose();
            Home.setHomeLocation(290, 250);
            new GameFrame();
        }

        if (e.getActionCommand().equals("diy")) {
            JOptionPane.showMessageDialog((Component)null, "G、家，H、普通墙，J、金属墙，K、河流，L、草地，空格清除", "提示", 1);
        }

    }
}

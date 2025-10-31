//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.ImageObserver;
import java.util.List;
import java.util.Random;
import javax.swing.ImageIcon;

public class Tank implements KeyListener {
    private int x;
    private int y;
    private int oldX;
    private int oldY;
    static int SPEED = 6;
    static int NSPEED = 4;
    static int tankColor = 0;
    private int life;
    private boolean live;
    private boolean good;
    private static Random r = new Random();
    private int step;
    boolean bU;
    boolean bD;
    boolean bL;
    boolean bR;
    private Direction direction;
    private Direction kdirection;
    static Image[] tanksImages = null;

    static {
        tanksImages = new Image[]{(new ImageIcon("images/tankU.gif")).getImage(), (new ImageIcon("images/tankD.gif")).getImage(), (new ImageIcon("images/tankL.gif")).getImage(), (new ImageIcon("images/tankR.gif")).getImage(), (new ImageIcon("images/tankLU.gif")).getImage(), (new ImageIcon("images/tankLD.gif")).getImage(), (new ImageIcon("images/tankRU.gif")).getImage(), (new ImageIcon("images/tankRD.gif")).getImage(), (new ImageIcon("images/EtankU.gif")).getImage(), (new ImageIcon("images/EtankD.gif")).getImage(), (new ImageIcon("images/EtankL.gif")).getImage(), (new ImageIcon("images/EtankR.gif")).getImage(), (new ImageIcon("images/E3tankU.gif")).getImage(), (new ImageIcon("images/E3tankD.gif")).getImage(), (new ImageIcon("images/E3tankL.gif")).getImage(), (new ImageIcon("images/E3tankR.gif")).getImage(), (new ImageIcon("images/E1tankU.png")).getImage(), (new ImageIcon("images/E1tankD.png")).getImage(), (new ImageIcon("images/E1tankL.png")).getImage(), (new ImageIcon("images/E1tankR.png")).getImage(), (new ImageIcon("images/E2tankU.png")).getImage(), (new ImageIcon("images/E2tankD.png")).getImage(), (new ImageIcon("images/E2tankL.png")).getImage(), (new ImageIcon("images/E2tankR.png")).getImage()};
    }

    public static void setTankColor(int tankColor1) {
        tankColor = tankColor1;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getX() {
        return this.x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return this.y;
    }

    public void setTankLocation(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public int getLife() {
        return this.life;
    }

    public void setLive(boolean live) {
        this.live = live;
    }

    public boolean isLive() {
        return this.live;
    }

    public void setGood(boolean good) {
        this.good = good;
    }

    public boolean isGood() {
        return this.good;
    }

    public static void setNspeed(int NSPEED1) {
        NSPEED = NSPEED1;
    }

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 35, 35);
    }

    public Tank(int x, int y, boolean good) {
        this.life = 100;
        this.live = true;
        this.bU = false;
        this.bD = false;
        this.bL = false;
        this.bR = false;
        this.direction = Tank.Direction.STOP;
        this.kdirection = Tank.Direction.U;
        this.x = x;
        this.y = y;
        this.good = good;
        this.oldX = x;
        this.oldY = y;
    }

    public Tank(int x, int y, boolean good, Direction direction) {
        this(x, y, good);
        this.direction = direction;
    }

    public void draw(Graphics g) {
        if (this.live && this.good) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[0], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[1], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[2], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[3], this.x, this.y, (ImageObserver)null);
                    break;
                case LU:
                    g.drawImage(tanksImages[4], this.x, this.y, (ImageObserver)null);
                    break;
                case LD:
                    g.drawImage(tanksImages[5], this.x, this.y, (ImageObserver)null);
                    break;
                case RU:
                    g.drawImage(tanksImages[6], this.x, this.y, (ImageObserver)null);
                    break;
                case RD:
                    g.drawImage(tanksImages[7], this.x, this.y, (ImageObserver)null);
            }
        } else if (this.live && !this.good && tankColor == 0) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[8], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[9], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[10], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[11], this.x, this.y, (ImageObserver)null);
            }
        } else if (this.live && !this.good && tankColor == 1) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[16], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[17], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[18], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[19], this.x, this.y, (ImageObserver)null);
            }
        } else if (this.live && !this.good && tankColor == 2) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[20], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[21], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[22], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[23], this.x, this.y, (ImageObserver)null);
            }
        } else if (this.live && !this.good && tankColor == 3) {
            switch (this.kdirection) {
                case U:
                    g.drawImage(tanksImages[12], this.x, this.y, (ImageObserver)null);
                    break;
                case D:
                    g.drawImage(tanksImages[13], this.x, this.y, (ImageObserver)null);
                    break;
                case L:
                    g.drawImage(tanksImages[14], this.x, this.y, (ImageObserver)null);
                    break;
                case R:
                    g.drawImage(tanksImages[15], this.x, this.y, (ImageObserver)null);
            }
        }

        this.move();
    }

    void move() {
        this.oldX = this.x;
        this.oldY = this.y;
        if (!this.good) {
            SPEED = NSPEED;
        } else {
            SPEED = 3;
        }

        switch (this.direction) {
            case U:
                this.y -= SPEED;
                break;
            case D:
                this.y += SPEED;
                break;
            case L:
                this.x -= SPEED;
                break;
            case R:
                this.x += SPEED;
                break;
            case LU:
                this.x -= SPEED;
                this.y -= SPEED;
                break;
            case LD:
                this.x -= SPEED;
                this.y += SPEED;
                break;
            case RU:
                this.x += SPEED;
                this.y -= SPEED;
                break;
            case RD:
                this.x += SPEED;
                this.y += SPEED;
            case STOP:
        }

        if (this.direction != Tank.Direction.STOP) {
            this.kdirection = this.direction;
        }

        if (this.x < 0) {
            this.x = 0;
        }

        if (this.y < 0) {
            this.y = 0;
        }

        if (this.x > 1450) {
            this.x = 1450;
        }

        if (this.y > 700) {
            this.y = 700;
        }

        if (!this.good) {
            Direction[] directons = Tank.Direction.values();
            if (this.step == 0) {
                this.step = r.nextInt(20) + 20;
                int rn = r.nextInt(4);
                this.direction = directons[rn];
            }

            --this.step;
            if (r.nextInt(40) > 36) {
                this.fire();
            }
        }

    }

    public Missile fire() {
        int x = this.x + 15;
        int y = this.y + 15;
        Missile m = new Missile(x, y, this.good, this.kdirection);
        GameFrame.missiles.add(m);
        return m;
    }

    public void locateDirection() {
        if (this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = Tank.Direction.L;
        } else if (this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = Tank.Direction.LU;
        } else if (!this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = Tank.Direction.U;
        } else if (!this.bL && this.bU && this.bR && !this.bD) {
            this.direction = Tank.Direction.RU;
        } else if (!this.bL && !this.bU && this.bR && !this.bD) {
            this.direction = Tank.Direction.R;
        } else if (!this.bL && !this.bU && this.bR && this.bD) {
            this.direction = Tank.Direction.RD;
        } else if (!this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = Tank.Direction.D;
        } else if (this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = Tank.Direction.LD;
        } else if (!this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = Tank.Direction.STOP;
        }

    }

    private void changToOldDirection() {
        this.x = this.oldX;
        this.y = this.oldY;
    }

    public boolean collideWall(Wall w) {
        if (this.live && this.getRect().intersects(w.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public boolean collideWithHome(Home home) {
        if (this.live && this.getRect().intersects(home.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public boolean collideHardWall(HardWall hw) {
        if (this.live && this.getRect().intersects(hw.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public boolean collideRiver(River river) {
        if (this.live && this.getRect().intersects(river.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public boolean collideWithTanks(List<Tank> tanks) {
        for(int i = 0; i < tanks.size(); ++i) {
            Tank t = (Tank)tanks.get(i);
            if (this != t && this.live && t.isLive() && this.getRect().intersects(t.getRect())) {
                this.changToOldDirection();
                t.changToOldDirection();
                return true;
            }
        }

        return false;
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case 65:
                this.bL = true;
                break;
            case 68:
                this.bR = true;
                break;
            case 74:
                this.fire();
                (new Thread(new Music("music/fire.wav"))).start();
                break;
            case 82:
                if (this.live) {
                    this.setLife(100);
                }
                break;
            case 83:
                this.bD = true;
                break;
            case 87:
                this.bU = true;
        }

        this.locateDirection();
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case 65:
                this.bL = false;
                break;
            case 68:
                this.bR = false;
                break;
            case 83:
                this.bD = false;
                break;
            case 87:
                this.bU = false;
        }

        this.locateDirection();
    }

    public void keyTyped(KeyEvent e) {
    }

    static enum Direction {
        U,
        D,
        L,
        R,
        LU,
        LD,
        RU,
        RD,
        STOP;

        private Direction() {
        }
    }
}

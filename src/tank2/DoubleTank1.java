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
import java.util.Random;
import javax.swing.ImageIcon;

public class DoubleTank1 implements KeyListener {
    private int x;
    private int y;
    private int oldX;
    private int oldY;
    static int SPEED = 4;
    private int life;
    private boolean live;
    boolean bU;
    boolean bD;
    boolean bL;
    boolean bR;
    private Direction direction;
    private Direction kdirection;
    static Image[] tanksImages = null;

    static {
        tanksImages = new Image[]{(new ImageIcon("images/tankU.gif")).getImage(), (new ImageIcon("images/tankD.gif")).getImage(), (new ImageIcon("images/tankL.gif")).getImage(), (new ImageIcon("images/tankR.gif")).getImage(), (new ImageIcon("images/tankLU.gif")).getImage(), (new ImageIcon("images/tankLD.gif")).getImage(), (new ImageIcon("images/tankRU.gif")).getImage(), (new ImageIcon("images/tankRD.gif")).getImage()};
    }

    private boolean moving;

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

    public Rectangle getRect() {
        return new Rectangle(this.x, this.y, 40, 40);
    }

    public DoubleTank1(int x, int y) {
        this.life = 200;
        this.live = true;
        this.bU = false;
        this.bD = false;
        this.bL = false;
        this.bR = false;
        this.direction = DoubleTank1.Direction.STOP;
        this.kdirection = DoubleTank1.Direction.U;
        this.x = x;
        this.y = y;
        this.oldX = x;
        this.oldY = y;
    }

    public DoubleTank1(int x, int y, Direction direction) {
        this(x, y);
        this.direction = direction;
    }

    public void draw(Graphics g) {
        if (this.live) {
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
        }

        this.move();
    }

    void move() {
        this.oldX = this.x;
        this.oldY = this.y;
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

        if (this.direction != DoubleTank1.Direction.STOP) {
            this.kdirection = this.direction;
        }

        if (this.x < 0) {
            this.x = 0;
        }

        if (this.y < 0) {
            this.y = 0;
        }

        if (this.x > 757) {
            this.x = 757;
        }

        if (this.y > 510) {
            this.y = 510;
        }

    }

    public DoubleMissile1 fire() {
        int x = this.x + 15;
        int y = this.y + 15;
        // 传递当前坦克作为 owner
        DoubleMissile1 m1 = new DoubleMissile1(x, y, this.kdirection, this);
        DoubleFrame.missiles1.add(m1);
        return m1;
    }


    public void locateDirection() {
        if (this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.L;
        } else if (this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.LU;
        } else if (!this.bL && this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.U;
        } else if (!this.bL && this.bU && this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.RU;
        } else if (!this.bL && !this.bU && this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.R;
        } else if (!this.bL && !this.bU && this.bR && this.bD) {
            this.direction = DoubleTank1.Direction.RD;
        } else if (!this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = DoubleTank1.Direction.D;
        } else if (this.bL && !this.bU && !this.bR && this.bD) {
            this.direction = DoubleTank1.Direction.LD;
        } else if (!this.bL && !this.bU && !this.bR && !this.bD) {
            this.direction = DoubleTank1.Direction.STOP;
        }

    }

    private void changToOldDirection() {
        this.x = this.oldX;
        this.y = this.oldY;
    }

    public boolean collideWithTanks(DoubleTank2 dt2) {
        if (this.live && dt2.isLive() && this.getRect().intersects(dt2.getRect())) {
            this.changToOldDirection();
            return true;
        } else {
            return false;
        }
    }

    public boolean eat(Arm arm) {
        if (this.live && this.getRect().intersects(arm.getRect())) {
            if (this.life <= 100) {
                this.life += 50;
            } else {
                this.life = 200;
            }

            (new Thread(new Music("music/eat.wav"))).start();
            DoubleMissile1.setFit(40);
            Random r = new Random();
            Arm.setArmSeat(r.nextInt(300) + 200, r.nextInt(300) + 200);
            return true;
        } else {
            return false;
        }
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
                if (!this.live) {
                    return;
                }

                this.fire();
                (new Thread(new Music("music/fire.wav"))).start();
            case 82:
            default:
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

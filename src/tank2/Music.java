//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.applet.AudioClip;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Music implements Runnable {
    public static final String PLAY_FIRE = "music/fire.wav";
    public static final String PLAY_EAT = "music/eat.wav";
    public static final String PLAY_CHOOSE = "music/choose.wav";
    public static final String PLAY_EXPLODE = "music/explode.wav";
    public static final String PLAY_HIT = "music/hit.wav";
    public static final String PLAY_BACKMUSIC = "music/xyz.wav";
    public static final String PLAY_WIN = "music/win.wav";
    public static final String PLAY_LOSE = "music/lose.wav";
    public static final String PLAY_SET = "music/set.wav";
    public static final String PLAY_SETMOVE = "music/setMove.wav";
    private static Clip clip;
    private static File f = new File("music/xyz.wav");
    private static URL url1;
    private static AudioClip aau;
    private String url;

    public Music(String url) {
        this.url = url;
    }

    public static void openSound() {
        System.out.println("播放背景音乐");

        try {
            url1 = f.toURI().toURL();
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(url1);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.loop(-1);
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException var1) {
            var1.printStackTrace();
        }

    }

    public static void closeSound() {
        System.out.println("停止背景音乐");
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }

    }

    public void run() {
        if (this.url.equals("music/xyz.wav")) {
            openSound();
        } else {
            File soundFile = new File(this.url);

            try {
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundFile);
                AudioFormat format = audioInputStream.getFormat();
                DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
                SourceDataLine auline = (SourceDataLine)AudioSystem.getLine(info);
                auline.open(format);
                auline.start();
                int nBytesRead = 0;
                byte[] abData = new byte[1024];

                while(nBytesRead != -1) {
                    nBytesRead = audioInputStream.read(abData, 0, abData.length);
                    if (nBytesRead >= 0) {
                        auline.write(abData, 0, nBytesRead);
                    }
                }

                auline.drain();
                auline.close();
                audioInputStream.close();
            } catch (IOException | LineUnavailableException | UnsupportedAudioFileException var8) {
                var8.printStackTrace();
            }
        }

    }
}

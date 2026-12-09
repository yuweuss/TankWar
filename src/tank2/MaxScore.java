//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;

public class MaxScore {
    static String maxString;
    static String fileName = "txt/maxScore.txt";
    static File file;
    static String difficulty;

    static {
        file = new File(fileName);
        difficulty = "体验模式";
    }

    public MaxScore() {
    }

    public static void setdifficultyName(String name) {
        difficulty = name;
    }

    public static String readTxt() {
        BufferedReader reader = null;

        try {
            if (!file.exists()) {
                file.createNewFile();
                write((String)null, 0);
            }

            reader = new BufferedReader(new FileReader(file));

            for(String temp = null; (temp = reader.readLine()) != null; maxString = temp) {
            }

            reader.close();
        } catch (IOException var10) {
            var10.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException var9) {
                }
            }

        }

        return maxString;
    }

    public static void write(String username, int score) {
        String scoreString = StartFrame.getUserName() + ":" + score;

        try {
            PrintStream ps = new PrintStream(new FileOutputStream(file));
            ps.println("此文档为坦克大战游戏生成，可以删除，但还会生成");
            ps.append(scoreString + "\n");
            ps.close();
        } catch (FileNotFoundException var4) {
            var4.printStackTrace();
        }

    }
}

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ScoreFrame extends JFrame {
    JPanel jpNorth = new JPanel();
    JLabel jl = new JLabel("玩家历史成绩");
    static JTextArea jta = new JTextArea(11, 34);
    JScrollPane jspCenter;

    public ScoreFrame() throws IOException {
        this.jspCenter = new JScrollPane(jta);
        this.setLayout(new BorderLayout());
        this.jpNorth.add(this.jl);
        this.jl.setFont(new Font("微软雅黑", 1, 20));
        this.jpNorth.setLayout(new FlowLayout());
        jta.setEditable(false);
        this.add(this.jpNorth, "North");
        this.add(this.jspCenter, "Center");
        FileReader fReader = new FileReader("txt/score.txt");
        BufferedReader bReader = new BufferedReader(fReader);
        ArrayList<String> scoreList = new ArrayList();

        String string;
        while((string = bReader.readLine()) != null) {
            scoreList.add(string);
        }

        for(int i = 0; i < scoreList.size(); ++i) {
            jta.append((String)scoreList.get(i) + "\n");
        }

        this.setSize(450, 300);
        this.setVisible(true);
        this.setResizable(false);
        this.setTitle("历史记录");
        this.setLocationRelativeTo((Component)null);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                ScoreFrame.this.setVisible(false);
                ScoreFrame.jta.setText("");
            }
        });
    }

    public static void main(String[] args) throws IOException {
        new ScoreFrame();
    }
}

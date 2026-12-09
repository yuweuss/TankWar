package mytest;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class RLview extends JPanel {
    JTabbedPane p;

    RegisterView reg;
    LoginView log;

    public RLview() {
        this.reg = new RegisterView();
        this.log = new LoginView();

        setLayout(new BorderLayout());

        this.p = new JTabbedPane();
        // 给标签页添加标题
        this.p.addTab("注册", this.reg);
        this.p.addTab("登录", this.log);

        add(this.p, BorderLayout.CENTER);
    }
}

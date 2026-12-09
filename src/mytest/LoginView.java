package mytest;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class LoginView extends JPanel implements ActionListener {
    private ImageIcon backgroundImage;

    Login login = new Login();

    JTextField id = new JTextField(15);
    JPasswordField pass = new JPasswordField(15);
    JButton log = new JButton("登录");
    JButton esc = new JButton("退出");

    boolean success;

    public LoginView() {
        // 背景图
        this.backgroundImage = new ImageIcon("images/back1.jpg");
        setOpaque(false);

        Font boldFont = new Font("SansSerif", Font.BOLD, 15);
        Color brownColor = new Color(139, 69, 19);

        // 设置字体
        this.id.setFont(boldFont);
        this.id.setForeground(brownColor);
        this.pass.setFont(boldFont);
        this.pass.setForeground(brownColor);
        this.log.setFont(boldFont);
        this.log.setForeground(brownColor);
        this.esc.setFont(boldFont);
        this.esc.setForeground(brownColor);

        // 使用 GridBagLayout 优化布局
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(5, 10, 5, 10); // 间距

        // 账号
        JLabel accountLabel = new JLabel("账号：");
        accountLabel.setFont(boldFont);
        accountLabel.setForeground(brownColor);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(accountLabel, gbc);
        gbc.gridx = 1;
        add(this.id, gbc);

        // 密码
        JLabel passwordLabel = new JLabel("密码：");
        passwordLabel.setFont(boldFont);
        passwordLabel.setForeground(brownColor);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(passwordLabel, gbc);
        gbc.gridx = 1;
        add(this.pass, gbc);

        // 按钮
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(this.log, gbc);
        gbc.gridx = 1;
        add(this.esc, gbc);

        // 添加事件
        this.log.addActionListener(this);
        this.esc.addActionListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(this.backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

    public boolean isSuccess() {
        return this.success;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.esc)
            System.exit(0);

        if (e.getSource() == this.log) {
            this.login.setID(this.id.getText());
            char[] pw = this.pass.getPassword();
            this.login.setPassword(new String(pw));
            HandleLog hl = new HandleLog();
            this.login = hl.queryVerify(this.login);
            this.success = this.login.getSuccess();
        }

        if (this.success) {
            Window window = SwingUtilities.getWindowAncestor(this);
            window.dispose();
        }
    }
}

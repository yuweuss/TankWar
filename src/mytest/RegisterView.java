package mytest;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.*;

public class RegisterView extends JPanel implements ActionListener, ItemListener {
    private ImageIcon backgroundImage;

    private Register register;

    private JTextField idField;
    private JPasswordField password1Field;
    private JPasswordField password2Field;
    private JComboBox<String> sexBox;
    private JButton regButton;
    private JButton escButton;

    public RegisterView() {
        // 背景图
        this.backgroundImage = new ImageIcon("images/R.jpg");
        setOpaque(false);

        this.register = new Register();

        // 字体和颜色
        Font boldFont = new Font("SansSerif", Font.BOLD, 15);
        Color brownColor = new Color(139, 69, 19);

        // 使用 GridBagLayout
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(5, 10, 5, 10);

        // 账号
        JLabel accountLabel = new JLabel("账号：");
        accountLabel.setFont(boldFont);
        accountLabel.setForeground(brownColor);
        this.idField = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(accountLabel, gbc);
        gbc.gridx = 1;
        add(this.idField, gbc);

        // 密码
        JLabel password1Label = new JLabel("密码：");
        password1Label.setFont(boldFont);
        password1Label.setForeground(brownColor);
        this.password1Field = new JPasswordField(15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(password1Label, gbc);
        gbc.gridx = 1;
        add(this.password1Field, gbc);

        // 确认密码
        JLabel password2Label = new JLabel("确认密码：");
        password2Label.setFont(boldFont);
        password2Label.setForeground(brownColor);
        this.password2Field = new JPasswordField(15);
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(password2Label, gbc);
        gbc.gridx = 1;
        add(this.password2Field, gbc);

        // 注册与退出按钮
        this.regButton = new JButton("注册");
        this.escButton = new JButton("退出");
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(this.regButton, gbc);
        gbc.gridx = 1;
        add(this.escButton, gbc);

        this.regButton.addActionListener(this);
        this.escButton.addActionListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(this.backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.escButton) {
            System.exit(0);
        }

        if (e.getSource() == this.regButton) {
            String pass1 = new String(this.password1Field.getPassword());
            String pass2 = new String(this.password2Field.getPassword());

            if (pass1.equals(pass2)) {
                this.register.setID(this.idField.getText());
                this.register.setPassword(pass1);

                HandleReg hr = new HandleReg();
                boolean success = hr.writeReg(this.register);

                if (success) {
                    JOptionPane.showMessageDialog(this, "注册成功！", "提示", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "两次输入的密码不一致！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        // 性别选择保持原逻辑，无额外功能
    }
}

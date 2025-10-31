package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class HandleLog {
    Connection con;
    PreparedStatement pre;
    ResultSet rs;

    public HandleLog() {
        try {
            // 加载 MySQL 驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println("加载数据库驱动失败：" + e.toString());
        }

        String url = "jdbc:mysql://localhost:3306/demo?useSSL=true&characterEncoding=utf-8&serverTimezone=UTC";

        try {
            // 建立数据库连接
            this.con = DriverManager.getConnection(url, "root", "083912abc");
        } catch (Exception e) {
            System.out.println("数据库连接失败：" + e.toString());
        }
    }

    public Login queryVerify(Login logins) {
        String id = logins.getID();
        String pw = logins.getPassword();
        String sqlStr = "select userid,password from user where userid = ? and password = ?";
        try {
            this.pre = this.con.prepareStatement(sqlStr);
            this.pre.setString(1, id);
            this.pre.setString(2, pw);
            this.rs = this.pre.executeQuery();

            if (this.rs.next()) {
                logins.setSuccess(true);
                JOptionPane.showMessageDialog(null, "登录成功！");
            } else {
                logins.setSuccess(false);
                JOptionPane.showMessageDialog(null, "账号或密码错误！");
            }
        } catch (Exception e) {
            System.out.println("查询出错：" + e.toString());
        }
        return logins;
    }
}

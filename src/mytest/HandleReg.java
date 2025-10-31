package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class HandleReg {
    Connection con;
    PreparedStatement preSql;

    public HandleReg() {
        try {
            // 加载数据库驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception exception) {
            System.out.println("加载数据库驱动失败：" + exception.toString());
        }

        String url = "jdbc:mysql://localhost:3306/demo?useSSL=true&characterEncoding=utf-8&serverTimezone=UTC";

        try {
            // 连接数据库
            this.con = DriverManager.getConnection(url, "root", "083912abc");
        } catch (SQLException e) {
            System.out.println("数据库连接失败：" + e.toString());
        }
    }

    public boolean writeReg(Register register) {
        String id = register.getID();
        String password = register.getPassword();

        // 检查账号是否为空
        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "账号不能为空！");
            return false;
        }

        String sqlStr = "INSERT INTO user (userid, password) VALUES (?, ?)";
        int ok = 0;

        try {
            this.preSql = this.con.prepareStatement(sqlStr);
            this.preSql.setString(1, id);
            this.preSql.setString(2, password);
            ok = this.preSql.executeUpdate();
            this.con.close();
        } catch (SQLException e) {
            System.out.println("SQL执行错误：" + e.toString());
            JOptionPane.showMessageDialog(null, "注册失败，账号可能已存在！");
            return false; // SQL异常返回false
        } catch (Exception e) {
            System.out.println("其他错误：" + e.toString());
            return false; // 其他异常返回false
        }

        if (ok != 0) {
            JOptionPane.showMessageDialog(null, "注册成功！");
            return true; // 成功返回true
        }

        return false; // 默认返回false
    }
}

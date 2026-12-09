# 🎮 TankWar · Java 经典坦克大战桌面版

<p align="left">
  <img src="https://img.shields.io/badge/Java-8%2B-ED8B00?logo=openjdk&logoColor=white" alt="Java 8+">
  <img src="https://img.shields.io/badge/GUI-Java%20Swing%20%2F%20AWT-007396" alt="Java Swing">
  <img src="https://img.shields.io/badge/Database-MySQL%208.0-4479A1?logo=mysql&logoColor=white" alt="MySQL 8.0">
  <img src="https://img.shields.io/badge/License-MIT-green.svg" alt="MIT License">
</p>

基于 **Java Swing / AWT 多线程** 与 **MySQL 8.0 (JDBC)** 开发的桌面版《坦克大战》游戏。内置**单人多关卡闯关**、**本地双人同屏对战 (PvP)**、**可视化 DIY 自定义地图编辑器**、**玩家积分排行榜**以及可选的 **MySQL 账号注册/登录/改密模块**。

---

## ✨ 核心特性

- **🕹️ 双游戏模式**：支持单人守卫基地闯关模式与双人同屏本地对战模式。
- **🗺️ DIY 地图编辑器**：可视化自由摆放基地、普通砖墙、金属钢墙、河流与草丛地形，一键进入自定义战场。
- **🧱 丰富战场元素**：包含可摧毁砖墙 (`Wall`)、不可摧毁钢墙 (`HardWall`)、阻挡通行的河流 (`River`)、隐蔽草丛 (`Tree`)、基地 (`Home`) 及回血道具 (`Arm`)。
- **🔊 多线程音效与动画**：开场跑动坦克动画、菜单选择音效、开火与爆炸粒子帧动画 (`Explode`)。
- **🏆 战绩排行榜**：自动记录玩家最高得分与历史战绩（持久化至 `txt/score.txt` 与 `txt/maxScore.txt`）。
- **🔐 用户账号系统**：基于 JDBC + `PreparedStatement` 参数化查询实现用户注册、登录校验与密码修改。

---

## ⌨️ 键位操作说明

### 1. 启动主界面
| 按键 / 操作 | 功能说明 |
| :--- | :--- |
| `W` / `S` 或鼠标悬停 | 上下切换「单人游戏」与「双人对战」 |
| `Enter` 或鼠标左键 | 确认进入所选游戏模式 |

### 2. 战斗控制
| 模式 / 角色 | 移动控制 | 开火射击 | 特殊快捷键 |
| :--- | :--- | :--- | :--- |
| **单人模式 / 双人 P1** | `W` `A` `S` `D` | `J` | `R`：单人模式下生命值回满 |
| **双人对战 P2** | `↑` `↓` `←` `→` 方向键 | `P` | — |

### 3. DIY 自定义地图编辑器
| 按键 | 功能说明 |
| :--- | :--- |
| `W` `A` `S` `D` | 移动地图画笔坦克位置 |
| `G` | 设置基地（家）位置 |
| `H` | 放置普通砖墙 |
| `J` | 放置金属钢墙 |
| `K` | 放置河流地形 |
| `L` | 放置草丛地形 |
| `Space`（空格） | 清除当前重叠地块 |
| `F1` / `F2` | `F1` 开始自定义地图游戏 / `F2` 返回默认游戏 |

---

## 📂 项目结构

```text
TankWar/
├── images/                         # 坦克、炮弹、爆炸帧、地形与界面贴图资源
├── lib/
│   └── mysql-connector-java-8.0.22 .jar
├── music/                          # BGM、菜单、开火、爆炸、地图编辑音效 (.wav)
├── sql/
│   └── init.sql                    # MySQL 数据库与 user 表初始化脚本
├── src/
│   ├── tank2/                      # 游戏核心引擎与界面
│   │   ├── StartFrame.java         # 启动主菜单界面（程序主入口）
│   │   ├── GameFrame.java          # 单人闯关主窗口与渲染循环
│   │   ├── DoubleFrame.java        # 本地双人对战窗口
│   │   ├── DiyMapFrame.java        # DIY 自定义地图编辑器
│   │   ├── ScoreFrame.java         # 历史分数与排行榜窗口
│   │   ├── Tank.java               # 单人玩家与 AI 敌方坦克逻辑
│   │   ├── DoubleTank1.java        # 双人模式 P1 坦克控制
│   │   ├── DoubleTank2.java        # 双人模式 P2 坦克控制
│   │   ├── Missile.java            # 炮弹轨迹与碰撞检测
│   │   ├── Explode.java            # 爆炸帧动画渲染
│   │   ├── Map.java                # 关卡地图布局配置
│   │   ├── Music.java              # 音频播放线程封装
│   │   └── Wall / HardWall / River / Tree / Home / Arm / MaxScore / Clear.java
│   └── mytest/                     # MySQL 用户认证模块（注册 / 登录 / 修改密码）
│       ├── RegAndLog.java          # 登录注册 Swing 面板
│       ├── HandleLog.java          # 登录验证 JDBC 处理
│       ├── HandleReg.java          # 账号注册 JDBC 处理
│       └── HandleChange.java       # 修改密码 JDBC 处理
├── txt/                            # 本地排行榜与最高分记录文件
├── tank_test.jar                   # 可直接运行的游戏打包 JAR
├── LICENSE                         # MIT 开源许可证
└── README.md
```

---

## 🚀 快速开始

### 1. 初始化数据库（可选，用于登录/注册窗口）

如果需要使用启动时附带的 MySQL 账号注册/登录功能，请先在本地 MySQL 8.0+ 中执行初始化脚本：

```bash
mysql -u root -p < sql/init.sql
```

项目通过环境变量读取数据库连接信息（未设置时自动回退至本地默认开发配置）：

| 环境变量 | 默认值 | 说明 |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:mysql://localhost:3306/demo?useSSL=false&characterEncoding=utf-8&serverTimezone=UTC&allowPublicKeyRetrieval=true` | MySQL JDBC 连接串 |
| `DB_USER` | `root` | 数据库用户名 |
| `DB_PASSWORD` | `123456` | 数据库密码 |

> **提示**：由于游戏贴图与音频通过相对路径（`images/`、`music/`、`txt/`）加载，运行时请确保**工作目录（Working Directory）为项目根目录 `TankWar/`**。

### 2. 方式一：直接运行预编译 JAR

在项目根目录下打开终端执行：

```bash
java -jar tank_test.jar
```

### 3. 方式二：通过 IntelliJ IDEA / 命令行编译运行

1. 使用 **IntelliJ IDEA** 打开 `TankWar` 目录，将 `src` 标记为 **Sources Root**，并将 `lib/` 下的 MySQL Connector JAR 添加至模块依赖（Libraries）。
2. 确保运行配置中的 **Working directory** 为项目根目录。
3. 运行主类 `tank2.StartFrame`。

或使用命令行编译运行（Windows PowerShell）：

```powershell
mkdir out -Force
javac -encoding UTF-8 -cp "lib/*" -d out src/mytest/*.java src/tank2/*.java
java -cp "out;lib/*" tank2.StartFrame
```

---

## 📄 开源协议

本项目基于 [MIT License](./LICENSE) 开源，Copyright (c) 2026 Mr.Rong。

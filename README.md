# my-java-journey

祝遵燕的 Java 学习记录 · 2026-12-25 起 · 目标：2027 春招 Java 后端 / 全栈

每天跟着教程和培训班写的代码、做过的力扣题，都放在这里。

## 现在仓库里有什么

**第 1 天（2026-12-25）· 数组 + 流程控制，写在 IDEA 工程 `ArrayOperations` 里**

| 文件 | 内容 |
|---|---|
| `ArrayOperations/src/ArrayTraverse.java` | 遍历数组、倒序打印 |
| `ArrayOperations/src/ArraySorting.java` | `Arrays.sort` / 冒泡排序练习 |
| `ArrayOperations/src/MultiArray.java` | 二维数组、算学生平均分 |
| `ArrayOperations/src/CommendLineArgument.java` | 命令行参数 |
| `ArrayOperations/src/DebugTest.java` | 断点调试：嵌套循环 |
| `ArrayOperations/src/Main.java` | IDEA 新建工程自带的模板 |
| `ArrayOperations/src/Solution.java` | 力扣 1. 两数之和（HashMap 一次遍历） |

**力扣（`leetcode/`）**

| 文件 | 内容 |
|---|---|
| `leetcode/0001-two-sum/Solution.java` | 1. 两数之和 · 哈希表，一次遍历 O(n) |
| `leetcode/0009-palindrome-number/Solution.java` | 9. 回文数 · 转字符串，首尾双指针比到中间 O(log x) |

## 目录怎么放

```
my-java-journey/
├── ArrayOperations/        # IDEA 工程（第 1 周的代码都在这里）
│   └── src/
├── 项目/                   # 第 1 周起：控制台版学生成绩管理 等
└── leetcode/               # 力扣提交过的题，一题一个文件夹
    ├── 0001-two-sum/
    │   └── Solution.java
    └── 0009-palindrome-number/
        └── Solution.java
```

## 进度

| 周 | 日期 | 廖雪峰教程 | 力扣 | 项目 |
|---|---|---|---|---|
| 第 1 周 | 12/25–12/31 | 2.5 数组 · 3.1 面向对象 · 3.2 核心类 | 14 题 | 学生成绩管理（控制台） |
| 第 2 周 | 1/1–1/7 | 异常 · 泛型 · 集合 | 21 题 | 学生成绩管理（收尾，上 GitHub） |
| 第 3 周 | 1/8–1/14 | IO · 多线程 | 21 题 | — |
| 第 4 周 | 1/15–1/21 | JDBC · 函数式 · Web 基础 | 21 题 | 学生成绩管理（MySQL 版） |
| 第 5 周 | 1/22–1/28 | Spring · Spring Boot | 21 题 | 全栈项目立项 |
| 第 6 周 | 1/29–2/4 | 部署 · JVM 基础 | 21 题 | 全栈项目部署上线 + README |

（刷题总数到 2/4 约 120 题；数字按第 1 周 14 题、之后每周 21 题排的）

## 怎么跑

需要 JDK 17 或更高版本。单个文件：

```bash
cd ArrayOperations/src
javac ArrayTraverse.java
java ArrayTraverse
```

或用 IDEA 打开 `ArrayOperations` 直接点 Run。

## 说明

- 这里的代码是学习过程，不是最终水平——写得不好也照提交，能看出每天的进步比好看更重要。
- 力扣的题，题号 + 英文名做文件夹名（如 `0001-two-sum`），方便面试时直接被翻到。
- 每天的动作：`git add -A` → `git commit -m "dayXX：……"` → `git push`。

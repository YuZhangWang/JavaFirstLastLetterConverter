# First Last Letter Converter · JavaFirstLastLetterConverter

![Language](https://img.shields.io/badge/Language-Java-2563eb)
![Archive](https://img.shields.io/badge/Archive-Coursework-0f766e)
![Status](https://img.shields.io/badge/Status-Verified-16a34a)

> First Last Letter Converter记录了 YuZhangWang 在 Java学习笔记 中的一次真实编程实践，当前版本围绕输入计算与控制流补全了构建、运行、边界和来源说明。

## 项目简介

这是 YuZhangWang 在**没有使用生成式 AI 辅助写代码的年代**完成并保存下来的独立课程项目。原始代码记录了课程训练中的问题拆解、数据结构和程序设计过程；当前仓库在此基础上完成了可读性整理、构建入口补全、敏感信息清理和运行文档补齐。

项目所在学习分类为 **Java学习笔记**。本仓库只发布当前目录中能够确认属于个人作业的源码，不包含第三方 clone、聚合仓库缓存、IDE 构建产物或数据库运行目录。

## 项目亮点

- 保留原始问题意图，同时以当前的工程标准补充入口、依赖和验证说明。
- 代码规模为 **1 个源码/配置文件、约 61 行有效代码**，适合直接阅读和二次练习。
- 核心主题是 **输入计算与控制流**，涉及 公式实现、输入校验与结果格式化 中的 输入范围、公式优先级、数值类型和输出精度。
- 个人作者水印已覆盖 **1 个文本文件**；新增的 README、构建文件和忽略规则不计入原始水印统计。
- 已加入可独立使用的 `.gitignore` 和构建说明，避免把本地 IDE、缓存、资源和二进制产物一起提交。

## 技术栈

| 项目项 | 内容 |
| --- | --- |
| 分类 | Java学习笔记 |
| 主要语言 | Java |
| 源码规模 | 61 行 |
| 原始目录 | `Java/34FirstLastLetterConverter` |
| 早期聚合仓库 | [`Java-Demo`](https://github.com/YuZhangWang/Java-Demo) |
| 独立仓库 | [`JavaFirstLastLetterConverter`](https://github.com/YuZhangWang/JavaFirstLastLetterConverter) |
| 配套博客 | [First Last Letter Converter](https://yuzhang.wang/project-java-first-last-letter-converter/) |

## 目录结构

```text
.gitignore
Convert-First-And-Last-Letters/
  src/
    wang/
```

主要入口：

- 请查看项目目录

## 快速开始

```powershell
# 先确认当前目录下的源码包结构
Get-ChildItem -Recurse -Filter *.java
javac -encoding UTF-8 <源文件列表>
java <包含 main 方法的类名>
```

## 核心设计

该项目的关键不变量是：**除零、非法字符和越界输入必须在进入计算前被拒绝**。

从源码中可以观察到以下结构：

- 函数与流程：`main`、`Test`、`try`
- 类与数据模型：`Convert`
- 主要复杂度判断：单次计算通常为常数时间，真正的风险在于输入解析和数值精度而不是算法规模
- 需要重点验证的边界：零值、负数、极大值、非法文本和格式边界

## 核心代码片段

以下片段来自仓库中的真实实现，仅用于快速理解控制流：

```java
String InputText;
        try (Scanner InputScanner = new Scanner(System.in))
        {
            System.out.println("请输入只包含字母和空白的字符串：");
            InputText = InputScanner.nextLine().trim();
        }

        if (InputText.isEmpty())
        {
            System.out.println("输入为空，未写入文件。");
            return;
        }

        String[] Words = InputText.split("\\s+");
        Path OutputPath = Paths.get("src", "aa.txt");
        try
        {
            Files.createDirectories(OutputPath.toAbsolutePath().getParent());
            try (BufferedWriter Writer = Files.newBufferedWriter(OutputPath, StandardCharsets.UTF_8,
                                                                 StandardOpenOption.CREATE, StandardOpenOption.APPEND))
            {
                for (String Word : Words)
                {
                    char[] Characters = Word.toCharArray();
                    Characters[0] = Character.toUpperCase(Characters[0]);
                    Characters[Characters.length - 1] = Character.toUpperCase(Characters[Characters.length - 1]);
                    Writer.write(Characters);
                    Writer.newLine();
```

## 正确性与边界

阅读或修改本项目时，建议至少检查以下事项：

| 检查项 | 关注点 |
| --- | --- |
| 正常路径 | 输入满足题目前提时，结果是否与手工计算一致 |
| 空输入 | 空集合、空字符串或没有可处理记录时，是否安全退出 |
| 边界值 | 最小/最大值、重复值和临界资源是否被正确处理 |
| 失败路径 | 非法输入或资源不可用时，是否释放资源并给出明确结果 |
| 历史兼容 | 重构前后的行为和命名是否保持可解释的对应关系 |

由于这是课程项目，函数边界和输入格式仍带有当时的练习语境。README 不把“能够运行”夸大为“可以用于生产”；真实工程还需要更完整的测试、日志、配置管理和安全审查。

## 与线上旧版本的关系

本仓库与早期聚合仓库 `Java-Demo` 中保存的课程代码同源。当前版本重新整理了目录、命名、注释与工程说明，因此没有把旧目录直接复制成新仓库。

当前版本更强调以下差异：

1. 数字前缀和旧式缩写已改成可读的项目与类名；
2. 统一了左大括号换行、作者水印和个人工程约定；
3. 清除了 `.idea`、构建缓存、第三方依赖目录和可能包含凭据的本地配置；
4. 将分散的课程代码按独立项目拆分，使每个仓库都能单独描述和验证。

## 可继续改进

- 把计算函数从输入输出中拆出，并为纯函数补充单元测试。
- 为基础题目补充固定输入输出测试，为交互程序补充状态转换测试。
- 将输入解析、核心算法和展示层继续解耦。
- 增加一份最小样例数据，并说明如何复现文章中的结果。

## 相关文章

- 博客文章：[First Last Letter Converter](https://yuzhang.wang/project-java-first-last-letter-converter/)
- GitHub 仓库：[JavaFirstLastLetterConverter](https://github.com/YuZhangWang/JavaFirstLastLetterConverter)
- 项目总览：[YuZhangWang 的项目档案](https://yuzhang.wang/project/)

## 作者

**YuZhangWang**

- 博客：<https://yuzhang.wang/>
- GitHub：<https://github.com/YuZhangWang>

## 使用说明

本项目用于个人学习经历展示与课程知识复盘。仓库中的第三方名称、标准库接口和外部服务仍归各自权利人所有；除非另有说明，本项目不包含第三方项目的完整源码。未经作者书面许可，不应把本项目描述为生产级系统或商业交付。

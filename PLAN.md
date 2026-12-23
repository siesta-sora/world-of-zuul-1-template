# 开发计划

> 课程：软件工程实践一　｜　仓库：siesta-sora/world-of-zuul-1-template
> 仓库截止：2026-12-27　｜　报告截止：2026-12-31

## 1. 目标

在 Fork 的模板仓库上完成任务一：读懂样例工程 → 画 UML 类图 → 按 Javadoc 规范标注代码 →
改进 `processCommand()` 的 if 链设计 → 完成 3 项功能扩充 → 编写单元测试 → 提交 `REPORT.md`。

## 2. 起始状态

- 基线提交：`9c68839`（上游 3 个提交，尚无自己的提交）
- 源码 6 个类（`src/cn/edu/whut/sept/zuul/`）：
  `Main`、`Game`、`Parser`、`Command`、`CommandWords`、`Room`
- 无构建工具（无 pom.xml / build.gradle），直接 `javac`/`java`；本地 JDK 13
- CI：`.github/workflows/linter.yml`，在推非 master 分支或向 master 提 PR 时运行

## 3. 迭代拆分

| 迭代 | 内容 | 计划产出 | 计划日期 |
| --- | --- | --- | --- |
| 0 基线 | 跑通模板（help / go / quit），提交本计划 | 本文件，首个自己的提交 | 1 |
| A 结构分析 | 精读代码，画 UML 类图（mermaid）+ 文字说明部件与关系 | `docs/design.md` | 2|
| B 代码标注 | 按 Javadoc 规范为包、类、字段、方法、参数补注释；分 2~3 次提交 | 注释后的 6 个源文件 | 3 |
| C 设计改进 | 把 `processCommand()` 的 if 链改为**命令分派**：每个命令封装为独立处理类，实现统一接口，`Game` 只负责查表和调用（新命令只需新增一个类并注册） | 重构提交 + 行为不变的测试 | 4 |
| D 功能扩充 | 见 §4，每项独立提交并配测试 | 3 个功能 + 测试 | 4 |
| E 收尾 | 补全单元测试，更新 README（如何运行、扩充了什么） | 测试全绿 | 5 |
| F 报告 | 根目录 `REPORT.md`：结构分析、各改进与扩充的实现说明、测试、过程复盘 | 报告提交 | 6 |

## 4. 功能扩充（3 项）

| # | 功能 | 涉及类 | 要点 |
| --- | --- | --- | --- |
| 1 | 房间内放置物件 + `look` 命令 | `Room`、新增 `Item`、`CommandWords`、`Parser` | 房间持有任意数量物品（描述 + 重量）；`look` 打印当前房间、出口及物品 |
| 2 | `back` 命令逐层回退 | `Game` | 用栈记录走过的房间；重复 `back` 逐层回退直到起点；起点给出提示 |
| 3 | `Player` 类 + `take` / `drop` / `items` | 新增 `Player`、`CommandWords`、`Parser`、`Game` | 玩家保存姓名、所在房间、随身物品；负重上限，超重给出提示；`items` 列出房间与随身物品及总重 |

> 每新增一个命令，必须同时更新 `CommandWords` 的命令表，否则 `Parser` 会把它当成未知命令。
> 若时间富余，再考虑 README 提到的 magic cookie（吃掉增加负重上限）。

## 5. 单元测试

- 框架：JUnit 5
- 方式：因工程无构建工具，把 `junit-platform-console-standalone` jar 放入 `lib/`，
  测试源码放 `test/`，用命令行编译运行；若时间允许补一个 `pom.xml` 方便复现
- 重点覆盖：
  - `Room`：设置出口、取出口、描述输出
  - `Command`：未知命令、有无第二词
  - `Player`：`take`/`drop`/`items`、超重提示
  - `back`：栈回退到起点
- 重构（迭代 C）前先给 `processCommand` 现有三条命令写测试，确保行为不变

## 6. 提交与分支

- 小步提交：每完成一个可独立运行的小目标就 `commit` + `push`
- 消息格式：`feat:` / `fix:` / `refactor:` / `test:` / `docs:`
- 新功能与重构可开 `feature/xxx` 分支，提交 PR 后合并（会触发仓库 linter）
- 每天收工前记录：花了多少时间、卡在哪里、怎么解决（写进报告素材）

## 7. 风险与应对

| 风险 | 应对 |
| --- | --- |
| 时间紧 | 优先保证 A/B/C + 3 项功能 + 测试；magic cookie、`pom.xml` 等可选项放最后 |
| 重构改变原有行为 | 先写测试覆盖现有 help/go/quit，再重构，重构后原测试全绿 |
| 新命令登记遗漏 | 新增命令时检查 `CommandWords` 与 `Parser` 两处 |
| 游戏输出与原有英文提示不一致 | 沿用模板的英文提示风格 |

## 8. 每日检查点

- [ ] 第一天：模板跑通；`PLAN.md` 提交并 push
- [ ] 第二天：`docs/design.md`（含 UML 类图）；Javadoc 标注完成并提交
- [ ] 第三天：命令分派重构完成，原测试通过；功能 1 完成
- [ ] 第四天：功能 2、3 完成并配测试
- [ ] 第五天：全部合并到 master 并 push；README 更新；`git log` 体现完整过程
- [ ] 第六天`REPORT.md` 提交并 push
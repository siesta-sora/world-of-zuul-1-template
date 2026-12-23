# 样例工程结构说明（World of Zuul）

> 对应 README 任务一第 1 条：阅读和描述样例工程。基线提交 `9c68839`。

## 1. 概述

World of Zuul 是一个文本冒险游戏：玩家在由若干房间组成的校园场景中移动，通过命令行输入指令
（`help` / `go <方向>` / `quit`）。工程只有 6 个类，全部位于 `src/cn/edu/whut/sept/zuul/`，
无构建工具，直接 `javac` 编译、`java` 运行。

## 2. 类职责

| 类 | 职责 | 关键成员 / 方法 |
| --- | --- | --- |
| `Main` | 程序入口 | `main()`：创建 `Game` 并调用 `play()` |
| `Game` | 游戏主控：建地图、跑主循环、分派并执行命令 | 字段 `parser`、`currentRoom`；`createRooms()`、`play()`、`processCommand()`、`printWelcome()`、`printHelp()`、`goRoom()`、`quit()` |
| `Parser` | 读取并解析一行输入 | 字段 `commands`（`CommandWords`）、`reader`（`Scanner`）；`getCommand()`、`showCommands()` |
| `CommandWords` | 合法命令词表 | 常量 `validCommands = {go, quit, help}`；`isCommand()`、`showAll()` |
| `Command` | 一条已解析命令的值对象 | 字段 `commandWord`、`secondWord`；`getCommandWord()`、`getSecondWord()`、`isUnknown()`、`hasSecondWord()` |
| `Room` | 一个房间：描述 + 按方向保存的出口 | 字段 `description`、`exits`（`HashMap<String, Room>`）；`setExit()`、`getExit()`、`getShortDescription()`、`getLongDescription()`、`getExitString()`（private） |

## 3. UML 类图

![World of Zuul 样例工程 UML 类图](class-diagram.png)

> 上图由 PlantUML 生成：源码 `class-diagram.puml`，同时提供 `class-diagram.png` / `class-diagram.svg`。
> 图中只展开工程自身的 6 个类；`java.util.Scanner`、`java.util.HashMap` 为 JDK 类，未展开。

## 4. 类之间的关系

| 关系 | 双方 | 说明 |
| --- | --- | --- |
| 依赖 | `Main` → `Game` | `main()` 中 `new Game()`，再调用 `play()` |
| 关联 | `Game` → `Parser` | `Game` 构造时创建 `Parser`，主循环调用 `parser.getCommand()` |
| 关联 | `Game` → `Room` | `currentRoom` 指向玩家当前房间，初始为 `outside` |
| 依赖 | `Game` → `Command` | `processCommand()` / `goRoom()` / `quit()` 以 `Command` 为参数 |
| 关联 | `Parser` → `CommandWords` | 解析时用 `commands.isCommand()` 判断首词是否合法 |
| 依赖 | `Parser` → `Command` | `getCommand()` 返回新建的 `Command` 对象 |
| 自关联 | `Room` → `Room` | `exits` 保存 `方向 -> 相邻房间` 的映射 |

## 5. 运行流程

**主循环**（`Game.play()`，Game.java:64-77）

```
printWelcome()
while (!finished):
    Command command = parser.getCommand()
    finished = processCommand(command)
打印告别语
```

**命令解析**（`Parser.getCommand()`，Parser.java:18-44）

1. 打印提示符 `> `，`reader.nextLine()` 读入一行；
2. 用 `Scanner` 二次切分为 `word1`、`word2`（最多两个词）；
3. 若 `word1` 在 `CommandWords` 中合法，返回 `new Command(word1, word2)`；
   否则返回 `new Command(null, word2)`——此时 `command.isUnknown()` 为 true。

**命令分派**（`Game.processCommand()`，Game.java:97-118）

- `command.isUnknown()` → 打印 "I don't know what you mean..."；
- `help` → `printHelp()`：打印帮助语并调用 `parser.showCommands()` 列出合法命令；
- `go` → `goRoom(command)`：
  - 没有第二词 → "Go where?"；
  - `currentRoom.getExit(direction)` 为 null → "There is no door!"；
  - 否则 `currentRoom = nextRoom` 并打印 `getLongDescription()`；
- `quit` → `quit(command)`：带第二词 → "Quit what?" 返回 false；否则返回 true 结束循环。

**地图构造**（`Game.createRooms()`，Game.java:33-59）

| 房间 | 描述 | 出口 |
| --- | --- | --- |
| `outside`（起点） | outside the main entrance of the university | east→theater，south→lab，west→pub |
| `theater` | in a lecture theater | west→outside |
| `pub` | in the campus pub | east→outside |
| `lab` | in a computing lab | north→outside，east→office |
| `office` | in the computing admin office | west→lab |

## 6. 结构上的问题与改进候选（供后续迭代）

| 位置 | 问题 | 候选改法 |
| --- | --- | --- |
| `Game.processCommand()` | 用 if-else 链分派命令，每加一个命令就改这个方法；新增命令还要同时改 `CommandWords` | 命令处理独立成类（统一接口 + 注册表），`Game` 只查表调用（迭代 C） |
| `CommandWords` | 数组 + 线性查找；命令词分散在数组与 `processCommand` 两处 | 集中登记/枚举，新增命令只需一处 |
| `Room.getExitString()` | 循环内字符串 `+=` 拼接 | `StringBuilder` 或 `String.join` |
| `Game` | 同时负责建地图、读命令、执行命令，职责偏多 | 地图构造/命令执行可拆出 |
| `Room` | 只有描述，不能放物件；无法"返回上一个房间" | 功能扩充（迭代 D） |
| 全工程 | 无单元测试、无构建文件；只有 `Game` 有 Javadoc | 补注释、测试（迭代 B/E） |
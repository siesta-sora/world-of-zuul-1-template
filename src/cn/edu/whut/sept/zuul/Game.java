/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Game
{
    /** 默认玩家最大负重上限。 */
    private static final int DEFAULT_MAX_WEIGHT = 5;

    /** 命令解析器，主循环每一轮通过它读取并解析用户输入。 */
    private Parser parser;

    /** 当前游戏玩家（保存姓名、所在房间与随身物品）。 */
    private Player player;

    /** 走过的房间历史栈，用于 {@code back} 命令逐层回退。 */
    private Deque<Room> roomHistory;

    /** 命令分派表：将命令词映射到对应的 {@link CommandHandler} 实现。 */
    private Map<String, CommandHandler> commandHandlers;

    /**
     * 创建游戏并初始化内部数据、玩家、解析器和命令分派表.
     */
    public Game()
    {
        player = new Player("Adventurer", DEFAULT_MAX_WEIGHT);
        createRooms();
        parser = new Parser();
        roomHistory = new ArrayDeque<>();
        commandHandlers = new HashMap<>();
        registerCommands();
    }

    /**
     * 向命令分派表注册游戏支持的所有命令处理器.
     */
    private void registerCommands()
    {
        commandHandlers.put("help", new HelpCommand());
        commandHandlers.put("go", new GoCommand());
        commandHandlers.put("quit", new QuitCommand());
        commandHandlers.put("look", new LookCommand());
        commandHandlers.put("back", new BackCommand());
        commandHandlers.put("take", new TakeCommand());
        commandHandlers.put("drop", new DropCommand());
        commandHandlers.put("items", new ItemsCommand());
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫.
     */
    private void createRooms()
    {
        // 5 个房间的局部引用，只有 currentRoom 会长期持有
        Room outside, theater, pub, lab, office;

        // create the rooms —— 创建 5 个房间，各带一句描述文字
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // initialise room exits —— 登记出口：每个方向单独调用 setExit
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // 在各房间放置初始物品
        outside.addItem(new Item("map", "a campus map", 1));
        theater.addItem(new Item("notebook", "a lecture notebook", 2));
        pub.addItem(new Item("mug", "a ceramic coffee mug", 2));
        lab.addItem(new Item("laptop", "an old lab laptop", 5));
        office.addItem(new Item("key", "a brass master key", 1));

        player.setCurrentRoom(outside);  // start game outside —— 玩家从校门口开始
    }

    /**
     *  游戏主控循环，直到用户输入退出命令后结束整个程序.
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.
        // 主循环：每轮读取一条命令并处理，processCommand 返回 true 表示退出
        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        // 打印起始房间的长描述（位置 + 出口 + 物品）
        System.out.println(player.getCurrentRoom().getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令.
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成.
     * @return 如果执行的是游戏结束指令，则返回true，否则返回false.
     */
    boolean processCommand(Command command)
    {
        // 不认识的命令：给出提示，继续游戏
        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        // 从命令分派表中查找对应处理器并执行
        CommandHandler handler = commandHandlers.get(command.getCommandWord());
        if (handler == null) {
            System.out.println("I don't know what you mean...");
            return false;
        }
        return handler.execute(this, command);
    }

    /**
     * 返回当前游戏玩家对象.
     *
     * @return 玩家对象
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 返回玩家当前所在的房间.
     *
     * @return 当前房间对象
     */
    public Room getCurrentRoom()
    {
        return player.getCurrentRoom();
    }

    /**
     * 更新玩家当前所在的房间.
     *
     * @param room 新的当前房间
     */
    public void setCurrentRoom(Room room)
    {
        player.setCurrentRoom(room);
    }

    /**
     * 移动到下一个房间，并将原房间压入历史栈以支持 {@code back} 回退.
     *
     * @param nextRoom 要进入的目标房间
     */
    public void moveTo(Room nextRoom)
    {
        if (nextRoom != null) {
            roomHistory.push(player.getCurrentRoom());
            player.setCurrentRoom(nextRoom);
        }
    }

    /**
     * 从历史栈弹出上一个房间并回退.
     *
     * @return 成功回退返回 {@code true}；若已在起点（历史栈为空）返回 {@code false}
     */
    public boolean goBack()
    {
        if (roomHistory.isEmpty()) {
            return false;
        }
        player.setCurrentRoom(roomHistory.pop());
        return true;
    }

    /**
     * 在终端打印当前所有合法命令词.
     */
    public void showCommands()
    {
        parser.showCommands();
    }
}

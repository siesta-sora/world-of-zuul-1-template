package cn.edu.whut.sept.zuul;

/**
 * {@code look} 命令处理器：重新查看当前房间的描述、出口及房间内放置的物品。
 */
public class LookCommand implements CommandHandler
{
    /**
     * 打印当前房间的完整信息（描述、出口列表与物品列表）。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println(game.getCurrentRoom().getLongDescription());
        return false;
    }
}

package cn.edu.whut.sept.zuul;

/**
 * {@code back} 命令处理器：按移动历史栈逐层回退到上一个房间，直至回到起点。
 */
public class BackCommand implements CommandHandler
{
    /**
     * 执行回退操作。若历史栈为空（已在起点），给出无法继续回退的提示。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (command.hasSecondWord()) {
            System.out.println("Back where? Just type 'back'.");
            return false;
        }

        if (game.goBack()) {
            System.out.println(game.getCurrentRoom().getLongDescription());
        }
        else {
            System.out.println("You are at the starting point and cannot go back further.");
        }
        return false;
    }
}

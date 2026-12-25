package cn.edu.whut.sept.zuul;

/**
 * {@code help} 命令处理器：打印游戏背景提示与所有合法命令词。
 */
public class HelpCommand implements CommandHandler
{
    /**
     * 输出帮助信息并列出当前可用命令。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return false;
    }
}

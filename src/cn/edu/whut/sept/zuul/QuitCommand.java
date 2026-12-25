package cn.edu.whut.sept.zuul;

/**
 * {@code quit} 命令处理器：处理用户退出游戏的请求。
 */
public class QuitCommand implements CommandHandler
{
    /**
     * 判断是否确认退出游戏。若命令带有多余参数则提示并继续游戏。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令
     * @return 无多余参数时返回 {@code true} 表示退出，否则返回 {@code false}
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}

package cn.edu.whut.sept.zuul;

/**
 * {@code go} 命令处理器：向当前房间指定方向的出口移动。
 */
public class GoCommand implements CommandHandler
{
    /**
     * 根据命令的第二个词确定移动方向并切换当前房间。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令，第二个词为目标方向
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        String direction = command.getSecondWord();
        Room nextRoom = game.getCurrentRoom().getExit(direction);

        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            game.setCurrentRoom(nextRoom);
            System.out.println(nextRoom.getLongDescription());
        }
        return false;
    }
}

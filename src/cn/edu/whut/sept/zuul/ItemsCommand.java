package cn.edu.whut.sept.zuul;

/**
 * {@code items} 命令处理器：打印当前房间内的所有物品及总重量，以及玩家随身携带的所有物品及总重量。
 */
public class ItemsCommand implements CommandHandler
{
    /**
     * 输出当前房间与玩家背包的物品清单及各自总重量。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();

        System.out.println("Room " + room.getItemsString()
                + " (total weight: " + room.getTotalItemsWeight() + ")");
        System.out.println("Carried items: " + player.getInventoryString()
                + " (total weight: " + player.getCurrentWeight() + "/" + player.getMaxWeight() + ")");
        return false;
    }
}

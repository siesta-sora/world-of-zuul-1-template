package cn.edu.whut.sept.zuul;

/**
 * {@code take} 命令处理器：从当前房间拾取指定名称的物品到玩家背包中。
 */
public class TakeCommand implements CommandHandler
{
    /**
     * 尝试拾取房间内与第二个词匹配的物品，若超重则提示且不拾取。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令，第二个词为物品名称
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Player player = game.getPlayer();
        Room currentRoom = player.getCurrentRoom();
        Item item = currentRoom.getItem(itemName);

        if (item == null) {
            System.out.println("There is no such item here: " + itemName);
            return false;
        }

        if (!player.canCarry(item)) {
            System.out.println("You cannot carry " + item.getName()
                    + " (weight: " + item.getWeight() + "). Weight limit exceeded ("
                    + player.getCurrentWeight() + "/" + player.getMaxWeight() + ").");
            return false;
        }

        currentRoom.removeItem(itemName);
        player.addItem(item);
        System.out.println("Picked up " + item.getName() + ".");
        return false;
    }
}

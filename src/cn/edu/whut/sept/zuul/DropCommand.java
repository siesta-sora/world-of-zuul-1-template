package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * {@code drop} 命令处理器：将玩家随身携带的指定物品或全部物品（{@code drop all}）丢弃到当前房间。
 */
public class DropCommand implements CommandHandler
{
    /**
     * 丢弃玩家携带的某件物品或全部物品到当前房间。
     *
     * @param game    游戏上下文对象
     * @param command 用户输入的命令，第二个词为物品名称或 {@code all}
     * @return 始终返回 {@code false}（不退出游戏）
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        String target = command.getSecondWord();
        Player player = game.getPlayer();
        Room currentRoom = player.getCurrentRoom();

        if ("all".equalsIgnoreCase(target)) {
            List<Item> dropped = player.removeAllItems();
            if (dropped.isEmpty()) {
                System.out.println("You are not carrying anything.");
            }
            else {
                for (Item item : dropped) {
                    currentRoom.addItem(item);
                }
                System.out.println("Dropped all items (" + dropped.size() + ").");
            }
            return false;
        }

        Item item = player.removeItem(target);
        if (item == null) {
            System.out.println("You are not carrying " + target + ".");
        }
        else {
            currentRoom.addItem(item);
            System.out.println("Dropped " + item.getName() + ".");
        }
        return false;
    }
}

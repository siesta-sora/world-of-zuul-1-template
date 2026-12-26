package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 表示游戏中的玩家。
 *
 * <p>玩家对象保存基本身份信息（姓名）、当前所在房间、随身携带的物品列表以及最大负重上限。
 * 拾取物品时需校验总重量不超过负重上限。</p>
 */
public class Player
{
    /** 玩家姓名。 */
    private String name;

    /** 玩家当前所在的房间。 */
    private Room currentRoom;

    /** 玩家随身携带物品的列表。 */
    private List<Item> inventory;

    /** 玩家可携带的最大总重量。 */
    private int maxWeight;

    /**
     * 创建一个玩家实例。
     *
     * @param name      玩家姓名
     * @param maxWeight 最大负重上限（非负整数）
     * @throws IllegalArgumentException 当最大负重小于 0 时抛出
     */
    public Player(String name, int maxWeight)
    {
        if (maxWeight < 0) {
            throw new IllegalArgumentException("Max weight cannot be negative: " + maxWeight);
        }
        this.name = name;
        this.maxWeight = maxWeight;
        this.inventory = new ArrayList<>();
    }

    /**
     * 返回玩家姓名。
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回玩家当前所在的房间。
     *
     * @return 当前房间对象
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在的房间。
     *
     * @param currentRoom 目标房间
     */
    public void setCurrentRoom(Room currentRoom)
    {
        this.currentRoom = currentRoom;
    }

    /**
     * 返回玩家的最大负重上限。
     *
     * @return 最大负重
     */
    public int getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 计算玩家当前随身携带所有物品的总重量。
     *
     * @return 当前总重量
     */
    public int getCurrentWeight()
    {
        int total = 0;
        for (Item item : inventory) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 返回玩家随身携带物品的只读列表。
     *
     * @return 背包物品的不可修改视图
     */
    public List<Item> getInventory()
    {
        return Collections.unmodifiableList(inventory);
    }

    /**
     * 判断玩家是否还能背负指定物品。
     *
     * @param item 待检查的物品
     * @return 物品非空且加上后总重量不超过上限时返回 {@code true}
     */
    public boolean canCarry(Item item)
    {
        if (item == null) {
            return false;
        }
        return getCurrentWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 尝试将一件物品放入玩家背包（受负重上限约束）。
     *
     * @param item 要携带的物品
     * @return 放入成功返回 {@code true}；超重或物品为 {@code null} 时返回 {@code false}
     */
    public boolean addItem(Item item)
    {
        if (!canCarry(item)) {
            return false;
        }
        inventory.add(item);
        return true;
    }

    /**
     * 按名称从玩家背包中移除一件物品。
     *
     * @param name 物品名称（不区分大小写）
     * @return 被移除的物品；若背包中没有该物品则返回 {@code null}
     */
    public Item removeItem(String name)
    {
        if (name == null) {
            return null;
        }
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getName().equalsIgnoreCase(name)) {
                return inventory.remove(i);
            }
        }
        return null;
    }

    /**
     * 清空并返回玩家背包中的所有物品。
     *
     * @return 原先携带的所有物品列表
     */
    public List<Item> removeAllItems()
    {
        List<Item> dropped = new ArrayList<>(inventory);
        inventory.clear();
        return dropped;
    }

    /**
     * 拼接玩家随身携带物品的摘要字符串。
     *
     * @return 物品名称与重量列表；无物品时返回 {@code "none"}
     */
    public String getInventoryString()
    {
        if (inventory.isEmpty()) {
            return "none";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inventory.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            Item item = inventory.get(i);
            sb.append(item.getName()).append("(").append(item.getWeight()).append(")");
        }
        return sb.toString();
    }
}

package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/**
 * 表示游戏中的一个房间。
 *
 * <p>每个房间有一段文字描述，以及若干按方向登记的出口；出口指向相邻的另一个房间。
 * 例如 {@code exits} 中键 {@code "east"} 对应的值，表示向东走能到达的房间。</p>
 */
public class Room
{
    /** 房间的描述文字，例如 {@code "outside the main entrance of the university"}。 */
    private String description;

    /** 出口表：方向（如 {@code "east"}）到相邻房间的映射。 */
    private HashMap<String, Room> exits;

    /** 房间内当前放置的物品列表。 */
    private List<Item> items;

    /**
     * 创建一个没有出口且没有物品的房间。
     *
     * @param description 房间的描述文字
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /**
     * 登记一个出口。
     *
     * @param direction 出口方向（如 {@code "east"}）
     * @param neighbor  沿该方向可到达的房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 返回房间的简短描述（不含出口信息）。
     *
     * @return 房间的描述文字
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 向房间中放置一件物品。
     *
     * @param item 要放置的物品，为 {@code null} 时忽略
     */
    public void addItem(Item item)
    {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * 返回房间内当前物品的只读列表。
     *
     * @return 物品列表的不可修改视图
     */
    public List<Item> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    /**
     * 按名称查找房间内的物品（不移除）。
     *
     * @param name 物品名称（不区分大小写）
     * @return 找到的物品；若房间内没有该物品则返回 {@code null}
     */
    public Item getItem(String name)
    {
        if (name == null) {
            return null;
        }
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 计算房间内所有物品的总重量。
     *
     * @return 房间物品总重量
     */
    public int getTotalItemsWeight()
    {
        int total = 0;
        for (Item item : items) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 按名称从房间中查找并移除一件物品。
     *
     * @param name 物品名称（不区分大小写）
     * @return 找到并移除的物品；若房间内没有该物品则返回 {@code null}
     */
    public Item removeItem(String name)
    {
        if (name == null) {
            return null;
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equalsIgnoreCase(name)) {
                return items.remove(i);
            }
        }
        return null;
    }

    /**
     * 返回房间的长描述：先说明玩家所在位置，再列出所有出口及房间内物品。
     *
     * @return 包含位置、出口和物品的多行描述文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString() + "\n" + getItemsString();
    }

    /**
     * 拼接当前房间内所有物品的名称与重量。
     *
     * @return 以 {@code "Items:"} 开头的字符串；无物品时返回 {@code "Items: none"}
     */
    public String getItemsString()
    {
        if (items.isEmpty()) {
            return "Items: none";
        }
        StringBuilder sb = new StringBuilder("Items:");
        for (Item item : items) {
            sb.append(" ").append(item.getName())
              .append("(").append(item.getWeight()).append(")");
        }
        return sb.toString();
    }

    /**
     * 拼接当前房间所有出口的方向名。
     *
     * @return 以 {@code "Exits:"} 开头、各方向以空格分隔的字符串
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        // 遍历出口表的键集合（方向名），依次拼到返回串末尾
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 查询某个方向上连接的房间。
     *
     * @param direction 要查询的方向
     * @return 该方向连接的房间；若该方向没有出口则返回 {@code null}
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}

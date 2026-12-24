package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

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

    /**
     * 创建一个没有出口的房间。
     *
     * @param description 房间的描述文字
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
     * 返回房间的长描述：先说明玩家所在位置，再列出所有出口。
     *
     * @return 形如 {@code "You are ... .\nExits: west east"} 的文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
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

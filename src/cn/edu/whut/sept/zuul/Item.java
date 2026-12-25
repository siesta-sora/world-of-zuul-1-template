package cn.edu.whut.sept.zuul;

/**
 * 表示放置在房间中或由玩家携带的物品。
 *
 * <p>每个物品包含唯一名称（用于指令定位，如 {@code take book}）、
 * 详细描述以及重量值（整数）。</p>
 */
public class Item
{
    /** 物品名称（简短标识）。 */
    private String name;

    /** 物品描述文字。 */
    private String description;

    /** 物品重量（非负整数）。 */
    private int weight;

    /**
     * 创建一个物品实例。
     *
     * @param name        物品名称
     * @param description 物品描述
     * @param weight      物品重量，须为非负整数
     * @throws IllegalArgumentException 当重量小于 0 时抛出
     */
    public Item(String name, String description, int weight)
    {
        if (weight < 0) {
            throw new IllegalArgumentException("Item weight cannot be negative: " + weight);
        }
        this.name = name;
        this.description = description;
        this.weight = weight;
    }

    /**
     * 返回物品名称。
     *
     * @return 物品名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回物品描述。
     *
     * @return 物品描述文字
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 返回物品重量。
     *
     * @return 物品重量
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 返回物品的可读字符串表示。
     *
     * @return 形如 {@code "name (description, weight: N)"} 的字符串
     */
    @Override
    public String toString()
    {
        return name + " (" + description + ", weight: " + weight + ")";
    }
}

package cn.edu.whut.sept.zuul;

/**
 * 保存游戏支持的全部命令词，并提供查询与显示。
 *
 * <p>当前支持的命令为 {@code go}、{@code quit}、{@code help}、{@code look}、{@code back}、
 * {@code take}、{@code drop}、{@code items}。
 * 新增命令时必须在这里登记，否则 {@link Parser} 会把它当作未知命令处理。</p>
 */
public class CommandWords
{
    /** 合法命令词列表。 */
    private static final String[] validCommands = {
            "go", "quit", "help", "look", "back", "take", "drop", "items"
    };

    /**
     * 创建命令词表。目前没有需要初始化的状态。
     */
    public CommandWords()
    {
        // nothing to do at the moment...
    }

    /**
     * 判断给定字符串是否是一个合法命令词。
     *
     * @param aString 待检查的首词
     * @return 是合法命令时返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 在标准输出打印所有合法命令词，以空格分隔。
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}

package cn.edu.whut.sept.zuul;

/**
 * 表示一条已解析的用户命令。
 *
 * <p>命令由至多两个单词组成：第一个是命令词（如 {@code go}、{@code help}、{@code quit}），
 * 第二个是参数（如 {@code go} 后的方向）。若第一个词不是合法命令词，
 * {@code commandWord} 为 {@code null}，此时 {@link #isUnknown()} 返回 true。</p>
 */
public class Command
{
    /** 命令词；为 {@code null} 表示无法识别的命令。 */
    private String commandWord;

    /** 命令的第二个词（参数），可为 {@code null}。 */
    private String secondWord;

    /**
     * 创建一条命令。
     *
     * @param firstWord  命令词；非法或为空时为 {@code null}
     * @param secondWord 参数词，可为 {@code null}
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 返回命令词。
     *
     * @return 命令词；未知命令时为 {@code null}
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 返回命令的参数词。
     *
     * @return 第二个词；没有时为 {@code null}
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断这条命令是否无法识别。
     *
     * @return 命令词为 {@code null} 时返回 true
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断命令是否带了第二个词（参数）。
     *
     * @return 有第二个词时返回 true
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}

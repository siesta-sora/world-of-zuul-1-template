package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 输入解析器。
 *
 * <p>从标准输入读取一行文本，将其拆成至多两个词，并借助 {@link CommandWords} 判断第一个词
 * 是否为合法命令，最终生成一个 {@link Command} 对象。</p>
 */
public class Parser
{
    /** 合法命令词表，用于校验输入的第一个词。 */
    private CommandWords commands;

    /** 标准输入读取器。 */
    private Scanner reader;

    /**
     * 创建解析器，并初始化命令词表与输入扫描器。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 读取用户输入的一行并解析为命令。
     *
     * <p>先打印提示符 {@code "> "}，再读取一行；最多取前两个词：
     * 第一个作为命令词（不合法时置为 {@code null}），第二个作为参数（可为 {@code null}）。</p>
     *
     * @return 解析得到的命令；首词不合法时返回的命令其 {@link Command#isUnknown()} 为 true
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        inputLine = reader.nextLine();

        // 用临时扫描器把这一行拆成最多两个词
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印当前所有合法命令词。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}

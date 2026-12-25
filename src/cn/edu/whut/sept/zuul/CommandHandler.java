package cn.edu.whut.sept.zuul;

/**
 * 游戏命令处理器的统一接口。
 *
 * <p>每个具体命令（如 {@code help}、{@code go}、{@code quit}）对应一个实现类，
 * 通过在 {@link Game} 中注册即可接入分派表，从而避免在 {@code processCommand}
 * 中堆叠 {@code if-else} 分支。</p>
 */
public interface CommandHandler
{
    /**
     * 执行当前命令。
     *
     * @param game    游戏上下文对象，用于读取或更新当前游戏状态
     * @param command 解析后的用户命令（包含命令词与可选的第二个参数词）
     * @return 若执行后需要结束游戏返回 {@code true}，否则返回 {@code false}
     */
    boolean execute(Game game, Command command);
}

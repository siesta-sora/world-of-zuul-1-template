package cn.edu.whut.sept.zuul;

/**
 * 程序入口：创建 {@link Game} 实例并启动游戏主循环。
 */
public class Main {

    /**
     * 主方法：创建游戏并开始游戏。
     *
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}

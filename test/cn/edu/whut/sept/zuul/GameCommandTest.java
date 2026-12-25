package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 针对 {@link Game#processCommand(Command)} 现有命令行为的回归测试。
 *
 * <p>用于验证命令分派重构前后，{@code help}、{@code go}、{@code quit}
 * 及未知命令的行为保持一致。</p>
 */
public class GameCommandTest
{
    private Game game;
    private PrintStream originalOut;
    private ByteArrayOutputStream outputCapture;

    @BeforeEach
    void setUp()
    {
        originalOut = System.out;
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture));
        game = new Game();
    }

    @AfterEach
    void tearDown()
    {
        System.setOut(originalOut);
    }

    @Test
    void unknownCommandPrintsMessageAndContinues()
    {
        boolean finished = game.processCommand(new Command(null, null));

        assertFalse(finished);
        assertTrue(outputCapture.toString().contains("I don't know what you mean..."));
    }

    @Test
    void helpCommandPrintsHelpAndCommands()
    {
        boolean finished = game.processCommand(new Command("help", null));
        String output = outputCapture.toString();

        assertFalse(finished);
        assertTrue(output.contains("Your command words are:"));
        assertTrue(output.contains("go"));
        assertTrue(output.contains("quit"));
        assertTrue(output.contains("help"));
    }

    @Test
    void goCommandWithoutDirectionPromptsUser()
    {
        boolean finished = game.processCommand(new Command("go", null));

        assertFalse(finished);
        assertTrue(outputCapture.toString().contains("Go where?"));
    }

    @Test
    void goCommandInvalidDirectionPrintsNoDoor()
    {
        boolean finished = game.processCommand(new Command("go", "north"));

        assertFalse(finished);
        assertTrue(outputCapture.toString().contains("There is no door!"));
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void goCommandValidDirectionMovesToNextRoom()
    {
        boolean finished = game.processCommand(new Command("go", "east"));

        assertFalse(finished);
        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
        assertTrue(outputCapture.toString().contains("You are in a lecture theater."));
    }

    @Test
    void quitCommandWithoutSecondWordEndsGame()
    {
        boolean finished = game.processCommand(new Command("quit", null));

        assertTrue(finished);
    }

    @Test
    void quitCommandWithSecondWordDoesNotEndGame()
    {
        boolean finished = game.processCommand(new Command("quit", "game"));

        assertFalse(finished);
        assertTrue(outputCapture.toString().contains("Quit what?"));
    }
}

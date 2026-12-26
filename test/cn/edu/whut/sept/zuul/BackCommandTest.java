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
 * 针对 {@link BackCommand} 逐层回退功能的单元测试。
 */
public class BackCommandTest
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
    void backAtStartingPointPrintsHintAndStaysInOutside()
    {
        boolean finished = game.processCommand(new Command("back", null));

        assertFalse(finished);
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
        assertTrue(outputCapture.toString().contains("cannot go back further"));
    }

    @Test
    void backMovesStepByStepToStartingPoint()
    {
        game.processCommand(new Command("go", "south"));
        assertEquals("in a computing lab", game.getCurrentRoom().getShortDescription());

        game.processCommand(new Command("go", "east"));
        assertEquals("in the computing admin office", game.getCurrentRoom().getShortDescription());

        game.processCommand(new Command("back", null));
        assertEquals("in a computing lab", game.getCurrentRoom().getShortDescription());

        game.processCommand(new Command("back", null));
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());

        outputCapture.reset();
        game.processCommand(new Command("back", null));
        assertTrue(outputCapture.toString().contains("cannot go back further"));
    }

    @Test
    void backWithSecondWordDoesNotMove()
    {
        game.processCommand(new Command("go", "east"));
        outputCapture.reset();

        boolean finished = game.processCommand(new Command("back", "now"));

        assertFalse(finished);
        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
        assertTrue(outputCapture.toString().contains("Back where?"));
    }

    @Test
    void backIsRecognizedAsValidCommand()
    {
        CommandWords words = new CommandWords();
        assertTrue(words.isCommand("back"));
    }
}

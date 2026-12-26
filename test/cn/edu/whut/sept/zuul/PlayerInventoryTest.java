package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 针对 {@link Player} 背包与负重管理，以及 {@code take}、{@code drop}、{@code items}
 * 命令的单元测试。
 */
public class PlayerInventoryTest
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
    void playerRejectsNegativeMaxWeight()
    {
        assertThrows(IllegalArgumentException.class, () -> new Player("Alice", -1));
    }

    @Test
    void takeCommandPicksUpItemAndUpdatesRoomAndPlayer()
    {
        boolean finished = game.processCommand(new Command("take", "map"));

        assertFalse(finished);
        assertTrue(outputCapture.toString().contains("Picked up map."));
        assertEquals(1, game.getPlayer().getCurrentWeight());
        assertEquals(1, game.getPlayer().getInventory().size());
        assertTrue(game.getCurrentRoom().getItems().isEmpty());
    }

    @Test
    void takeCommandWithoutSecondWordPromptsUser()
    {
        game.processCommand(new Command("take", null));
        assertTrue(outputCapture.toString().contains("Take what?"));
    }

    @Test
    void takeCommandMissingItemPrintsNotHere()
    {
        game.processCommand(new Command("take", "sword"));
        assertTrue(outputCapture.toString().contains("There is no such item here: sword"));
    }

    @Test
    void takeCommandOverWeightLimitRejectsItem()
    {
        // 携带 map(1) 后再前往 lab 尝试拾取 laptop(5)，总重 6 > 上限 5
        game.processCommand(new Command("take", "map"));
        game.processCommand(new Command("go", "south"));
        outputCapture.reset();

        game.processCommand(new Command("take", "laptop"));
        String output = outputCapture.toString();

        assertTrue(output.contains("Weight limit exceeded"));
        assertEquals(1, game.getPlayer().getCurrentWeight());
        assertFalse(game.getCurrentRoom().getItems().isEmpty());
    }

    @Test
    void dropCommandDropsSingleItemBackToRoom()
    {
        game.processCommand(new Command("take", "map"));
        outputCapture.reset();

        game.processCommand(new Command("drop", "map"));

        assertTrue(outputCapture.toString().contains("Dropped map."));
        assertEquals(0, game.getPlayer().getCurrentWeight());
        assertEquals(1, game.getCurrentRoom().getItems().size());
    }

    @Test
    void dropAllDropsEveryCarriedItem()
    {
        game.processCommand(new Command("take", "map"));
        game.processCommand(new Command("go", "east"));
        game.processCommand(new Command("take", "notebook"));
        outputCapture.reset();

        game.processCommand(new Command("drop", "all"));

        assertTrue(outputCapture.toString().contains("Dropped all items (2)."));
        assertEquals(0, game.getPlayer().getCurrentWeight());
        assertTrue(game.getPlayer().getInventory().isEmpty());
        assertEquals(2, game.getCurrentRoom().getItems().size());
    }

    @Test
    void itemsCommandPrintsRoomAndCarriedItemsWithTotalWeight()
    {
        game.processCommand(new Command("take", "map"));
        game.processCommand(new Command("go", "east"));
        outputCapture.reset();

        game.processCommand(new Command("items", null));
        String output = outputCapture.toString();

        assertTrue(output.contains("Room Items: notebook(2) (total weight: 2)"));
        assertTrue(output.contains("Carried items: map(1) (total weight: 1/5)"));
    }

    @Test
    void newCommandsAreRegisteredInCommandWords()
    {
        CommandWords words = new CommandWords();
        assertTrue(words.isCommand("take"));
        assertTrue(words.isCommand("drop"));
        assertTrue(words.isCommand("items"));
    }
}

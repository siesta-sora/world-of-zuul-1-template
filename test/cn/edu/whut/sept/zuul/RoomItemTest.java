package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 针对 {@link Item}、{@link Room} 物品管理及 {@link LookCommand} 的单元测试。
 */
public class RoomItemTest
{
    private PrintStream originalOut;
    private ByteArrayOutputStream outputCapture;

    @BeforeEach
    void setUp()
    {
        originalOut = System.out;
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture));
    }

    @AfterEach
    void tearDown()
    {
        System.setOut(originalOut);
    }

    @Test
    void negativeItemWeightThrowsException()
    {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("rock", "a heavy rock", -1));
    }

    @Test
    void roomStartsWithNoItemsAndSupportsAddAndRemove()
    {
        Room room = new Room("in a test room");
        assertEquals("Items: none", room.getItemsString());
        assertTrue(room.getItems().isEmpty());

        Item book = new Item("book", "a Java book", 3);
        Item pen = new Item("pen", "a blue pen", 1);
        room.addItem(book);
        room.addItem(pen);

        assertEquals(2, room.getItems().size());
        assertTrue(room.getItemsString().contains("book(3)"));
        assertTrue(room.getItemsString().contains("pen(1)"));
        assertTrue(room.getLongDescription().contains("Items: book(3) pen(1)"));

        Item removed = room.removeItem("BOOK");
        assertEquals(book, removed);
        assertEquals(1, room.getItems().size());
        assertNull(room.removeItem("missing"));
    }

    @Test
    void lookCommandPrintsCurrentRoomExitsAndItems()
    {
        Game game = new Game();
        boolean finished = game.processCommand(new Command("look", null));
        String output = outputCapture.toString();

        assertFalse(finished);
        assertTrue(output.contains("You are outside the main entrance of the university."));
        assertTrue(output.contains("Exits:"));
        assertTrue(output.contains("Items: map(1)"));
    }

    @Test
    void lookIsRecognizedAsValidCommand()
    {
        CommandWords words = new CommandWords();
        assertTrue(words.isCommand("look"));
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubiktable;

/**
 *
 * @author mihal
 */
import com.mycompany.rubiktable.Board;
import com.mycompany.rubiktable.BoardSize;
import com.mycompany.rubiktable.Game;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the Game class: step tracking, game state, win conditions, and restarting.
 */
public class GameTest {

    private Game game;

    @Before
    public void setUp() {
        game = new Game(BoardSize.MEDIUM);
    }

    /**
     * Helper method to manually set the grid inside the game's board
     * to test specific win conditions without dealing with random shuffles.
     */
    private void setCustomGrid(int[][] customGrid) {
        try {
            Board board = game.getBoard();
            Field gridField = Board.class.getDeclaredField("grid");
            gridField.setAccessible(true);
            gridField.set(board, customGrid);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set custom grid", e);
        }
    }

    @Test
    public void newGameStartsWithZeroStepsAndIsNotOver() {
        assertEquals(0, game.getSteps());
        assertFalse(game.isOver());
        assertNotNull(game.getBoard());
        assertEquals(4, game.getBoard().getSize());
    }

    @Test
    public void newGameFromEnumSetsCorrectSize() {
        game.newGame(BoardSize.LARGE);
        assertEquals(6, game.getBoard().getSize());
        assertEquals(0, game.getSteps());
        assertFalse(game.isOver());
    }


    @Test
    public void shiftingRowIncreasesStepCount() {
        assertEquals(0, game.getSteps());
        
        game.shiftRow(0, true);
        assertEquals(1, game.getSteps());
        
        game.shiftRow(1, false);
        assertEquals(2, game.getSteps());
    }

    @Test
    public void shiftingColumnIncreasesStepCount() {
        assertEquals(0, game.getSteps());
        
        game.shiftColumn(0, true);
        assertEquals(1, game.getSteps());
        
        game.shiftColumn(1, false);
        assertEquals(2, game.getSteps());
    }

    @Test
    public void alternatingShiftsAccumulateSteps() {
        game.shiftRow(0, true);
        game.shiftColumn(2, false);
        game.shiftRow(3, false);
        game.shiftColumn(1, true);
        
        assertEquals(4, game.getSteps());
    }

    @Test
    public void gameIsOverWhenWinningMoveIsMade() {
        int[][] almostSolved = {
            {1, 2, 3, 0},
            {0, 1, 2, 3},
            {0, 1, 2, 3},
            {0, 1, 2, 3}
        };
        setCustomGrid(almostSolved);
        
        assertFalse(game.isOver());

        game.shiftRow(0, true);

        assertTrue(game.isOver());
        assertEquals(1, game.getSteps());
    }

    @Test
    public void noMoveIsAcceptedAfterTheGameIsOver() {
        int[][] almostSolved = {
            {1, 2, 3, 0},
            {0, 1, 2, 3},
            {0, 1, 2, 3},
            {0, 1, 2, 3}
        };
        setCustomGrid(almostSolved);
        
        game.shiftRow(0, true);
        assertTrue(game.isOver());
        assertEquals(1, game.getSteps());

        game.shiftRow(1, false);
        game.shiftColumn(2, true);

        assertEquals(1, game.getSteps());
        assertTrue(game.isOver());
    }


    @Test
    public void automaticNewGameResetsStepsAndKeepsPreviousSize() {
        game.shiftRow(0, true);
        game.shiftColumn(1, false);
        game.shiftRow(1, true);
        
        assertEquals(3, game.getSteps());
        
        game.newGame();
        
        assertEquals(0, game.getSteps());
        assertEquals(4, game.getBoard().getSize());
        assertFalse(game.isOver());
    }

    @Test
    public void newGameCanChangeTheBoardSize() {
        game.shiftRow(0, true);
        
        game.newGame(BoardSize.SMALL);
        
        assertEquals(0, game.getSteps());
        assertEquals(2, game.getBoard().getSize());
        assertFalse(game.isOver());
    }
}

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
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the Board class: initialization, shifting, and win conditions.
 */
public class BoardTest {

    private Board board;

    @Before
    public void setUp() {
        board = new Board(4);
    }

    /**
     * Helper method to manually set the grid for testing 
     */
    private void setCustomGrid(int[][] customGrid) {
        try {
            Field gridField = Board.class.getDeclaredField("grid");
            gridField.setAccessible(true);
            gridField.set(board, customGrid);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set custom grid", e);
        }
    }


    @Test
    public void newBoardHasCorrectSize() {
        assertEquals(4, board.getSize());
    }

    @Test
    public void initialBoardHasExactColorDistribution() {
        int size = board.getSize();
        int[] colorCounts = new int[size];

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int color = board.getValue(row, col);
                colorCounts[color]++;
            }
        }

        for (int i = 0; i < size; i++) {
            assertEquals(size, colorCounts[i]);
        }
    }

    @Test
    public void initialBoardIsNeverSolved() {
        assertFalse(board.isSolved());
    }

    @Test(expected = IllegalArgumentException.class)
    public void boardNeedsPositiveSize() {
        new Board(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void positionOutsideTheBoardIsRejected() {
        board.getValue(4, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativePositionIsRejected() {
        board.getValue(-1, 2);
    }

    @Test
    public void shiftRowRightWrapsElementsAround() {
        int[] originalRow = new int[4];
        for (int col = 0; col < 4; col++) {
            originalRow[col] = board.getValue(0, col);
        }

        board.shiftRow(0, true);

        assertEquals(originalRow[0], board.getValue(0, 1));
        assertEquals(originalRow[1], board.getValue(0, 2));
        assertEquals(originalRow[2], board.getValue(0, 3));
        assertEquals(originalRow[3], board.getValue(0, 0));
    }

    @Test
    public void shiftRowLeftWrapsElementsAround() {
        int[] originalRow = new int[4];
        for (int col = 0; col < 4; col++) {
            originalRow[col] = board.getValue(2, col);
        }

        board.shiftRow(2, false);

        assertEquals(originalRow[1], board.getValue(2, 0));
        assertEquals(originalRow[2], board.getValue(2, 1));
        assertEquals(originalRow[3], board.getValue(2, 2));
        assertEquals(originalRow[0], board.getValue(2, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shiftRowOutsideTheBoardIsRejected() {
        board.shiftRow(5, true);
    }


    @Test
    public void shiftColumnDownWrapsElementsAround() {
        int[] originalCol = new int[4];
        for (int row = 0; row < 4; row++) {
            originalCol[row] = board.getValue(row, 1);
        }

        board.shiftColumn(1, true);

        assertEquals(originalCol[0], board.getValue(1, 1));
        assertEquals(originalCol[1], board.getValue(2, 1));
        assertEquals(originalCol[2], board.getValue(3, 1));
        assertEquals(originalCol[3], board.getValue(0, 1));
    }

    @Test
    public void shiftColumnUpWrapsElementsAround() {
        int[] originalCol = new int[4];
        for (int row = 0; row < 4; row++) {
            originalCol[row] = board.getValue(row, 3);
        }

        board.shiftColumn(3, false);

        assertEquals(originalCol[1], board.getValue(0, 3));
        assertEquals(originalCol[2], board.getValue(1, 3));
        assertEquals(originalCol[3], board.getValue(2, 3));
        assertEquals(originalCol[0], board.getValue(3, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shiftColumnOutsideTheBoardIsRejected() {
        board.shiftColumn(-1, false);
    }

    @Test
    public void boardWithAllRowsMonochromaticIsSolved() {
        int[][] winningRows = {
            {0, 0, 0, 0},
            {1, 1, 1, 1},
            {2, 2, 2, 2},
            {3, 3, 3, 3}
        };
        setCustomGrid(winningRows);
        assertTrue(board.isSolved());
    }

    @Test
    public void boardWithAllColumnsMonochromaticIsSolved() {
        int[][] winningCols = {
            {0, 1, 2, 3},
            {0, 1, 2, 3},
            {0, 1, 2, 3},
            {0, 1, 2, 3}
        };
        setCustomGrid(winningCols);
        assertTrue(board.isSolved());
    }

    @Test
    public void boardWithMixedColorsIsNotSolved() {
        int[][] mixedGrid = {
            {0, 1, 0, 1},
            {2, 3, 2, 3},
            {1, 0, 1, 0},
            {3, 2, 3, 2}
        };
        setCustomGrid(mixedGrid);
        assertFalse(board.isSolved());
    }

    @Test
    public void almostSolvedBoardIsNotSolved() {
        int[][] almostRows = {
            {0, 0, 0, 0},
            {1, 1, 1, 1},
            {2, 2, 2, 2},
            {3, 3, 3, 1}
        };
        setCustomGrid(almostRows);
        assertFalse(board.isSolved());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiktable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author mihal
 */
/**
 * The Board class represents the n x n grid of the game.
 * It handles the initialization, shuffling, shifting of rows/columns,
 * and checking the winning condition.
 */
public class Board {

    private final int size;
    
    // The grid storing the color IDs (0 to size-1)
    private final int[][] grid;

    /**
     * Creates a new board of the given size, fills it with colors, 
     * and shuffles it randomly.
     * 
     * @param size the size of the n x n board
     */
    public Board(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("The board size must be at least 1.");
        }
        this.size = size;
        this.grid = new int[size][size];
        initializeAndShuffleBoard();
    }

    /**
     * Fills the board with exactly size amount of each color
     * and then randomizes their positions.
     */
    private void initializeAndShuffleBoard() {
        List<Integer> colors = new ArrayList<>();
        
        for (int colorId = 0; colorId < size; colorId++) {
            for (int i = 0; i < size; i++) {
                colors.add(colorId);
            }
        }
        
        do {
            Collections.shuffle(colors);
            int index = 0;
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    grid[row][col] = colors.get(index++);
                }
            }
        } while (isSolved());
    }
    /**
     * @return the size of the board
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the color ID at the specified position.
     * 
     * @param row the row index
     * @param col the column index
     * @return the color ID (0 to size-1)
     */
    public int getValue(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Position outside the board.");
        }
        return grid[row][col];
    }

    /**
     * Cyclically shifts the specified row.
     * 
     * @param rowIndex the index of the row to shift
     * @param shiftRight if true, shifts right; otherwise, shifts left
     */
    public void shiftRow(int rowIndex, boolean shiftRight) {
        if (rowIndex < 0 || rowIndex >= size) {
            throw new IllegalArgumentException("Row index outside the board.");
        }
        if (shiftRight) {
            int last = grid[rowIndex][size - 1];
            for (int col = size - 1; col > 0; col--) {
                grid[rowIndex][col] = grid[rowIndex][col - 1];
            }
            grid[rowIndex][0] = last;
        } else {
            int first = grid[rowIndex][0];
            for (int col = 0; col < size - 1; col++) {
                grid[rowIndex][col] = grid[rowIndex][col + 1];
            }
            grid[rowIndex][size - 1] = first;
        }
    }

    /**
     * Shifts the specified column.
     * 
     * @param colIndex the index of the column to shift
     * @param shiftDown if true, shifts down; otherwise, shifts up
     */
    public void shiftColumn(int colIndex, boolean shiftDown) {
        if (colIndex < 0 || colIndex >= size) {
            throw new IllegalArgumentException("Column index outside the board.");
        }
        if (shiftDown) {
            int bottom = grid[size - 1][colIndex];
            for (int row = size - 1; row > 0; row--) {
                grid[row][colIndex] = grid[row - 1][colIndex];
            }
            grid[0][colIndex] = bottom;
        } else {
            int top = grid[0][colIndex];
            for (int row = 0; row < size - 1; row++) {
                grid[row][colIndex] = grid[row + 1][colIndex];
            }
            grid[size - 1][colIndex] = top;
        }
    }

    /**
     * Checks if the board is solved.

     * 
     * @return true if the win condition is met
     */
    public boolean isSolved() {
        return checkRows() || checkColumns();
    }

    private boolean checkRows() {
        for (int row = 0; row < size; row++) {
            int firstColorInRow = grid[row][0];
            for (int col = 1; col < size; col++) {
                if (grid[row][col] != firstColorInRow) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkColumns() {
        for (int col = 0; col < size; col++) {
            int firstColorInCol = grid[0][col];
            for (int row = 1; row < size; row++) {
                if (grid[row][col] != firstColorInCol) {
                    return false;
                }
            }
        }
        return true;
    }
}

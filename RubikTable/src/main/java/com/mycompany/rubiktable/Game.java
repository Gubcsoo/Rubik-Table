package com.mycompany.rubiktable;

/**
 * The Game class manages the game state, tracks the number of steps, 
 * handles the user's moves (shifting rows and columns), and checks 
 * if the win condition has been met.
 */
public class Game {
    
    private int size;
    private Board board;
    private boolean over;
    private int steps;
    
    /**
     * Starts a new game with the specified board size.
     *
     * @param boardSize the size of the board (e.g., 2x2, 4x4, 6x6)
     */
    public Game(BoardSize boardSize) {
        newGame(boardSize.getSize()); 
    }
    
    /**
     * Restarts the game with the same board size.
     * This is called automatically when a game ends and a new one begins.
     */
    public void newGame() {
        newGame(size);
    }
    
    /**
     * Starts a new game with the given board size from the menu.
     * 
     * @param boardSize the chosen size
     */
    public void newGame(BoardSize boardSize) {
        newGame(boardSize.getSize());
    }
    
    /**
     * Initializes the game state, resets the step counter, 
     * and generates a new board with randomly distributed colors.
     *
     * @param size the size of the n x n board
     */
    private void newGame(int size) {
        this.size = size;
        this.board = new Board(size);
        this.over = false;
        this.steps = 0;
    }
    
    /**
     * Shifts the specified row.
     * 
     * @param rowIndex the index of the row to shift
     * @param shiftRight true to shift the row to the right, false for left
     */
    public void shiftRow(int rowIndex, boolean shiftRight) {
        if (over) {
            return;
        }
        board.shiftRow(rowIndex, shiftRight);
        steps++;
        checkWinCondition();
    }
    
    /**
     * Shifts the specified column.
     * 
     * @param colIndex the index of the column to shift
     * @param shiftDown true to shift the column down, false for up
     */
    public void shiftColumn(int colIndex, boolean shiftDown) {
        if (over) {
            return;
        }
        board.shiftColumn(colIndex, shiftDown);
        steps++;
        checkWinCondition();
    }
    
    /**
     * Checks if the board has reached the winning state 
     */
    private void checkWinCondition() {
        if (board.isSolved()) {
            over = true;
        }
    }
    
    /**
     * @return true if the game is over (won)
     */
    public boolean isOver() {
        return over;
    }
    
    /**
     * @return the number of steps taken by the player so far
     */
    public int getSteps() {
        return steps;
    }
    
    /**
     * @return the board object, used by the view to render the UI
     */
    public Board getBoard() {
        return board;
    }
}
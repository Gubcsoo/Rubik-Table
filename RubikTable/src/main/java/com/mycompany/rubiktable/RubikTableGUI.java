/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiktable;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

/**
 *
 * @author mihal
 */
/**
 * The view for the Rubik Table game.
 * It builds the UI, including the grid, the shift buttons, and the menu.
 */
public class RubikTableGUI {
    
    private static final Dimension BUTTON_SIZE = new Dimension(60, 60);
    private static final Dimension ARROW_SIZE = new Dimension(60, 20);
    
    private static final Color COLOR_WHITE = new Color(255, 255, 255);
    private static final Color COLOR_YELLOW = new Color(255, 213, 0);
    private static final Color COLOR_RED = new Color(183, 18, 52);
    private static final Color COLOR_ORANGE = new Color(255, 88, 0);
    private static final Color COLOR_GREEN = new Color(0, 155, 72);
    private static final Color COLOR_BLUE = new Color(0, 70, 173);
    private static final int GAP = 5;
    
    private final Game game;

    private final JFrame frame;
    private final JPanel boardPanel;
    private final JLabel statusLabel;
    
    private JButton[][] buttons;
    
    
    /**
     * Constructs the GUI and initializes the main window.
     * 
     * @param game the model of the game
     */
    public RubikTableGUI(Game game) {
        this.game = game;

        frame = new JFrame("Rubik's Table");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setJMenuBar(createMenuBar());

        boardPanel = new JPanel();
        statusLabel = new JLabel();
        statusLabel.setBorder(BorderFactory.createEmptyBorder(GAP, GAP, GAP, GAP));

        JPanel content = new JPanel(new BorderLayout());
        content.add(boardPanel, BorderLayout.CENTER);
        content.add(statusLabel, BorderLayout.SOUTH);
        frame.setContentPane(content);

        rebuildBoard();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    /**
     * Creates the menu bar with the "New Game" and "Exit" options.
     * 
     * @return the fully constructed JMenuBar
     */
    private JMenuBar createMenuBar() {
        JMenu newGameMenu = new JMenu("New Game");
        
        for (BoardSize size : BoardSize.values()) {
            JMenuItem sizeItem = new JMenuItem(size.toString());
            sizeItem.addActionListener(e -> newGame(size));
            newGameMenu.add(sizeItem);
        }

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> System.exit(0));

        JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_J);
        gameMenu.add(newGameMenu);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(gameMenu);
        return menuBar;
    }
    

    /**
     * Starts a new game with the selected board size and rebuilds the UI grid.
     * 
     * @param size the selected size of the board
     */
    private void newGame(BoardSize size) {
        game.newGame(size);
        rebuildBoard();
        frame.pack();
    }
    

    /**
     * Rebuilds the GUI grid. Uses a (size+2) x (size+2) layout to place 
     * shift buttons on the edges
     */
    private void rebuildBoard() {
        Board board = game.getBoard();
        int size = board.getSize();
        
        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(size + 2, size + 2, 2, 2));
        
        buttons = new JButton[size][size];
        
        for (int row = 0; row < size + 2; row++) {
            for (int col = 0; col < size + 2; col++) {
                
                if ((row == 0 || row == size + 1) && (col == 0 || col == size + 1)) {
                    boardPanel.add(new JLabel());
                } 
                else if (row == 0) {
                    JButton upBtn = new JButton("^");
                    int finalCol = col - 1;
                    upBtn.addActionListener(e -> shiftAndRefresh(finalCol, false, false));
                    boardPanel.add(upBtn);
                } 
                else if (row == size + 1) {
                    JButton downBtn = new JButton("v");
                    int finalCol = col - 1;
                    downBtn.addActionListener(e -> shiftAndRefresh(finalCol, true, false));
                    boardPanel.add(downBtn);
                } 
                else if (col == 0) {
                    JButton leftBtn = new JButton("<");
                    int finalRow = row - 1;
                    leftBtn.addActionListener(e -> shiftAndRefresh(finalRow, false, true));
                    boardPanel.add(leftBtn);
                } 
                else if (col == size + 1) {
                    JButton rightBtn = new JButton(">");
                    int finalRow = row - 1;
                    rightBtn.addActionListener(e -> shiftAndRefresh(finalRow, true, true));
                    boardPanel.add(rightBtn);
                } 
                else {
                    JButton colorBtn = new JButton();
                    colorBtn.setPreferredSize(BUTTON_SIZE);
                    colorBtn.setEnabled(false);
                    colorBtn.setOpaque(true);
                    colorBtn.setBorderPainted(false);
                    
                    buttons[row - 1][col - 1] = colorBtn;
                    boardPanel.add(colorBtn);
                }
            }
        }
        
        refreshAll();
        boardPanel.revalidate();
        boardPanel.repaint();
    }
    
    /**
     * Executes the shift operation 
     * @param index     the index of the row or column to be shifted
     * @param direction true for right/down, false for left/up
     * @param isRow     true if shifting a row, false if shifting a column
     */
    private void shiftAndRefresh(int index, boolean direction, boolean isRow) {
        if (game.isOver()) {
            return;
        }
        
        if (isRow) {
            game.shiftRow(index, direction);
        } else {
            game.shiftColumn(index, direction);
        }
        
        refreshAll();
        
        if (game.isOver()) {
            showResult();
            game.newGame(); 
            rebuildBoard();
        }
    }
    
    /**
     * Refreshes the colors of the grid and updates the status label.
     */
    private void refreshAll() {
        Board board = game.getBoard();
        int size = board.getSize();
        
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int colorId = board.getValue(row, col);
                buttons[row][col].setBackground(getColorForId(colorId));
            }
        }
        
        statusLabel.setText("Steps: " + game.getSteps());
    }
    
    /**
     * Maps an integer ID from the model to the corresponding Java Color.
     * 
     * @param id the color ID representing a specific color
     * @return the associated Color object for the UI
     */
    private Color getColorForId(int id) {
        return switch (id) {
            case 0 -> COLOR_WHITE;
            case 1 -> COLOR_YELLOW;
            case 2 -> COLOR_RED;
            case 3 -> COLOR_ORANGE;
            case 4 -> COLOR_GREEN;
            case 5 -> COLOR_BLUE;
            default -> Color.GRAY;
        };
    }
    
    /**
     * Shows a text when the game is won.
     */
    private void showResult() {
        JOptionPane.showMessageDialog(frame, 
                "Congratulations! You solved it in " + game.getSteps() + " steps.\nA new game will start.",
                "Game Over", 
                JOptionPane.INFORMATION_MESSAGE);
    }
}

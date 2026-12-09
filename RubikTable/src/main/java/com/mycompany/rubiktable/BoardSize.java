/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiktable;

/**
 *
 * @author mihal
 */
/**
 * The board is always an n x n square, so we only need to store one dimension.
 * The task specifies 2x2, 4x4, and 6x6 sizes.
 */
public enum BoardSize {

    SMALL(2),
    MEDIUM(4),
    LARGE(6);

    private final int size;

    BoardSize(int size) {
        this.size = size;
    }

    /**
     * @return the size of the board (n for an n x n board)
     */
    public int getSize() {
        return size;
    }

    /**
     * @return the formatted size for the menu, e.g., "4 × 4"
     */
    @Override
    public String toString() {
        return size + " × " + size;
    }
}

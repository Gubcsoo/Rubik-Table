/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rubiktable;

import javax.swing.SwingUtilities;

/**
 *
 * @author mihal
 */
/**
 * The entry point of the program.
 */
public class RubikTable {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RubikTableGUI(new Game(BoardSize.MEDIUM)));
    }
}

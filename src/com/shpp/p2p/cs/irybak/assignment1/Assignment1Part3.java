package com.shpp.p2p.cs.irybak.assignment1;

import com.shpp.p2p.cs.irybak.KarelClass;

public class Assignment1Part3 extends KarelClass {

    /**
     * It clears the map of beepers and builds a chessboard by traversing each cell once. At the end, it checks
     * its position and moves, if necessary, to the upper-right corner.
     */
    public void run() throws Exception {
        cleanMap();         // Cleaning the map of beepers.
        buildChess();       // Construction of a chessboard.
        moveToFinish();     // Install Karel in the southeast corner.
    }

    /**
     * If Karel is facing west, that means he is in the northwest corner, and he turns around and moves
     * toward the northeast corner.
     */
    private void moveToFinish() throws Exception {
        if (facingWest()) {
            turnAround();
            moveToWall();
        }
    }

    /**
     * Builds a chessboard by passing through each cell exactly once. The horizontal construction method is used.
     */
    private void buildChess() throws Exception {
        do {
            buildRowOfChess();          // Constructing a row on a chessboard.
            setPositionOnNextRow();     // Move to the next line (taking the desired position into account)
        } while (frontIsClear());
    }

    /** Sets Karel's preference regarding which square on the chessboard the next row should start from. */
    private void setPositionOnNextRow() throws Exception {
        // If the current row ends with a cell containing a beeper,
        // then the next row will end without a beeper (checkerboard pattern).
        if (northIsClear() && beepersPresent()) {
            swapLine();

            //If the current row ends on a cell without a beeper, then the next row will end with a beeper (checkerboard
            // pattern). To achieve this, Karel has been shifted.
        } else if (northIsClear() && noBeepersPresent()) {
            swapLine();
            setOneBeeperInCell();
            safeMove();
        }
    }

    /**
     * It places beepers every other cell in the current row. It leaves the first cell without a beeper.
     */
    private void buildRowOfChess() throws Exception {
        while (noBeepersPresent() && frontIsClear()) {
            move();
            putBeeper();
            safeMove();
        }
    }

    /** Returns Karel to the lower-left corner. Uses the path through the upper-left corner. */
    private void backToStart() throws Exception {
        turnToWest();
        moveToWall();
        turnToSouth();
        moveToWall();
    }

    /** Clears the map of beepers along the “snake” route. Karel clears the rows from the bottom up. */
    private void cleanMap() throws Exception {
        while (frontIsClear()) {
            cleanOneRow();              // Removing the beepers from the first row.

            // Taking into account the direction he was heading, he moves to the other row.
            if (facingEast()) {         // Check if the next row exists, if moving to the right.
                turnLeft();
                if (frontIsClear()) {
                    move();
                    turnLeft();
                }
            } else if (facingWest()) {   // Check if the next row exists, if the loop went to the left.
                turnRight();
                if (frontIsClear()) {
                    move();
                    turnRight();
                }
            }
        }
        backToStart();                  // Return to the starting position (southwest corner).
        turnToEast();                   // Return to the original direction of travel.
    }

    /** Removes all beepers from a single row. */
    private void cleanOneRow() throws Exception {
        cleanCell();                // Cleaning the first cell.
        while (frontIsClear()) {    // Clearing the other cells.
            safeMove();
            cleanCell();
        }
    }
}

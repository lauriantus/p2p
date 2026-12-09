package com.shpp.p2p.cs.irybak.assignment1;

import com.shpp.p2p.cs.irybak.KarelClass;

/**
 … each “column” (if we imagine we’re looking at a map from above and see a building with columns “drawn” by beepers)
 must form a complete unit and contain five (in the example given) pebbles (beepers). Keep in mind that Karel’s final
 position and the direction of his gaze aren’t important, but nevertheless, you need to consider the following:<br><br>

 - Karel starts in the southwest corner and is facing east, and his backpack is full of beepers;<br>
 - Columns are always located on the 1st, 5th, 9th rows, and so on; the last column will be right up against the edge
 of the level, and the distance between columns is always the same;<br>
 - There can be many columns, not just 4 as in the example. For instance, there might be only one column (a 1x8 grid);<br>
 - The top of a column is marked by a wall; do not assume that all columns are five blocks high, nor should you assume
 that all columns are the same height, though they always start from the “floor” at the same level;<br>
 - You cannot place beepers where they already exist.
 */
public class Assignment1Part1b extends KarelClass {

    /** Karel builds columns (with a three-cell interval between columns). He can build columns that extend through
     * walls (including non-standard walls) and accounts for a world where there is empty space behind
     * a column but no room for the next column. */
    public void run() throws Exception {
        turnLeft();                         //
        while (facingNorth()) {
            buildColumn();
            moveToColumn();
        }
    }

    private void moveToColumn() throws Exception {
            for (int i = 0; i < 4; i++) {
                if (frontIsClear() && rightIsBlocked()) {
                    move();
                    if (rightIsClear()) {
                        turnRight();
                        moveToWall();
                    }
                } else if (leftIsClear() && frontIsBlocked()){
                    turnLeft();
                    while (frontIsClear() && rightIsBlocked()) {
                        move();
                    }
                    turnRight();
                    if (frontIsClear()) {
                        move();
                    } else {
                        turnRight();
                    }
                }
            }
            turnLeft();
    }


}
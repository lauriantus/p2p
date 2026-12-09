package com.shpp.p2p.cs.irybak.assignment1;

import com.shpp.p2p.cs.irybak.KarelClass;

/**
 * … each “column” (if we imagine we’re looking at a map from above and see a building with columns “drawn” by beepers)
 * must form a complete unit and contain five (in the example given) pebbles (beepers). Keep in mind that Karel’s final
 * position and the direction of his gaze aren’t important, but nevertheless, you need to consider the following:
 * <p>
 * - Karel starts in the southwest corner and is facing east, and his backpack is full of beepers;
 * - Columns are always located on the 1st, 5th, 9th rows, and so on; the last column will be right up against the edge
 * of the level, and the distance between columns is always the same;
 * - There can be many columns, not just 4 as in the example. For instance, there might be only one column (a 1x8 grid);
 * - The top of a column is marked by a wall; do not assume that all columns are five blocks high, nor should you assume
 * that all columns are the same height, though they always start from the “floor” at the same level;
 * - You cannot place beepers where they already exist.
 */
public class Assignment1Part1 extends KarelClass {

    /**
     * It builds columns on every 1st, 5th, 9th, ... column, avoiding the obstacles that extend from the floor
     */
    public void run() throws Exception {
        buildColumn();              // Building the First Column
        while (frontIsClear()) {
            moveToNextColumn();     // Check if the next column exists and move to it
            buildColumn();          // Construction of a column
        }
        say("The end!");

    }

    /**
     Karel moves toward the next column, if there is one, avoiding obstacles.
     <br>If there are no more columns ahead, then Karel says that this is the end and turns his face downward.
     <br>If there is an obstacle ahead, Karel finds the top of the obstacle and takes one step forward.
     <br>If there is no obstacle, then Karel takes a step forward and moves down to the bottom (if Karel has moved
     forward and the obstacle on the right has disappeared).
     */
    private void moveToNextColumn() throws Exception {
        // Move to the next column, with or without obstacles
        for (int i = 0; i < 4; i++) {
            // Take a step forward if there is an obstacle ahead (going around it)
            if (frontIsBlocked()) {
                turnLeft();         // Turn to go around an obstacle
                while (frontIsClear() && rightIsBlocked()) {
                    move();         // Move north (until the obstacle on the right disappears)
                }
                turnRight();        // Return to the standard direction of travel
                move();
            } else {
                move();
                /* If it is possible to descend to the lower levels after taking a step forward, then the descent is performed */
                if (rightIsClear()) {
                    turnRight();    // Downward turn
                    moveToWall();   // Movement to the lowest accessible level
                    turnLeft();     // Return to the standard direction
                }
            }
        }
    }

}
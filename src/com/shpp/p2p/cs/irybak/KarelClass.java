package com.shpp.p2p.cs.irybak;

import com.shpp.karel.KarelTheRobot;

public class KarelClass extends KarelTheRobot {

    /** Karel turns around and then moves forward as long as there are no obstacles in his path. */
    public void moveBackToWall() throws Exception {
        turnAround();
        moveToWall();
    }

    /** Karel moves forward as long as there are no obstacles in his path. */
    public void moveToWall() throws Exception {
        while (frontIsClear()) {        // Move toward the wall.
            move();
        }
    }

    /** Karel turns around. */
    public void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }

    /** Karel moves one cell forward, provided there are no obstacles in his way. */
    public void safeMove() throws Exception {
        if (frontIsClear()) {
            move();
        }
    }

    /** Karel turns Right */
    public void turnRight() throws Exception {
        turnLeft();
        turnAround();
    }

    /** Karel set one beeper in the cell.*/
    public void setOneBeeperInCell() throws Exception {
        if (noBeepersPresent()) {       // If there are no beepers, put one beeper
            putBeeper();
        } else {
            // If there are any beepers present, it removes all the beepers from the cell and puts that one thing there.
            cleanCell();
            putBeeper();
        }
    }

    /** build column and back to start position(in down) and start face position(to East) */
    public void buildColumn() throws Exception {
        turnLeft();
        // Karel places the beepers in the current column where they are missing.
        if (facingNorth()) {
            while (frontIsClear()) {
                setOneBeeperInCell();
                move();
            }
        setOneBeeperInCell();   // Verifying whether the final beeper of the column needs to be completed.
        moveBackToWall();       // Karel returns to the back of the line.
        turnLeft();             // Karel returns to a state of readiness to search for a new column.
        }
    }

    /** It moves as long as there are beepers in the cell with Karel and there is room to move forward. */
    public void moveWhileBeepersPresent() throws Exception {
        while(frontIsClear() && beepersPresent()) {
            move();
        }
    }

    /** Removes all beepers from the current cell. */
    public void cleanCell() throws Exception {
        while (beepersPresent()) {
            pickBeeper();
        }
    }

    /** Changes to the top row while changing direction (for “snake-style” movement). */
    public void swapLine() throws Exception {
        turnToNorth();
        move();
        turnToCorrectSide();
    }

    /** The correct position is to stand with your back against a wall, facing horizontally (toward the west or east). */
    public void turnToCorrectSide() throws Exception {
        // Karel checks which side is clear and turns in that direction.
        if (eastIsClear()) {
            turnToEast();
        } else if (westIsClear()) {
            turnToWest();
        }
    }

    public void turnToEast() throws Exception {
        while (notFacingEast()) {
            turnLeft();
        }
    }

    public void turnToNorth() throws Exception {
        while (notFacingNorth()) {
            turnLeft();
        }
    }

    public void turnToWest() throws Exception {
        while (notFacingWest()) {
            turnLeft();
        }
    }

    public void turnToSouth() throws Exception {
        while (notFacingSouth()) {
            turnLeft();
        }
    }

    public boolean westIsClear() throws Exception {
        if (facingWest()) {
            return frontIsClear();
        } else if (facingSouth()) {
            return rightIsClear();
        } else if (facingNorth()) {
            return leftIsClear();
        } else {
            turnAround();
            if (frontIsClear()) {
                turnAround();
                return true;
            } else {
                turnAround();
                return false;
            }
        }
    }

    public boolean eastIsClear() throws Exception {
        if (facingEast()) {
            return frontIsClear();
        } else if (facingSouth()) {
            return leftIsClear();
        } else if (facingNorth()) {
            return rightIsClear();
        } else {
            turnAround();
            if (frontIsClear()) {
                turnAround();
                return true;
            } else {
                turnAround();
                return false;
            }
        }
    }

    public boolean northIsClear() throws Exception {
        if (facingEast()) {
            return leftIsClear();
        } else if (facingWest()) {
            return rightIsClear();
        } else if (facingNorth()) {
            return frontIsClear();
        } else {
            turnAround();
            if (frontIsClear()) {
                turnAround();
                return true;
            } else {
                turnAround();
                return false;
            }
        }
    }
}

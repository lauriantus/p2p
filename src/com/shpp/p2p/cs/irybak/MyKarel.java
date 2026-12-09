package com.shpp.p2p.cs.irybak;

import com.shpp.karel.KarelTheRobot;

/**
 The task is to write an algorithm that directs Karel to move toward an object, pick up the object,
 and return it to its original location. The restriction is that only three methods may be used in the "run" method.
 */
public class MyKarel extends KarelTheRobot {

    /** 3 methods for task (move to beeper, pick beeper and back beeper) */
    public void run() throws Exception {
        moveToWall();   // move to Beeper
        pickBeeper();   // pick Beeper
        moveBackToWall();  // back to start position
    }

    /** Karel turns around and then moves forward as long as there are no obstacles in his path. */
    public void moveBackToWall() throws Exception {
        turnAround();
        moveToWall();
    }

    /** Karel moves forward as long as there are no obstacles in his path. */
    public void moveToWall() throws Exception {
        while (frontIsClear()) {
            move();
        }
    }

    /** Karel turns around. */
    public void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }
}
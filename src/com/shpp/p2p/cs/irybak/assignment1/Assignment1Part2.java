package com.shpp.p2p.cs.irybak.assignment1;

import com.shpp.p2p.cs.irybak.KarelClass;

/** <br>Algorithmic Problem: Please program Karel to find the center of the southern lane (he starts out on that lane).
 <br>The final state of the level should have
 a single beeper in the center of the southern strip. Karel can scatter additional beepers, but he must collect them
 before he considers the task complete.
 <ul>When solving this problem, you should assume the following facts about the world:

 <li>Karel starts in the southwest corner and is facing east; his backpack is full of beepers;</li>
 <li>There are no beepers or walls in the world;</li>
 <li>The world may not be square, but it is at least as tall as it is wide.</li></ul>

 <ul>Your program may, in principle, handle the following:

 <li>If the width of the world is odd, Karel must place a beeper in the center cell; otherwise, he must place it in one
 of the two central cells;</li>
 <li>It doesn’t matter which way Karel is facing after he finishes his run.</li></ul>*/
public class Assignment1Part2 extends KarelClass {

    /** Determines the center using a recursive method. It splits the beepers into a sequence and uses them to
        determine the distance by removing them one by one from either side of the sequence. */
    public void run() throws Exception {
        buildLine();            // Creates startup beeps to determine the center.
        moveToCenter();         // Move Karel to the center of the row.
        setOneBeeperInCell();   // Setting the final beeper (center mark).
    }

    /** Places beepers in the current row (except for the outer cells). */
    private void buildLine() throws Exception {
        while (frontIsClear()) {
            move();                 // Initial movement (so as not to place the beeper in this cell).
            if (frontIsClear()) {   // It sounds the beeper if this is not the last cell.
                putBeeper();
            }
        }
        turnAround();               // Karel turns away from the wall (ready to find the center).
    }

    /** Karel moves from a cell containing a beeper to a cell containing a beeper on the opposite side.
        At the same time, he removes one beeper at a time from the outermost cells of that row (on both sides).
        When there are no beepers left, this means that Karel is in the center. Recursion is used to make the method
        easier to implement. */
    private void moveToCenter() throws Exception {
        if (frontIsClear()) {
            move();                     // Move to the starting position with the beeper.
            moveWhileBeepersPresent();  // Move to a location where there are no beepers (counting method).
            turnAround();               // A spread for further calculation.
            move();                     // Movement toward the cell with the beeper.

            /* Removes the beeper from the cell. Repeats the entire algorithm of this method until the center
            is determined. If there is no beeper, it means that Karel is at the center.*/
            if(beepersPresent()) {
                pickBeeper();
                moveToCenter();
            }
        }
    }

}
package com.shpp.p2p.cs.irybak.assignment1;

import com.shpp.p2p.cs.irybak.KarelClass;

/**
 … each “column” (if we imagine we’re looking at a map from above and see a building with columns “drawn” by beepers)
 must form a complete unit and contain five (in the example given) pebbles (beepers). Keep in mind that Karel’s final
 position and the direction of his gaze aren’t important, but nevertheless, you need to consider the following:

 - Karel starts in the southwest corner and is facing east, and his backpack is full of beepers;
 - Columns are always located on the 1st, 5th, 9th rows, and so on; the last column will be right up against the edge
    of the level, and the distance between columns is always the same;
 - There can be many columns, not just 4 as in the example. For instance, there might be only one column (a 1x8 grid);
 - The top of a column is marked by a wall; do not assume that all columns are five blocks high, nor should you assume
 that all columns are the same height, though they always start from the “floor” at the same level;
 - You cannot place beepers where they already exist.
 */
public class Assignment1Part1EXTRA extends KarelClass {

    /** Будує колони обходячи складні перешкоди із стін та враховує нестандартні світи */
    public void run() throws Exception {
        buildColumn();                  // будує колону біперами де потрібно
        while (frontIsClear()) {        // продовжує побудову колон, якщо немає перешкоди поряд із низом побудованої колони
            moveToColumn();             // перехід до наступної колони
            buildColumn();              // побудова колони після приходу до неї
        }
    }

    /** Рухається до наступної колони обходячи перешкоди. Якщо колона побудована фінальна, тоді Карел розвернеться вниз */
    private void moveToColumn() throws Exception {
        for (int i = 0; i < 4; i++) {   // Інтервал враховує умови завдання(кожен 1, 5, 9 .... стовпець є колоною із біперів)

            // Перший крок - або рух, або закінчення пошуку колон(за умовою завдання).
            if (frontIsClear()) {
                move();
            } else {
                turnRight();
                say("The end");
            }

            // якщо після першого кроку є перешкода, Карел починає шукати наступну колону
            if (i < 1 && frontIsBlocked()) {
                findColumn();
                pickBeeper();
                i = 2;
            } else if (i == 1 && frontIsBlocked()) {
                findColumn();
                i = 3;
            }
        }
    }


    private void findColumn() throws Exception {
        turnLeft();
        findColumnFirstMethod();
        if (!beepersPresent()){
            moveBackToWall();
            turnRight();
            for (int i = 0; i < 2; i++) {
                safeMove();
            }
            turnRight();
            findColumnSecondMethod();
        }
    }

    private void findColumnSecondMethod() throws Exception {
        while (frontIsClear() && facingNorth()) {
            move();
            if (rightIsClear()) {
                turnRight();
                for (int i = 0; i < 4 && frontIsClear(); i++) {
                    move();
                    if (frontIsBlocked() && i == 1) {
                        turnRight();
                        moveToWall();
                        turnAround();
                        findColumnFirstMethod();
                        i = 4;
                    }
                    if (frontIsBlocked() && i == 0) {
                        turnAround();
                        move();
                        turnRight();
                        i = 4;
                    }
                    if (i == 3) {
                        backToDownOfColumn();
                    }
                }
            }
        }
    }

    private void backToDownOfColumn() throws Exception {
        turnRight();
        moveToWall();
        setOneBeeperInCell();
        turnLeft();
    }

    private void findColumnFirstMethod() throws Exception {
        while (frontIsClear() && !beepersPresent()) {
            if (rightIsBlocked()) {
                move();
            }
            if (rightIsClear()) {
                turnRight();
                for (int i = 0; i < 2; i++) {
                    move();
                }
                backToDownOfColumn();
            }
        }
    }

    /** build column and back to start position(in down) and start face position(to East) */
    public void buildColumn() throws Exception {
        if (facingEast()) {
            turnLeft();
            while (frontIsClear()) {
                setOneBeeperInCell();
                move();
            }
            setOneBeeperInCell();
            moveBackToWall();
            turnLeft();
        }
    }


}
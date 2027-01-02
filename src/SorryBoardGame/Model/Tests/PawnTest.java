package SorryBoardGame.Model.Tests;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.SimpleSquare;
import SorryBoardGame.Model.Square.Square;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.*;

import static SorryBoardGame.Model.Resources.RED;
import static SorryBoardGame.Model.Resources.YELLOW;

class PawnTest {

    @Test
    void getPosition() {
        Pawn p = new Pawn(RED, null, "pawn", 0);
        Assertions.assertEquals(0, p.getPosition(), "getPosition() Method test");
    }

    @Test
    void setExactPosition() {
        Pawn p = new Pawn(RED, null, "pawn", 0);
        p.setExactPosition(60);
        Assertions.assertEquals(60, p.getPosition(), "getPosition() Method test");
    }

    @Test
    void setPosition() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        Pawn p = players[0].getPawn(0);
        p.setExactPosition(31);                                                 //Right before the yellow safetyZone
        boolean flag = p.setPosition(10, board);                         //Impossible move
        Assertions.assertFalse(flag, "setPosition() Method test");
    }

    @Test
    void getSafetyPosition() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Assertions.assertEquals(5, p.getSafetyPosition(), "getSafetyPosition() Method test");
    }

    @Test
    void setCurrSquare() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Square square = new SimpleSquare(null, 10);
        p.setCurrSquare(square);
        Assertions.assertEquals(square, p.getCurrSquare(), "setCurrSquare() Method test");
    }

    @Test
    void getCurrSquare() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Assertions.assertNull(p.getCurrSquare(), "getCurrSquare() Method test");
    }

    @Test
    void setColor() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        p.setColor(YELLOW);
        Assertions.assertEquals(YELLOW, p.getColor(), "setColor() Method test");
    }

    @Test
    void getColor() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Assertions.assertEquals(RED, p.getColor(), "getColor() Method test");
    }

    @Test
    void getName() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Assertions.assertEquals("pawn", p.getName(), "getName() Method test");
    }

    @Test
    void setStatus() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        p.setStatus(true);
        Assertions.assertTrue(p.getStatus(), "setStatus() Method test");
    }

    @Test
    void getStatus() {
        Pawn p = new Pawn(RED, null, "pawn", 5);
        Assertions.assertFalse(p.getStatus(), "getStatus() Method test");       //Pawns always start at inActive state
    }
}
package SorryBoardGame.Model.Tests;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.*;

import static SorryBoardGame.Model.Resources.*;

class PlayerTest {

    @Test
    void setColor() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        players[0].setColor(GREEN);
        players[1].setColor(BLUE);
        Assertions.assertEquals(GREEN, players[0].getColor(), "setColor() Method Test");
        Assertions.assertEquals(BLUE, players[1].getColor(), "setColor() Method Test");
    }

    @Test
    void getColor() {
        Board board = new Board("name1", "name2");
        Assertions.assertEquals(YELLOW, board.getPlayers()[0].getColor(), "getColor() Method Test");
        Assertions.assertEquals(RED, board.getPlayers()[1].getColor(), "getColor() Method Test");
    }

    @Test
    void getName() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        Assertions.assertEquals("name1", players[0].getName(), "getName() Method Test");
        Assertions.assertEquals("name2", players[1].getName(), "getName() Method Test");
    }

    @Test
    void setName() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        players[0].setName("newName1");
        players[1].setName("newName2");
        Assertions.assertEquals("newName1", players[0].getName(), "setName() Method Test");
        Assertions.assertEquals("newName2", players[1].getName(), "setName() Method Test");
    }

    @Test
    void getPawn() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        Assertions.assertEquals("Pawn1", players[0].getPawn(0).getName(), "getPawn(i) Method Test");
        Assertions.assertEquals("Pawn2", players[0].getPawn(1).getName(), "getPawn(i) Method Test");
        Assertions.assertEquals("Pawn1", players[1].getPawn(0).getName(), "getPawn(i) Method Test");
        Assertions.assertEquals("Pawn2", players[1].getPawn(1).getName(), "getPawn(i) Method Test");
    }

    @Test
    void getPawns() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        Pawn[] pawns1 = players[0].getPawns();
        Pawn[] pawns2 = players[1].getPawns();
        Assertions.assertEquals("Pawn1", pawns1[0].getName(), "getPawns() Method Test");
        Assertions.assertEquals("Pawn2", pawns1[1].getName(), "getPawns() Method Test");
        Assertions.assertEquals("Pawn1", pawns2[0].getName(), "getPawns() Method Test");
        Assertions.assertEquals("Pawn2", pawns2[1].getName(), "getPawns() Method Test");
    }
}
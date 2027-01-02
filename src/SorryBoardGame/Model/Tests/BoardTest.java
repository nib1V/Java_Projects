package SorryBoardGame.Model.Tests;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.StartSquare;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.*;

class BoardTest {

    @Test
    void getStart() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        StartSquare redStart = board.getRedStart();
        StartSquare yellowStart = board.getYellowStart();
        Assertions.assertEquals(yellowStart, board.getStart(players[0]), "getStart() Method Test");
        Assertions.assertEquals(redStart, board.getStart(players[1]), "getStart() Method Test");
    }

    @Test
    void getPlayers() {
        Board board = new Board("name1", "name2");
        Player[] players = board.getPlayers();
        Assertions.assertEquals("name1", players[0].getName(), "getPlayers() Method Test");
        Assertions.assertEquals("name2", players[1].getName(), "getPlayers() Method Test");
    }
}
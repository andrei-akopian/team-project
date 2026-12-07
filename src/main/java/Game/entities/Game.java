package Game.entities;

import Game.entities.GameMemento.Caretaker;

import java.util.ArrayList;

public class Game {
    private int turn;
    private Board board;
    private Caretaker caretaker;

    public Game() {
        caretaker = new Caretaker();
        board = new Board();
        turn = 1;
    }

    public int getTurn() {
        return turn;
    }

    public void playerInput(int r, int c) {
        caretaker.save(this); // save previous board state

        board.makeMove(r, c , turn);
        flipTurn();
    }

    private void flipTurn() {
        if (turn == 1) {
            turn = 2;
        } else if (turn == 2) {
            turn = 1;
        }
    }

    public int[] undo() {
        ArrayList<int[]> moveHistory = board.getMoveHistory();
        int[] undoneMove = moveHistory.isEmpty() ? null : moveHistory.get(moveHistory.size() - 1);
        caretaker.undo(this);
        return undoneMove;
    }

    public void restore(Board board, int turn) {
        this.board = board;
        this.turn = turn;
    }

    public int getWinner() {
        return board.getWinner();
    }

    public Board getBoard() {
        return board.copy();
    }
}
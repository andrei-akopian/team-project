package Game.entities;

import Game.entities.GameMomento.Caretaker;
import Game.entities.GameMomento.Momento;
import Game.use_cases.Move;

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

    public void playerInput(Move move) {
        caretaker.save(this); // save previous board state

        board.makeMove(move, turn);
        flipTurn();
    }

    private void flipTurn() {
        if (turn == 1) {
            turn = 2;
        } else if (turn == 2) {
            turn = 1;
        }
    }

    public Move undo() {
        caretaker.undo(this);
        return null;
    }

    public void restore(Momento momento) {
        this.board = momento.getBoard();
        this.turn = momento.getTurn();
    }

    public int getWinner() {
        return board.getWinner();
    }

    public Board getBoard() {
        return board.copy();
    }
}
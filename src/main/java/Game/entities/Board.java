package Game.entities;

import Menus.AppConfig;

import java.util.ArrayList;

public class Board {
    public final int BOARD_SIZE = AppConfig.getInt("board_size");
    public final int WIN_THRESHOLD = AppConfig.getInt("win_threshold");
    private final int[][] boardState;
    private int winner = 0;
    private ArrayList<int[]> moves;
    /*
    0 is no player / empty tile
    1 means there is a player 1 stone at that tile, 2 means there is a player 2 stone at that tile.
    */

    public Board() {
        winner = 0;
        moves = new ArrayList<>();
        boardState = new int[BOARD_SIZE][BOARD_SIZE];
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                boardState[row][column] = 0;
            }
        }
    }

    public boolean inBounds(int row, int column) {
        return (0 <= row && row < BOARD_SIZE && 0 <= column && column < BOARD_SIZE);
    }

    public int getWinner() {
        return winner;
    }

    public int getTile(int row, int column) {
        return boardState[row][column];
    }

    public boolean tileIsEmpty(int row, int column) {
        return boardState[row][column] == 0;
    }

    public boolean hasEmptyTiles() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                if (boardState[row][column] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isDraw() {
        return !hasEmptyTiles() && getWinner() == 0;
    }

    public boolean makeMove(int r, int c, int player) {
        if (player != 1 && player != 2) {
            return false;
        }
        if (!inBounds(r, c)) {
            return false;
        }
        if (boardState[r][c] != 0) {
            return false;
        }
        boardState[r][c] = player;
        if (checkWin(r, c, player)) {
            winner = player;
        }
        moves.add(new int[]{r,c});
        return true;
    }

    /**
     * @param row    the players last move
     * @param column the players last move's column
     * @param player the player
     * @return whether player has a winning combination with the specified tile.
     */
    public boolean checkWin(int row, int column, int player) {
        if (checkDirection(row, column, 0, 1, player) ||
                checkDirection(row, column, 1, 0, player) ||
                checkDirection(row, column, 1, 1, player) ||
                checkDirection(row, column, -1, 1, player)) {
            return true;
        }
        return false;
    }

    public boolean checkDirection(int row, int column, int dx, int dy, int player) {
        int counter = 0;
        int max = 0;
        for (int i = -WIN_THRESHOLD; i <= WIN_THRESHOLD; i++) {
            if (inBounds(row + i * dx, column + i * dy)) {
                if (boardState[row + i * dx][column + i * dy] == player) {
                    counter++;
                } else {
                    counter = 0;
                }
            }
            if (counter > max) {
                max = counter;
            }
        }
        return max == WIN_THRESHOLD;
    }

    public int[] undo() {
        if (!moves.isEmpty()) {
            int[] lastmove = moves.removeLast();
            winner = 0;
            boardState[lastmove[0]][lastmove[1]] = 0;
            return lastmove;
        }
        return null;
    }

    /**
     * @return return a copy of move history (mutability safe)
     */
    public ArrayList<int[]> getMoveHistory() {
        ArrayList<int[]> moves_copy = new ArrayList<>();
        for (int[] move : moves) {
            moves_copy.add(move.clone());
        }
        return moves_copy;
    }

    public Board copy() {
        Board newboard = new Board();
        newboard.winner = winner;
        newboard.moves = getMoveHistory();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                newboard.boardState[row][column] = boardState[row][column];
            }
        }
        return newboard;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for  (int row = 0; row < BOARD_SIZE; row++) {
            for  (int column = 0; column < BOARD_SIZE; column++) {
                sb.append(boardState[row][column]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

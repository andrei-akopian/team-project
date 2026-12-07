package Game.entities.Bot;

import Game.entities.Board;

import java.security.SecureRandom;

public class RandomBot extends BaseBot {
    public RandomBot(int playerid) {
        super(playerid);
    }

    @Override
    public int[] calculateMove(Board board) {
        int[] candidate = randomMove(board.BOARD_SIZE);
        while (board.getTile(candidate[0], candidate[1]) != 0) {
            candidate = randomMove(board.BOARD_SIZE);
        }
        return candidate;
    }

    private static int randomInt(int min, int max) {
        return new SecureRandom().nextInt(max - min) + min;
    }

    private static int[] randomMove(int board_size) {
        int row = randomInt(0, board_size);
        int column = randomInt(0, board_size);
        return new int[]{row, column};
    }
}

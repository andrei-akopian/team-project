package Game.interface_adapters;

import Game.use_cases.GameOutputBoundary;
import Game.use_cases.GameOutputData;

import java.awt.Color;

public class GamePresenter implements GameOutputBoundary {

    private final GameViewModel gameViewModel;

    public GamePresenter(GameViewModel gameViewModel) {
        this.gameViewModel = gameViewModel;
    }

    @Override
    public void prepareView(GameOutputData response) {
        Color color;
        Color bgcolor;
        if (response.getPlayer() == 0) {
            color = new Color(255, 228, 163);
            bgcolor = (gameViewModel.getColor() != Color.WHITE) ? Color.WHITE : new Color(60, 60, 60);
        } else {
            color = (response.getPlayer() == 1) ? Color.BLACK : Color.WHITE;
            bgcolor = (response.getPlayer() != 1) ? new Color(60, 60, 60) : Color.WHITE;
        }

        String message;
        if (response.getWinner() != 0) {
            message = "Player " + response.getWinner() + " wins!";
        } else {
            message = "";
        }

        gameViewModel.setMoveResult(
                response.getRow(),
                response.getColumn(),
                response.getPlayer(),
                color,
                bgcolor,
                response.getWinner(),
                message
        );
        gameViewModel.updateBoard();
    }
}
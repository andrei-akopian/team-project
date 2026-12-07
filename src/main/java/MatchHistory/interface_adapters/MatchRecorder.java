package MatchHistory.interface_adapters;

import Game.interface_adapters.GameViewModel;
import Game.use_cases.Move;
import MatchHistory.entities.Match;
import MatchHistory.use_cases.MatchHistoryDataAccessInterface;
import Menus.GameViewModelListener;
import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import java.util.ArrayList;
import java.util.List;

public class MatchRecorder implements GameViewModelListener {
    private final MatchHistoryDataAccessInterface dataAccess;
    private final LoginViewModel loginViewModel;
    private final String gameMode;
    private final String player2Name;
    private final List<Move> moves = new ArrayList<>();
    private boolean saved = false;

    public MatchRecorder(MatchHistoryDataAccessInterface dataAccess,
                         LoginViewModel loginViewModel, String gameMode, String player2Name) {
        this.dataAccess = dataAccess;
        this.loginViewModel = loginViewModel;
        this.gameMode = gameMode;
        this.player2Name = player2Name;
    }

    @Override
    public void onBoardUpdated(GameViewModel gameViewModel) {
        if (saved) {
            return;
        }
        if (gameViewModel.getPlayer() == 0) {
            if (!moves.isEmpty()) {
                moves.remove(moves.size() - 1);
            }
            return;
        }
        moves.add(new Move(gameViewModel.getRow(), gameViewModel.getColumn()));
        if (gameViewModel.getWinner() != 0) {
            save(gameViewModel.getWinner());
        }
    }

    private void save(int winner) {
        saved = true;
        LoginState login = loginViewModel.getState();
        if (!login.isLoggedIn()) {
            return;
        }
        String username = login.getUsername();
        try {
            String matchNum = String.valueOf(dataAccess.getMatches(username).size() + 1);
            String result = (winner == 1 ? username : player2Name) + " won";
            dataAccess.saveMatch(username,
                    new Match(matchNum, gameMode, result, username, player2Name, moves));
        }
        catch (RuntimeException e) {
            System.out.println("Could not save match: " + e.getMessage());
        }
    }
}
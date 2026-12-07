package MatchHistory.interface_adapters.replay;

import Game.use_cases.Move;
import java.util.ArrayList;
import java.util.List;

public class ReplayState {
    private String matchNum = "";
    private List<Move> moves = new ArrayList<>();
    private int step = 0;
    private int totalMoves = 0;
    private String error = "";

    public String getMatchNum() {
        return matchNum;
    }

    public void setMatchNum(String matchNum) {
        this.matchNum = matchNum;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = new ArrayList<>(moves);
    }

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public int getTotalMoves() {
        return totalMoves;
    }

    public void setTotalMoves(int totalMoves) {
        this.totalMoves = totalMoves;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}

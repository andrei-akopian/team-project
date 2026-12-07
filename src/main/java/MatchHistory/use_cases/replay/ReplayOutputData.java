package MatchHistory.use_cases.replay;

import Game.use_cases.Move;
import java.util.List;

public record ReplayOutputData(String matchNum, List<Move> movesShown, int step, int totalSteps) { }

package MatchHistory.use_cases;

import MatchHistory.entities.Match;
import java.util.List;

public interface MatchHistoryDataAccessInterface {
    List<Match> getMatches(String username);
    Match getMatch(String username, String matchNum);
    void saveMatch(String username, Match match);
}

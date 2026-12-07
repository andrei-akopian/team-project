package MatchHistory.data_access;

import Game.use_cases.Move;
import MatchHistory.entities.Match;
import MatchHistory.use_cases.MatchHistoryDataAccessInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import data_access.LocalJsonStorage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/** Reads and writes a player's match history through the shared local JSON storage. */
public class JsonMatchHistoryDAO implements MatchHistoryDataAccessInterface {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private final LocalJsonStorage storage;

    /** Plain shape of one saved match; Jackson converts it to and from JSON. */
    private static class MatchData {
        public String matchNum;
        public String gameMode;
        public String result;
        public String player1;
        public String player2;
        public List<int[]> moves = new ArrayList<>();
    }

    /** Uses the default replay directory in the user's home directory. */
    public JsonMatchHistoryDAO() {
        this(new LocalJsonStorage());
    }

    /**
     * Uses the supplied storage.
     * @param storage local JSON storage that owns the account folders
     */
    public JsonMatchHistoryDAO(LocalJsonStorage storage) {
        this.storage = storage;
    }

    /** {@inheritDoc} */
    @Override
    public List<Match> getMatches(String username) {
        if (username == null || username.trim().isEmpty()) {
            return List.of();
        }
        Path directory = storage.getAccountDirectory(username);
        if (!Files.isDirectory(directory)) {
            return List.of();
        }
        try (Stream<Path> files = Files.list(directory)) {
            return files
                    .filter(path -> path.toString().endsWith(".json"))
                    .sorted(Comparator.comparingLong(path -> path.toFile().lastModified()))
                    .map(JsonMatchHistoryDAO::readMatch)
                    .filter(Objects::nonNull)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read match history", e);
        }
    }

    /** {@inheritDoc} */
    @Override
    public Match getMatch(String username, String matchNum) {
        return getMatches(username).stream()
                .filter(match -> match.getMatchNum().equals(matchNum))
                .findFirst()
                .orElse(null);
    }

    /** {@inheritDoc} */
    @Override
    public void saveMatch(String username, Match match) {
        MatchData data = new MatchData();
        data.matchNum = match.getMatchNum();
        data.gameMode = match.getGameMode();
        data.result = match.getResult();
        data.player1 = match.getPlayer1();
        data.player2 = match.getPlayer2();
        for (Move move : match.getMoves()) {
            data.moves.add(new int[] {move.row, move.column});
        }
        try {
            storage.save(username, MAPPER.writeValueAsString(data));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save match", e);
        }
    }

    private static Match readMatch(Path path) {
        try {
            MatchData data = MAPPER.readValue(path.toFile(), MatchData.class);
            List<Move> moves = new ArrayList<>();
            for (int[] pair : data.moves) {
                moves.add(new Move(pair[0], pair[1]));
            }
            return new Match(data.matchNum, data.gameMode, data.result,
                    data.player1, data.player2, moves);
        } catch (IOException | RuntimeException e) {
            return null; // skip unreadable or differently-formatted files
        }
    }
}
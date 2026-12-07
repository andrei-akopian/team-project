package Game.entities.Bot;
import java.util.Map;
import java.util.function.Function;

public class BotFactory {
  public final Map<String, Function<Integer, Bot>> factories = Map.of(
          "Easy", RandomBot::new,
          "Medium", ReactiveBot::new,
          "Hard", StrategicBot::new
  );
  public BotFactory() { }

  public Bot build(String difficutlyLevel, int playerid) {
    return factories.get(difficutlyLevel).apply(playerid);
  }
}

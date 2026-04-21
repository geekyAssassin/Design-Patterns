package application.state;

import application.Game;
import application.player.Player;

public interface GameState {
    void handleMove(Game game, Player player, int row, int col);
}

package application.state;

import application.Game;
import application.exception.InvalidMoveException;
import application.player.Player;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("draw")
public class DrawState implements GameState {
    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        throw new InvalidMoveException("Game is over . It's a draw !!!");
    }
}

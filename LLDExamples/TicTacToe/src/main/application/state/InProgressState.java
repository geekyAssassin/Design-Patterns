package application.state;

import application.Game;
import application.GameStatus;
import application.board.Symbol;
import application.player.Player;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("inProgress")
public class InProgressState implements GameState{
    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        if(game.getCurrentPlayer() != player) {
            throw new IllegalArgumentException("It's not " + player.getName() + "'s turn.");
        }

        game.getTicTacToeBoard().placeSymbol(row, col, player.getSymbol());
        if (game.checkWinner(player)) {
            game.setWinner(player);
            game.setStatus(player.getSymbol() == Symbol.X ? GameStatus.WINNER_X : GameStatus.WINNER_O);
            game.setState(new WinnerState());
        } else if (game.getTicTacToeBoard().isFull()) {
            game.setStatus(GameStatus.DRAW);
            game.setState(new DrawState());
        } else {
            game.switchPlayer();
        }
    }
}

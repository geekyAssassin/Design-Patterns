package application.strategy;

import application.board.TicTacToeBoard;
import application.player.Player;

public interface WinningStrategy {
    boolean checkWinner(TicTacToeBoard board, Player player);
}

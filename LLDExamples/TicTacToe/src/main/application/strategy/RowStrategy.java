package application.strategy;

import application.board.TicTacToeBoard;
import application.player.Player;
import org.springframework.stereotype.Component;

@Component
public class RowStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(TicTacToeBoard board, Player player) {
        for (int row = 0; row < board.getSize(); row++) {
            boolean rowWin = true;
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getCell(row, col).getSymbol() != player.getSymbol()) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }
        return false;
    }
}

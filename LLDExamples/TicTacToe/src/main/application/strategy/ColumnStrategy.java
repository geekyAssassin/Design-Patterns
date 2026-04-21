package application.strategy;

import application.board.TicTacToeBoard;
import application.player.Player;
import org.springframework.stereotype.Component;

@Component
public class ColumnStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(TicTacToeBoard board, Player player) {
        for (int col = 0; col < board.getSize(); col++) {
            boolean colWin = true;
            for (int row = 0; row < board.getSize(); row++) {
                if (board.getCell(row, col).getSymbol() != player.getSymbol()) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }
        return false;
    }
}

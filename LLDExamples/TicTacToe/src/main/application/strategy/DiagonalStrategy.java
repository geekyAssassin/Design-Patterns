package application.strategy;

import application.board.TicTacToeBoard;
import application.player.Player;
import org.springframework.stereotype.Component;

@Component
public class DiagonalStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(TicTacToeBoard board, Player player) {
        boolean mainDiagnalWin = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getCell(i, i).getSymbol() != player.getSymbol()) {
                mainDiagnalWin = false;
                break;
            }
        }
        if (mainDiagnalWin) return true;

        // Anti-diagonal
        boolean antiDiagnalWin = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getCell(i, board.getSize() - 1 - i).getSymbol() != player.getSymbol()) {
                antiDiagnalWin = false;
                break;
            }
        }
        return antiDiagnalWin;
    }
}

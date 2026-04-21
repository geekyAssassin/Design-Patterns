package application;
import application.board.TicTacToeBoard;
import application.observer.GameObserver;
import application.player.Player;
import application.state.GameState;
import application.strategy.WinningStrategy;

import application.state.InProgressState;
import application.strategy.ColumnStrategy;
import application.strategy.DiagonalStrategy;
import application.strategy.RowStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.List;
import application.state.InProgressState;
import application.strategy.ColumnStrategy;
import application.strategy.DiagonalStrategy;
import application.strategy.RowStrategy;

@Component
public class Game extends GameSubject{

    @Autowired
    private TicTacToeBoard ticTacToeBoard;

    private Player winner;
    private Player currentPlayer;

    private final Player player1;
    private final Player player2;
    private GameStatus status;
    @Autowired
    @Qualifier("inProgress")
    private GameState state;

    @Autowired
    List<WinningStrategy> winningStrategies;

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.status = GameStatus.IN_PROGRESS;
        this.ticTacToeBoard = new TicTacToeBoard();
        this.state = new InProgressState();
        this.winningStrategies = List.of(new RowStrategy(), new ColumnStrategy(), new DiagonalStrategy());

    }

    public void makeMove(Player player, int row, int col) {
        state.handleMove(this, player, row, col);
    }

    public boolean checkWinner(Player player) {
        for(WinningStrategy strategy : winningStrategies) {
            if(strategy.checkWinner(ticTacToeBoard, player)) {
                return true;
            }
        }
        return false;
    }

    public void switchPlayer() {
        this.currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public TicTacToeBoard getTicTacToeBoard() {
        return ticTacToeBoard;
    }

    public Player getWinner() {
        return winner;
    }

    public Player getCurrentPlayer() { return currentPlayer; }

    public void setWinner(Player winner) { this.winner = winner; }
    public GameStatus getStatus() { return status; }
    public void setState(GameState state) { this.state = state; }
    public void setStatus(GameStatus status) {
        this.status = status;
        if(status!= GameStatus.IN_PROGRESS) {
            notifyObservers();
        }
    }




}

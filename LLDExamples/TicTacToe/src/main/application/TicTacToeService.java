package application;

import application.observer.ScoreBoard;
import application.player.Player;
import org.springframework.stereotype.Service;

@Service
public class TicTacToeService {

    private Game game;
    private final ScoreBoard scoreBoard;

    public TicTacToeService() {
        scoreBoard = new ScoreBoard();
    }

    public void createGame(Player player1 , Player player2) {
        this.game = new Game(player1, player2);
        this.game.addObserver(scoreBoard);
        System.out.printf("Game started between %s (X) and %s (O).%n", player1.getName(), player2.getName());
    }

    public void makeMove(Player player, int row, int col) {
        if (game == null) {
            System.out.println("No game in progress. Please create a game first.");
            return;
        }
        try {
            System.out.printf("%s plays at (%d, %d)%n", player.getName(), row, col);
            game.makeMove(player, row, col);
            printBoard();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void printBoard() {
        game.getTicTacToeBoard().printBoard();
    }

    public void printScoreBoard() {
        scoreBoard.printScores();
    }

}

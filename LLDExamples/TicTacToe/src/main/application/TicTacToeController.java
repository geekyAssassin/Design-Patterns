package application;

import application.board.Symbol;
import application.player.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tictactoe")
public class TicTacToeController {

    @Autowired
    private TicTacToeService service;

    @PostMapping("/game")
    public String createGame(@RequestParam String player1, @RequestParam String player2) {
        Player p1 = new Player(player1, Symbol.X);
        Player p2 = new Player(player2, Symbol.O);
        service.createGame(p1, p2);
        return "Game created between " + player1 + " and " + player2;
    }

    @PostMapping("/move")
    public String makeMove(@RequestParam String playerName, @RequestParam Symbol symbol, @RequestParam int row, @RequestParam int col) {
        Player player = new Player(playerName, symbol);
        service.makeMove(player, row, col);
        return "Move made by " + playerName;
    }

    @GetMapping("/board")
    public String getBoard() {
        service.printBoard();
        return "Board printed in console";
    }

    @GetMapping("/scoreboard")
    public String getScoreBoard() {
        service.printScoreBoard();
        return "Scoreboard printed in console";
    }
}

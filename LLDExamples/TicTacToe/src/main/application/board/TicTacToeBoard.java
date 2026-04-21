package application.board;

import org.springframework.stereotype.Component;

@Component
public class TicTacToeBoard {
    Cell[][] board ;

    int movesCount;

    int size;

    public TicTacToeBoard() {
        this.movesCount = 0;
        this.size = 3;
        this.board = new Cell[size][size];
        for(int i=0; i<size; i++) {
            for(int j=0; j<size; j++) {
                board[i][j] = new Cell(Symbol.EMPTY);
            }
        }
    }

    public void printBoard() {
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                System.out.print(board[i][j].getSymbol() + " ");
            }
            System.out.println();
        }
    }

    public boolean isFull() {
        return movesCount == size*size;
    }

    public Cell getCell(int i, int j) {
        if(i < size && j < size)
            return board[i][j];
        return new Cell(Symbol.EMPTY);
    }

    public boolean placeSymbol(int i, int j, Symbol symbol) {
        if (!isFull() && (i < size && j < size) && getCell(i, j).getSymbol() == Symbol.EMPTY) {
            movesCount++;
            board[i][j] = new Cell(symbol);
            return true;
        }
        return false;
    }

    public void initializeBoard() {
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                this.board[i][j] = new Cell(Symbol.EMPTY);
            }
        }
    }

    public int getMovesCount() {
        return movesCount;
    }

    public int getSize() {
        return size;
    }

}

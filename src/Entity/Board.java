package Entity;

import java.util.UUID;

public class Board {
    private final String boardId;
    private final Grid[][] board;
    private final int size;
    public Board( int size) {
        this.boardId = "boardId-"+UUID.randomUUID();
        this.board = new Grid[size][size];
        this.size = size;
    }
    public String getBoardId() {
        return boardId;
    }
    public Grid[][] getBoard() {
        return board;
    }
    public int getSize() {
        return size;
    }

    public void setGridAt(int[] poistion, char symbol){
        board[poistion[0]][poistion[1]] = new Grid(false);
        board[poistion[0]][poistion[1]].setSymbol(symbol);
    }

    
}

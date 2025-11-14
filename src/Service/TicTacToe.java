package Service;

import Entity.MoveResult;
import Entity.Player;

public  interface TicTacToe {
    public abstract MoveResult  playGame(int[] position , Player player );
    public abstract Player getWinner();
}

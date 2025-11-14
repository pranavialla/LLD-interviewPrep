package Service;

import java.lang.reflect.Array;
import java.util.Queue;

import Entity.GameStatus;
import Entity.Player;
import Entity.TicTacGame;
import Helper.Validate;

public class TicTacToeService {
    private TicTacGame game;
    private int[][] rowCount;
     private int[][] colCount;
    

    public  TicTacToeService(Player player1, Player player2, int size){
        this.game = new TicTacGame(player1, player2, size);
        game.setGameStatus(GameStatus.RUNNING);
        rowCount = new int[2][size];
        colCount = new int[2][size];
    }

    public boolean  playGame(int[] poistion , Player player ){
         if(game.getGameStatus()!=GameStatus.END)
            if(Validate.isValidMove(poistion , game)){
                game.getBoard().setGridAt(poistion, player.getSymbol());
                rowCount[player.getId()][poistion[0]] ++;
                colCount[player.getId()][poistion[1]] ++;
                if(Validate.isGameOver( rowCount, colCount, poistion, player.getId(),  game.getBoard().getSize())){
                    game.setGameStatus(GameStatus.END);
                    game.setWinner(player.getId());
                    System.out.println("Game is Over..!!!!");
                    System.out.println(player.getSymbol() + " Winner ..!!!!");
                }
                else if(Validate.isGridFull(rowCount, colCount, game)){
                        game.setGameStatus(GameStatus.END);
                        System.out.println("Game is Over..!!!!");
                        System.out.println("Both are Winner ..!!!!");
                }
                Validate.showBoard(game.getBoard().getBoard());
                return true;
            }
            else{
                 throw new NOTvalidMoveException(" position is not within Grid or already occupied");
            }
            return false;  
    }

    public GameStatus getStatus(){
        return game.getGameStatus();
    }


    


    
       
    
}

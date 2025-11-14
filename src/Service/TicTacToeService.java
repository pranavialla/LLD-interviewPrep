package Service;

import java.lang.reflect.Array;
import java.util.Queue;

import Entity.GameStatus;
import Entity.MoveResult;
import Entity.MoveStatus;
import Entity.Player;
import Entity.TicTacGame;
import Helper.Validate;

public class TicTacToeService implements TicTacToe{
    private TicTacGame game;
    private int[][] rowCount;
     private int[][] colCount;
    

    public  TicTacToeService(Player player1, Player player2, int size){
        this.game = new TicTacGame(player1, player2, size);
        game.setGameStatus(GameStatus.RUNNING);
        rowCount = new int[2][size];
        colCount = new int[2][size];
    }

    public MoveResult  playGame(int[] position , Player player ){

        if(!Validate.isValidMove(position , game)){ 
             return new MoveResult( GameStatus.RUNNING, "",  MoveStatus.OUT_OF_BOUND, player);
        }
        if(!Validate.isGridEmpty( game, position)){
            return new MoveResult( GameStatus.RUNNING, "",  MoveStatus.GRID_NOT_EMPTY, player);
        }
        makeMove( player, position);
        if(Validate.isGameOver( rowCount, colCount, position, player,  game.getBoard().getBoard())){
            game.setGameStatus(GameStatus.END);
            game.setWinner(player);

            
        }
        else if(Validate.isGridFull(rowCount, colCount, game)){
                game.setGameStatus(GameStatus.END);
        }
        Validate.showBoard(game.getBoard().getBoard());
        return new MoveResult( GameStatus.RUNNING, "",  MoveStatus.SUCCESS, player);
    }
       


    public Player getWinner(){
        return game.getWinner();
    }

    public void makeMove(Player player, int[] position){
       game.getBoard().setGridAt(position, player.getSymbol());
        rowCount[player.getId()][position[0]] ++;
        colCount[player.getId()][position[1]] ++;
    }

    public GameStatus getStatus(){
        return game.getGameStatus();
    }


    


    
       
    
}

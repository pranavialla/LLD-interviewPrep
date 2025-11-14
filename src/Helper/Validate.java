package Helper;

import java.util.Arrays;

import Entity.GameStatus;
import Entity.Grid;
import Entity.Player;
import Entity.TicTacGame;

public class Validate {
    public static boolean isValidMove(int[] position , TicTacGame game) {
         return position[0] >=0 && position[0]<game.getBoard().getSize() 
         &&  position[1] >=0 && position[1]<game.getBoard().getSize() ;
        
    }

    public static boolean isGridEmpty( TicTacGame game, int[] position){
          return game.getBoard().getBoard()[ position[0]][ position[1]]==null;
    }

    public static boolean isGameOver(int[][] rowCount, int[][] colCount, int[] position, Player player, Grid[][] board) {
          System.out.println(Arrays.deepToString(colCount));
          System.out.println(Arrays.deepToString(rowCount));
          int size = board.length;
          int x = position[0], y = position[1];
          boolean leftToRight = true ;
          for(int i=0; i<size; i++){
               if(board[i][i]!=null && board[i][i].getSymbol()!=player.getSymbol()) {
                    leftToRight = false;
                    break;
               }
          }
          boolean rightToLeft = true ;
          int j =size-1;
          for(int i=0; i<size; i++){
               if(board[i][j]!=null && board[i][j--].getSymbol()!=player.getSymbol()) {
                    rightToLeft = false;
                    break;
               }
          }
          
         return leftToRight || rowCount[player.getId()][ position[0]] ==size || 
                colCount[player.getId()][ position[1]] ==size || rightToLeft ;
        
    }

    public static void showBoard(Grid[][] board){
     int c =0;
      System.out.print(" ");
     for(int i=0; i<board.length; i++) System.out.print(" "+i );
      System.out.println();
     for(Grid[] row : board){
           System.out.print(c +"|");
          for( Grid grid : row ){
               if (grid==null)  System.out.print(" |");
               else System.out.print(grid.getSymbol()+"|");
          }
          System.out.println();
          c++;
     }
    }

    public static boolean isGridFull(int[][] rowCount, int[][] colCount, TicTacGame game){
          int sum = 0;
          sum +=Arrays.stream(colCount[0]).sum();
          sum+=Arrays.stream(colCount[1]).sum() ;
          return sum==game.getBoard().getSize()*game.getBoard().getSize();
    }

}

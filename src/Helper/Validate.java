package Helper;

import java.util.Arrays;

import Entity.GameStatus;
import Entity.Grid;
import Entity.TicTacGame;

public class Validate {
    public static boolean isValidMove(int[] poistion , TicTacGame game) {
        
         return poistion[0] >=0 && poistion[1]<game.getBoard().getSize() 
         &&  poistion[1] >=0 && poistion[1]<game.getBoard().getSize() 
         && game.getBoard().getBoard()[ poistion[0]][ poistion[1]]==null;
    }

    public static boolean isGameOver(int[][] rowCount, int[][] colCount, int[] poistion, int playerId, int size) {
          System.out.println(Arrays.deepToString(colCount));
           System.out.println(Arrays.deepToString(rowCount));
         return rowCount[playerId][ poistion[0]] ==size || colCount[playerId][ poistion[1]] ==size ;
        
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
          sum+=Arrays.stream(rowCount[0]).sum() ;
          sum+=Arrays.stream(rowCount[1]).sum() ;
          return sum==game.getBoard().getSize()*game.getBoard().getSize()*2;
    }

}

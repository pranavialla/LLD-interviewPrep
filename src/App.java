import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import Entity.GameStatus;
import Entity.MoveResult;
import Entity.MoveStatus;
import Entity.Player;
import Service.TicTacToe;
import Service.TicTacToeService;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<Player> players = new LinkedList<>() ;
        Scanner sc = new Scanner(System.in);
        
        System.out.print(" player1 name : " );
        String player1Name = sc.nextLine();
        System.out.println();
        System.out.print(" player2 name : " );
        
        String player2Name = sc.nextLine();
        System.out.println();
        
        Player player1 = new Player(0, player1Name, 'O');
        Player player2 = new Player(1, player2Name, 'X');
        players.add(player1);
        players.add(player2);

        System.out.print("Grid size : " );
        int gridSize = Integer.parseInt(sc.nextLine());
       
        TicTacToe game = new TicTacToeService(player1, player2, gridSize);
        MoveResult moveResult = new MoveResult( GameStatus.RUNNING, "", MoveStatus.FIRST_MOVE ,null );
        Player curPlayer = null;
        while(moveResult.getGameStatus()!=GameStatus.END){
            if(moveResult.getStatus()==MoveStatus.FIRST_MOVE || moveResult.getStatus()==MoveStatus.SUCCESS){
                curPlayer = players.poll();
            } 
            System.out.println("hey : "+ curPlayer.getName() + " give position to put :" );
            String[] move=sc.nextLine().split("[,\\s]+");
            
                moveResult = game.playGame(new int[]{Integer.parseInt(move[0].trim()), Integer.parseInt(move[1].trim())}, curPlayer);
           
            if(moveResult.getStatus()!=MoveStatus.SUCCESS) {
                continue;
            }
            players.offer(curPlayer);
        }
        if(game.getWinner()!=null){
             System.out.println("Game is Over..!!!!");
            System.out.println(game.getWinner().getSymbol() + " Winner ..!!!!");
        }
        else{
            System.out.println("Game is Over..!!!!");
            System.out.println("Both are Winner ..!!!!");
        }
       

        
            
    }
}

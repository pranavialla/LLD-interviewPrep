import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.TreeSet;

import Entity.GameStatus;
import Entity.Player;
import Service.NOTvalidMoveException;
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
       
        TicTacToeService game = new TicTacToeService(player1, player2, 4);
        Boolean isMoved = true;
        Player curPlayer = null;
        while(game.getStatus()!=GameStatus.END){
            if(isMoved) curPlayer = players.poll();
            System.out.println("hey : "+ curPlayer.getName() + " give position to put :" );
            String[] move=sc.nextLine().split("[,\\s]+");
            try{
                isMoved = game.playGame(new int[]{Integer.parseInt(move[0].trim()), Integer.parseInt(move[1].trim())}, curPlayer);
            }
            catch(NOTvalidMoveException nException){
                isMoved= false;
                System.out.println(nException.getMessage());
            }
            if(!isMoved) {
                continue;
            }
            players.offer(curPlayer);
        }
            
    }
}

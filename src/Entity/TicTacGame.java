package Entity;

import java.util.UUID;

public class TicTacGame {
    private final String id;
    private final Player player1;
    private final Board board;
    private final Player player2;
    private  GameStatus gameStatus;
    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
    private  Player winner;
    public String getId() {
        return id;
    }
    public Player getPlayer1() {
        return player1;
    }
    public Board getBoard() {
        return board;
    }
    public Player getPlayer2() {
        return player2;
    }
    public GameStatus getGameStatus() {
        return gameStatus;
    }
    public Player getWinner() {
        return winner;
    }
    public void setWinner(Player winner) {
        this.winner = winner;
    }
    public TicTacGame(Player player1, Player player2, int size) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = new Board(size);
        this.gameStatus = GameStatus.STARTED;
        this.id = "Game-"+UUID.randomUUID();
    }

}

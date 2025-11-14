package Entity;

public  class MoveResult {
    private final GameStatus gameStatus;
    private final String message;
    private final MoveStatus status;
    private final Player player;
    public MoveResult(GameStatus gameStatus, String message, MoveStatus status, Player player) {
        this.gameStatus = gameStatus;
        this.message = message;
        this.status = status;
        this.player = player;
    }
    public GameStatus getGameStatus() {
        return gameStatus;
    }
    public String getMessage() {
        return message;
    }
    public MoveStatus getStatus() {
        return status;
    }
    public Player getPlayer() {
        return player;
    }
}

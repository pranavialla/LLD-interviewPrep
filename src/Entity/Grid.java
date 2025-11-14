package Entity;

import java.util.UUID;

public class Grid {
    private final String id;
    private boolean isAvailable;
    private char symbol;
    
    public char getSymbol() {
        return symbol;
    }
    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }
    public Grid(boolean isAvailable) {
        this.id = "grid-"+UUID.randomUUID();
        this.isAvailable = isAvailable;
    }
    public String getId() {
        return id;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}

package Service;

import java.io.NotActiveException;

public class NOTvalidMoveException extends RuntimeException{
    public NOTvalidMoveException(String msg){
        super(msg);
    }

}

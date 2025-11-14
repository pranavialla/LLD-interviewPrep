Create a class named TicTacGame that simulates a Tic-tac-toe game between two players on an m x m grid.

The following rules apply:

Each move is valid and played on an empty cell.
Once a player has won, no further moves can be made.
The first player to place m of their symbols consecutively in a row, column, or diagonal wins.


TictacToe
id
rowCount[][]
colConut[][]
Player player1 
Player player2 
Board gameBoard
GameStatus Gamestatus
String winner


Player
    id
    symbol
    name

Grid
    id
    boardid
    occupiedBy



Board
    id 
    Grid[][] gameboard
    gameId


GameStatus
    started
    RUNNING
    DONE



Player - n TictacToe
board 1 - 1 TictacToe

gamerService
    set start   =  game size, player with symbol
    Queue - <player>

    play game (position, player, 
        if(!game.end)
            idValidMove()
                bard[i][j]=Symbol
                rowCount[playerId][position.x] +1
                colCount[playerId][position.y] +1
                isgameOver(); game.end
        else{
            gameOver
        }

    isgameOver(playerId, position.x, position.y){
        retut rowCount[playerId][position.x] ==boar.size || rcolCount[playerId][position.y] ==boar.size 

    isValidMove(position){
        retrun position.x >=0 && position.x<size &&  position.y >=0 && position.y<size 
    }

    player1, player2 
    while(!game.end)
        player = queue.poll()
        String[] move= Scanner.in().split(" ");
        playGame(Integer.parseInt(move[0], Integer.parseInt(move[1], player))
        queue.push(player)

    gameOver


    
    



























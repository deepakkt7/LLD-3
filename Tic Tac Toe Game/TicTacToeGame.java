import java.util.Scanner;

public class InvalidMarkException extends Exception{} #************* InvalidMarkException *************

public class IllegalPositionOrMarkArgumentsException extends Exception{} #************* IllegalPositionOrMarkArgumentsException *************

public enum GameStatus{ #************************ GAMESTATUS ************************
  IN-PROGRESS,
  WON-LOST,
  DRAW
}

public class Game { #************************ GAME ************************

  # ATTRIBUTES:
  # players: Player[2]
  # currentPlayer: Player
  # board: Board
  # moveHistory: List<Move>
  # isGameOver: Boolean
  # winner: Player
  Player[] players;
  Player currrentPlayer;;
  Board board;
  List<Move> moveHistory;
  GameStatus isGameOver;
  Player winner;
  static Scanner scanner = new Scanner(System.in);

  # CONSTRUCTOR:
  public Game(){
    System.out.println("Please enter the Player 1 name");
    String name1 = scanner.nextLine();
    System.out.println("Please choose the Player 1 mark : 'X' or 'O'");
    char mark1 = scanner.next().charAt(0);
    scanner.nextLine();
    System.out.println("Please enter the Player 2 name");
    String name2 = scanner.nextLine();
    System.out.println("Player 2 will get assigned with another mark");
    char mark2 = (mark1 == 'X')?'O':'X';
    players[] = new Player()[2];
    players[0] = new Player(name1, mark1);
    players[1] = new Player(name2, mark2);
    Player currrentPlayer = (Math.random() > 0.5) ? players[0] : players[1];
    Board board = new Board();
    List<Move> moveHistory = new ArrayList<Move>();
    GameStatus isGameOver = GameStatus.IN-PROGRESS;
    Player winner = null;
  }
  
  # GETTERS & SETTERS:
  public Player[] getPlayers(){
    return this.players;
  }
  public void setPlayers(Player[] p){
    this.players = p;
  }
  public Player getCurrentPlayer(){
    return this.currentPlayer;
  }
  public void setCurrentPlayer(Player p){
    this.currentPlayer = p;
  }
  public Board getBoard(){
    return this.board;
  }
  public void setBoard(Board b){
    this.board = b;
  }
  public List<Move> getMoveHistory(){
    return this.moveHistory;
  }
  public void setMoveHistory(List<Move> mh){
    this.moveHistory = mh;
  }
  public GameStatus getIsGameOver(){
    return this.isGameOver;
  }
  public void setIsGameOver(GameStatus gs){
    this.isGameOver = gs;
  }
  public Player getWinner(){
    return this.winner;
  }
  public void setWinner(Player w){
    this.winner = w;
  }
  

  # METHODS:
  # startNewGame(): void
  public void startNewGame(){
    System.out.println("Please enter the Player 1 name");
    String name1 = scanner.nextLine();
    System.out.println("Please choose the Player 1 mark : 'X' or 'O'");
    char mark1 = scanner.next().charAt(0);
    scanner.nextLine();
    System.out.println("Please enter the Player 2 name");
    String name2 = scanner.nextLine();
    System.out.println("Player 2 will get assigned with another mark");
    char mark2 = (mark1 == 'X')?'O':'X';
    players[] = new Player()[2];
    players[0] = new Player(name1, mark1);
    players[1] = new Player(name2, mark2);
    Player currrentPlayer = (Math.random() < 0.5) ? players[0]:players[1];
    Board board = new Board();
    List<Move> moveHistory = new ArrayList<Move>();
    GameStatus isGameOver = GameStatus.IN-PROGRESS;
    Player winner = null;
  }

  # makeMove(position: Position): Boolean
  public boolean makeMove(Position position){
    boolean result = this.currentPlayer.makeMove(position, board);
    this.moveHistory.add(new Move(this.currentPlayer, position));
    this.checkWinner();
    this.checkDraw();
    switchPlayer();
    return result;
  }

  # checkWinner(): Player
  public Player checkWinner(){
    if(this.board.hasWinningLine('X')){
      this.winner = (this.player[0].getMark() == 'X')?player[0]:player[1];
      System.out.println(this.winner.getName() + " '" + this.winner.getMark() + "' : is the Winner.");
      return this.winner;
    }
    else if(this.board.hasWinningLine('O')){
      this.winner = (this.player[0].getMark() == 'O')?player[0]:player[1];
      System.out.println(this.winner.getName() + " '" + this.winner.getMark() + "' : is the Winner.");
      return this.winner;
    }
    else{
      System.out.println("Winner cannot be decided");
      return null;
    }
  }
  # checkDraw(): Boolean
  public boolean checkDraw(){
    if(this.board.hasWinningLine('X') == false 
    && this.board.hasWinningLine('O') == false 
    && this.board.isFull() == true){
      System.out.println("Game is DRAW");
      return true;
    }
    System.out.println("Game is IN-PROGRESS");
    return false;
  }
  # switchPlayer(): void
  public void switchPlayer(){
    if(this.currentPlayer == this.players[0]){
      this.currentPlayer = this.players[1];
    }
    else if(this.currentPlayer == this.players[1]){
      this.currentPlayer = this.players[0];
    }
  }
  # getCurrentState(): String
  public String getCurrentState(){
    this.board.display();
  }
  # resetBoard(): void
  public void resetBoard(){
    this.board = new Board();
    List<Move> moveHistory = new ArrayList<Move>();
    GameStatus isGameOver = GameStatus.IN-PROGRESS;
  }
  # validateMove(position: Position): Boolean
  public boolean validateMove(Position position){
    return !(this.board.cells[position.getRow()][position.getColumn()].isOccupied());
  }
  # getGameRules(): String
  public String getGameRules(){
    String str = "\n1. Two players: X and O.\n2. X starts first, then players take turns.\n3. Play on a 3×3 board.\n4. You can mark only empty cells.\n5. First to get 3 in a row (row/column/diagonal) wins.\n6. If all cells are filled and no winner means Draw.\n7. Once a cell is filled, it cannot be changed"
    return str;
  }
}

# class Game {
#   attributes:
#     players: Player[2]
#     currentPlayer: Player
#     board: Board
#     moveHistory: List<Move>
#     isGameOver: Boolean
#     winner: Player
#   methods:
#     startNewGame(): void
#     makeMove(position: Position): Boolean
#     checkWinner(): Player
#     checkDraw(): Boolean
#     switchPlayer(): void
#     getCurrentState(): String
#     resetBoard(): void
#     validateMove(position: Position): Boolean
#     getGameRules(): String
# }

public class Player{ #**************** PLAYER ************************
  # ATTRIBUTES:
  # name: String
  # mark: Char  // 'X' or 'O'
  String name;
  char mark;

  # CONSTRUCTOR:
  public Player(){}
  public Player(String name, char mark){
    this.name = name;
    # this.mark = mark;
    setMark(mark);
  }

  # GETTERS & SETTERS:
  public String getName(){
    return this.name;
  }
  public void setName(String name){
    this.name = name;
  }
  public char getMark(){
    return this.mark;
  }
  public void setMark(char mark) throws InvalidMarkException{
    if(mark == 'X' || mark == 'x' || mark == 'O' || mark == 'o'){
      this.mark = Character.toUpperCase(mark);
    }
    else{
      throw new InvalidMarkException();
    }
  }

  # METHODS:
  # makeMove(position: Position, board: Board): Boolean
  public boolean makeMove(Position position, Board board) throws IllegalPositionOrMarkArgumentsException{
    if(board.placeMark(this.getMark(),position) == true){
      board.display();
    }
    else{
      throw new IllegalPositionOrMarkArgumentsException();
    }
  }
}

# class Player {
#   attributes:
#     name: String
#     mark: Char  // 'X' or 'O'
#   methods:
#     makeMove(position: Position, board: Board): Boolean
# }

public class Board{ #**************** BOARD ************************
# ATTRIBUTES:
# cells: Cell[3][3]
  Cell[][] cells;

# CONSTRUCTOR:
  public Board(){
    this.cells = new Cell()[3][3];
  }

# GETTERS & SETTERS
  public Cell[][] getCell(){
    return this.cells;
  }
  
  public void setCell(Cell[][] cells){
    this.cells = cells;
  }

# METHODS:
# placeMark(mark: Char, position: Position): Boolean  
  public boolean placeMark(char mark, Position position){
    int x = position.getRow;
    int y = position.getColumn;
    mark = Character.toUpperCase(mark);
    if((mark == 'X' || mark == 'O')
    && ((x < 3) && (x >= 0) && (y >= 0) && (y < 3))){
      Cell c = this.cells[x][y];
      char ch = Character.toUpperCase(c.getMark());
      if(ch == 'X' || ch == 'O'){
        return false;
      }
      c.setMark(mark);
      return true;
    }
    return false;
    # throw new IllegalPositionOrMarkArgumentsException();
  }

# hasWinningLine(mark: Char): Boolean
  public boolean hasWinningLine(char mark){
    boolean flag = true;
    for(int i=0; i<3; i++){               # ROW WISE CHECK
      flag = true;
      for(int j=0; j<3; j++){
        if(cells[i][j].getMark() != mark){
          flag = false;
          break;
        }
      }
      if(flag == true){
        System.out.println();
        return true;
      }
    }
    for(int i=0; i<3; i++){             # COLUMN WISE CHECK
      flag = true;
      for(int j=0; j<3; j++){
        if(cells[j][i].getMark() != mark){
          flag = false;
          break;
        }
      }
      if(flag == true){
        return true;
      }
    }
    for(int i=0; i<3; i++){             # DIAGONAL WISE CHECK
      flag = true;
      if(cells[i][i].getMark() != mark){
        flag = false;
        break;
      }
    }
    if(flag == true){
      return true;
    }
    for(int i=0; i<3; i++){           # ANTI-DIAGONAL WISE CHECK
      flag = true;
      for(int j=0; j<3; j++){
        if(i+j == 2){
          if(cells[i][j].getMark() != mark){
            flag = false;
            break;
          }
        }
      }
      if(flag == false){
        break;
      }
    }
    if(flag == true){
      return true;
    }
    return false;
  }

# isFull(): Boolean  
  public boolean isFull(){
    for(Cell[] outer : cells){
      for(Cell cell : outer){
        if((cell.getMark() == ' ') || (cell.getMark() != 'X' && cell.getMark() != 'O')){
          return false;
        }
      }
    }
    return true;
  }

# display(): String
  public String display(){
    StringBuilder sb = new StringBuilder("");
    sb = sb.append("\n");
    for(Cell[] outer : cells){
      for(Cell cell : outer){
        sb = sb.append(cell.display());
      }
      sb = sb.append("\n");
    }
    sb = sb.append("\n");
    return sb.toString();
  }

# clear(): void
  public void clear(){
    this.cells = new Cell()[3][3];
  }
}

# class Board {
#   attributes:
#     cells: Cell[3][3]
#   methods:
#     placeMark(mark: Char, position: Position): Boolean
#     hasWinningLine(mark: Char): Boolean
#     isFull(): Boolean
#     display(): String
#     clear(): void
# }

public class Cell{ #************************ CELL ************************
  # ATTRIBUTES:
  # mark: Char  // 'X', 'O', or null
  char mark;

  # CONSTRUCTOR:
  public Cell(){
    this.mark = ' ';
  }

  # GETTERS & SETTERS:
  public char getMark(){
    return this.mark;
  }
  public void setMark(char mark){
    this.mark = mark;
  }
  public String display(){
    StringBuilder sb = new StringBuilder("");
    sb = sb.append("|");
    sb = sb.append(this.mark);
    sb = sb.append("|");
    return sb.toString();
  }
  # METHODS:
  # isOccupied(): Boolean
  # setMark(mark: Char): void
  public boolean isOccupied(){
    if(Character.toUpperCase(this.mark) == 'X' || Character.toUpperCase(this.mark) == 'O'){
      return true;
    }
    return false;
  }
}

# class Cell {
#   attributes:
#     mark: Char  // 'X', 'O', or null
#   methods:
#     isOccupied(): Boolean
#     setMark(mark: Char): void
# }

public class Move{ #************************ MOVE ************************

  # ATTRIBUTES:
  # player: Player
  # position: Position
  Player player;
  Position position;

  # CONSTRUCTOR:
  public Move(Player player, Position position){
    this.player = player;
    this.position = position;
  }

  # GETTERS & SETTERS:
  public Player getPlayer(){
    return this.player;
  }
  public Position getPosition(){
    return this.position;
  }
  public void setPlayer(Player player){
    this.player = player;
  }
  public void setPosition(Position position){
    this.position = position;
  }
}

# class Move {
#   attributes:
#     player: Player
#     position: Position
#   methods:
#     getPlayer(): Player
#     getPosition(): Position
# }

public class Position{ #************************ POSITION ************************

  # ATTRIBUTES:
  # row: Integer
  # column: Integer
  int row, column;

  # CONSTRUCTOR:
  public Position(int row, int column){
    this.row = row;
    this.column = column;
  }

  # GETTERS & SETTERS:
  public int getRow(){
    return this.row;
  }
  public int getColumn(){
    return this.column;
  }
  public void setRow(int row){
    this.row = row;
  }
  public void setColumn(int column){
    this.column = column;
  }

  # METHODS:
  # equals(other: Position): Boolean
  public boolean equals(Position other){
    if(this.row == other.row && this.column == other.column){
      return true;
    }
    return false;
  }
}

# class Position {
#   attributes:
#     row: Integer
#     column: Integer
#   methods:
#     equals(other: Position): Boolean
# }
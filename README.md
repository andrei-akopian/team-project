# Five In A Row Game
## Team Information
### Team Members

- Jean Huang
- Yuehan Gao
- Andrew Zhang
- Andrei Akopian
- Saiesh Rampersad

---
## Project Description
### Game

Five in a row game. Two players place alternating black and white pieces on a 15x15 grid board. First player to get 5 in a row wins  (similar to tic tac toe).

<div style="text-align: center">
  <img alt="shows game board" src="docs/images/login.png" width="355" />
  <img alt="tutorial panel" src="docs/images/tutorial.png" width="355" />
  <img alt="match history panel" src="docs/images/playervsbot.png" width="355" />
  <img alt="match replay view" src="docs/images/playervsplayer.png" width="355" />
  <img alt="login panel" src="docs/images/history.png" width="355" />
</div>
<div style="text-align: center">
  <img alt="match replay view" src="docs/images/game.png" width="355" />
  <img alt="match replay view" src="docs/images/replay.png" width="355" />
</div>

---
## User Stories
### User Story 1: As a player, I want to be able to sign up and create an account and log in to my account to save my game history.
### User Story 2: As a player, I want to see my match history to know how well I am playing and review a move-by-move replay of my past games.
### User Story 3: As a player, I want to be able to play against my friend sitting next to me to spend time with them.
### User Story 4: As a player, I want to be able to play against a computer to have fun and get better at the game.
### User Story 5: As a beginner player, I want to interact with a tutorial to learn how to play the game.

---
## Use Cases
### 1. Login/logout/signup and save history
Primary actor: player

Preconditions: have account to login/ logged in to sign out/ no account to signup

Trigger: Want to login/logout/signup

Success outcome: action is performed and player sees correct menu

Main Success Scenario: 
- (login/signup) player enters their information
- checks if players username exists/doesnt exist
- checks if players password matches/checks if password and confirmation password match
- player is logged in and is in the main menu
- (signout) player is no longer in their account

extensions:
- if passwords dont match, it is rejected and displayed to the player
### 2. View match history and replays
Primary actor: player

Preconditions: have games played in the past and logged in

Trigger: player wants to see their past games

Success outcome: previous games are shown to the player

Main Success Scenario: 
- player opens the menu
- the menu loads all the previous games information
- the player clicks on a game to see the replay
- all steps of the game are shown

Extensions:
- if no games are played, nothing is shown
### 3. Playing a game by making moves
Primary actor: player

Preconditions: player is in a game and the game is not over

Trigger: Player wants to make a move

Success outcome: A move is played on the board

Main Success Scenario: 
- Player clicks a cell they wish to make a move on
- It is checked whether this move is allowed, or if the move is a winning move
- a succesful move is relayed back to the player
- The turn is then switched to the other player

Extensions:
- if the move is not allowed, nothing happens and the player can try again
- if the move is a winning move, the player is told they won and they can no longer do anything
### 4. Play against Computer player making a move
Primary actor: player

Preconditions: player is in a game against a computer and the game is not over

Trigger: Player finishes making a move

Success outcome: A move is played by the computer

Main Success Scenario: 
- player finishes making their move
- the computer decides on a move to make
- the move is relayed back to the player
- The turn is then switched to the player

Extensions:
- if the move is a winning move, the player is told they lost and they can no longer do anything
### 5. Use Tutorial
Primary actor: player

Preconditions: player is logged in

Trigger: player wants to learn the game

success outcome: opens tutorial game and completes the puzzle

Main Success Scenario:
- player selects difficulty
- player selects puzzle
- puzzle opens
- player plays the correct moves
- player wins the puzzle and that is displayed

Extensions:
- if the player makes an incorrect move, it is rejected and nothing happens

---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Jean        | 1            |
| Yuehan      | 2            |
| Andrew      | 3            |
| Andrei      | 4            |
| Saiesh      | 5            |


---
## Entities
### Game (handles game logic, such as whos turn it is, and manages the board)
Instance Variables:
- private int turn
- private Board board
Methods:
- public Game()
- public void playerInput(int r, int c)
- public void flipTurn()
- public int[] undo()
- public int getTurn()
- public int getWinner()
- public board getBoard()
- public void restore(Board board, int turn)

### Board (handles game logic, such as checking for wins)
Instance Variables:
- public final int BOARD_SIZE
- public final int WIN_THRESHOLD
- private int[][] boardState
- private int winner
- private ArrayList<int[]> moves

Methods:
- public Board()
- public boolean inBounds()
- public int getWinner()
- public int getTile(int row, int column)
- public boolean tileIsEmpty(int row, int column)
- public boolean makeMove(int r, int c, int player)
- public boolean checkWin(int row, int column, int player)
- public boolean checkDirection(int row, int column, int dx, int dy, int player)
- public int[] undo()
- public ArrayList<int[]> getMoveHistory()
- public Board copy()
- public String toString()
### Puzzle (defines the setup and solution of a puzzle for the tutorial)
Instance Variables:
- private final string name
- private final string level
- private final int[][] start
- private final int[][] moves

Methods:
- public puzzle(string name, string level, int[][] start, int[][] moves)
- public string getName()
- public string getLevel()
- public int[][] getStart()
- public int[][] getMoves()
  
---
## API Usage
**API Name:** CSC207 account API

**Documentation:** [CSC207 course example](https://github.com/CSC207-2026F-UofT/ca-login/blob/db-user/src/main/java/data_access/DBUserDataAccessObject.java)

**How it is used in the program:** Signup checks if a username is taken and sends the username and salted password hash to the API. Login retrieves the account and verifies the entered password against the returned hash. Accounts from the old local JSON file need to be registered again for the API.

---
## How to Run

```
mvn install
mvn compile exec:java
```

Then run `src/main/java/Menus/MainFrame.java`

### How to Check Styling

```
mvn checkstyle:check
```

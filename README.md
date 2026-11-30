# Five In A Row Game
## Team Information
### Team Members
- Andrew Zhang
- Saiesh Rampersad
- Yuehan Gao
- Andrei Akopian
- Jean Huang

---
## Project Description
### Game

Five in a row game, where the goal is to get 5 in a row on a 20x20 board (similar to tic tac toe).

---
## User Stories
### User Story 1: As a player I want to be able to sign up and create an account and log in to my account to save my settings and history
### User Story 2: As a player I want to see my match history to see how well I am playing and review a replay of the games move by move
### User Story 3: As a player I want to be able to play against my friend sitting next to me to spend time with them
### User Story 4: As a player I want to be able to play against a computer to have fun and get better at the game
### User Story 5: As a beginner player, I want to interact with a tutorial, so I can learn how to play the game
(Add additional user stories as needed.)

---
## Use Cases
### 1. Login/logout/signup
### 2. Change settings 
### 3. View match history
### 4. View replay
### 5. Playing a game
### 6. Computer player making a move
### 7. View Tutorial

(Add additional use cases as needed.)

---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Andrew      | 5            |
| Andrei      | 6            |
| Saiesh      | 7            |
| Yuehan      | 3, 4         |
| Jean        | 1, 2         |

---
## Entities
### Game (handles game logic, such as whos turn it is, and manages the board)
### Board (handles game logic, such as checking for wins)
(Add additional entities as needed.)

---
## API Usage
**API Name:** CSC207 account API

**Documentation:** [CSC207 course example](https://github.com/CSC207-2026F-UofT/ca-login/blob/db-user/src/main/java/data_access/DBUserDataAccessObject.java)

**How it is used in the program:** Signup checks if a username is taken and sends the username and salted password hash to the API. Login retrieves the account and verifies the entered password against the returned hash. Accounts from the old local JSON file need to be registered again for the API.

---
## Design Diagrams

[Clean Architecture Diagram](https://ca-visualizer-for-education.github.io/cave-learn/diagram) for reference.

### UML Class Diagram
### Sequence Diagrams

---
## How to Run
[Instructions for running the program.]

```
mvn install
```

---
## Notes
[Any additional project information.]

## LPOO_1603 - PacMan
For our project we are developing a Pacman-like game playable entirely through the keyboard.
Pacman is a 1980 maze action video game developed and released by Namco for arcades. The player controls the eponymous character through an enclosed maze. The objective of the game is to eat all of the fruit placed in the maze while avoiding the ghosts that pursue Pac-Man

The project is being developed by David Magalhães (up201907075@edu.fc.up.pt) and Lara Cunha (up202108876@edu.fe.up.pt) for LPOO 2022⁄23.

------

### IMPLEMENTED FEATURES

- **Move** - To move the character the player uses the arrow keys. The character cannot move through walls.
- **Ghosts** - 4 enemies, color coded and capable of responding to player-behaviour. Hitting the ghosts leads to a game-over state
- **Fruit** - 4 pieces of fruit are placed on the board. Once all pieces of fruit are collected, a flag on the center is revealed
- **Flag** - When the flag is collected the game is won, and the highscore is recorded
- **Game Over** - When the game character hits the ghosts, it dies, and a death screen is displayed. The player has a choice of beginning a new game or closing the game
- **Win** - The win screen offers a choice between playing a new game or exiting the game
- **Score** - Upon winning a game, a score, measured in seconds, is recorded in a text file
- **Clock** - There is a clock at the bottom right which measures how much time has passed since the game began, and updates with every key press
- **Fruit Left** - How much fruit is left to collect
------

### Images

![](https://i.imgur.com/SqT3gF0.png)  
Player Character

![](https://i.imgur.com/BSLgASj.png)  
Ghost Character

![](https://i.imgur.com/RLiqzsT.png)  
Fruit Character

![](https://i.imgur.com/uXklUpU.png)  
Flag Character

![](https://i.imgur.com/0TbnIf0.png)  
Game Over

![](https://i.imgur.com/NYotmFe.png)  
Win + Score

![](https://i.imgur.com/XgpLvXu.png)  
Clock

![](https://i.imgur.com/sgG86yQ.png)  
Fruit Left

------

### Screens
![](https://i.imgur.com/zWqCcXZ.png)
![](https://i.imgur.com/aq4S0N1.png)
------

## Design
## MVC
#### Problem in context
Separate the data, interface and control of the game to have better reusability and organization, so as to make it easier to implement. Without this pattern, the Single Principle Resposability could be broken, as a part of any of the MVC parts coulb be implemented on another.

#### The pattern
MVC pattern is a way to separate code into three elements, Model, View and Control
The model does not have dependencies, the view depends on the model, and the controller depends on both.

#### Implementation
There are three directories each representing one of the MVC elements:
[Model](/src/main/java/pacman/model/)
[View](/src/main/java/pacman/view/)
[Controller](/src/main/java/pacman/controller/)

#### Consequences
Better and more organized programming, both front-end and back-end. Easier to modify and test since each MVC element is isolated.

------

#### Known Code Smells and Refactoring Suggestions

### Object Orientation abusers
#### Switch statements
- In our method of processing user commands, we have used switch cases methods, specifically ones that change depending on the key being pressed.  
  We have decided to maintain this due to the simple nature of the implementation

### Duplicated Code
-In our implementation we used similar or even exact same code across all the model classes, as in Ghost, Player, Item and Wall
These repeated methods were those to get the specifics for each object, such as position (x and y) and symbol, the character being used
We tried implementing a general definition under a Position class but were unable to get that to work with the game

### Dispensables
#### Comments
- Some small bits of text used to explain the workings of the code. Most were removed, but a few slipped past
------
## Testing
### Coverage
![](https://i.imgur.com/01w8qaY.png)

### Controller
![](https://i.imgur.com/VszNgdL.png)

### Game
![](https://i.imgur.com/qYfXGNx.png)

### Model
![](https://i.imgur.com/eIkpaR6.png)

### View
![](https://i.imgur.com/MCItC1K.png)

------
## Self-evaluation

Both group members had an equal participation in the making of this project.

### David Magalhães - 50%
### Lara Cunha - 50%
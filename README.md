# LDTS - SuperSnake

SuperSnake is an exciting game inspired by the very well known Snake Game.Whether you're a fan of the classic Snake experience
or seeking a more challenging adventure, this game has it all.

![SuperSnakeClassic](docs/gifSuperSnake/SuperSnakeClassic.gif)
![SuperSnakeAdventure](docs/gifSuperSnake/SuperSnakeAdventure.gif)

This project was developed by Adriana Almeida (up202109752@up.pt), Gonçalo Carvalho (up202204873@up.pt) and Lucas Alfonsi (up202207410@up.pt) for LDTS 2023/24.

## IMPLEMENTED FEATURES

- Moving - The snake moves by itself at a defined speed.
- Apples - There is at all times an apple represented by the character ‘A’, that once eaten increments the size of the snake.
- Obstacles - Represented by the character ‘#’, in the adventure mode the number of obstacles is initially zero and increases by two every time an Apple is eaten by the snake.
- Power-Ups - Represented by the character ‘U’, in the adventure mode. A new power up spawns after 5 apples are eaten if there isn´t already one power up in the game, power ups clear all the obstacles in the arena.
- Power-Downs - Represented by the character ‘D’, in the adventure mode. A new power down spawns after a power up is eaten, power downs decrease the score by 500.
- Score - The score is incremented every time and apple is eaten and in the adventure mode it decreases every time a power-down is eaten.
- Game Over - The game ends if the snake collides with one obstacle, with the arena limits, or with its own body.
- Game Over menu - The game over menu allows the player to choose between starting a new game (retry), returning to the main menu or exiting the game.
- Menu - The game starts with a menu that allows the player to choose between the classic and the adventure mode.


## Design Patterns
To answer the requirements of this project, the following design patterns were implemented:
#### Model View Controller:
To structure our game in the best way possible and allow the code to be modular, readable and easier to test, the Model View Controller architectural design pattern was implemented.
MVC methodology promotes the separations of concerns. The model contains the data, the view is responsible for the presentation of the game data to the user, while
the controller is responsible for most of the game logic, mutating the model accordingly to the user input and updating the view.

Implementation:
![UML](docs/umlSnake.png)

Implemented files in folders:
 - [Model](src/main/java/org/example/snake/model)
 - [View](src/main/java/org/example/snake/view)
 - [Controller](src/main/java/org/example/snake/controller)


#### State Pattern
In order to allow the game application to have different states and an efficient way to manage them, the state pattern was implemented.
This pattern allows this game to have four different states, the main menu, the game over menu, the classic game and
the adventure game. Each state has its own logic and is responsible for updating the model and the view accordingly to the user input.

implemented files:
 - [AdventureState](src/main/java/org/example/snake/states/AdventureState.java)
 - [ClassicState](src/main/java/org/example/snake/states/ClassicState.java)
 - [GameOverState](src/main/java/org/example/snake/states/GameOverMenuState.java)
 - [MainMenuState](src/main/java/org/example/snake/states/MainMenuState.java)
 - [State](src/main/java/org/example/snake/states/State.java)

#### Factory Pattern
Throughout this game different elements were created, (apples, obstacles, powers) to efficiently deal with their creation at runtime,
the Factory Design Pattern was implemented.
This method allows the encapsulation of object creation, making it easy to extend and customize without vastly modifying the code that uses 
the created objects.

implemented files:
 - [Element](src/main/java/org/example/snake/model/elements/Element.java)
   
 The element interface provides a common way for the following different concrete classes:
 - [Apple](src/main/java/org/example/snake/model/elements/Apple.java)
 - [Obstacle](src/main/java/org/example/snake/model/elements/Obstacle.java)
 - [PowerDown](src/main/java/org/example/snake/model/elements/PowerDown.java)
 - [PowerUp](src/main/java/org/example/snake/model/elements/PowerUp.java)



#### Game loop Pattern

To ensure the game to run for as long as it is needed, a game loop was implemented,
allowing the game to run smoothly, the user inputs to be read and processed and the graphics rendered.


## TESTING

![Coverage Report](docs/images/OverallCoverage.png)
![Pitest Coverage Report](docs/images/coverageReportPitest.png)



## SELF-EVALUATION

- Adriana Almeida: 33
- Gonçalo Carvalho: 33
- Lucas Alfonsi: 33

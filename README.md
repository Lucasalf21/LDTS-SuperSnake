# SuperSnake

A Java Snake game with two modes. Classic focuses on survival and collecting apples. Adventure adds obstacles and items that change the board or your score.

**Team** · Adriana Almeida, Gonçalo Carvalho, and Lucas Alfonsi.

## Key Features

- **Classic and Adventure modes** share the movement loop. In Adventure, each apple adds obstacles, power-ups clear the arena, and power-downs reduce the score.
- **State-based design** gives the main menu, both game modes, and the game-over menu separate logic. The project uses MVC to split game state, input, and rendering.
- **Automated tests** cover game behaviour. The repository also includes the original coverage and mutation-testing screenshots.

![Classic mode](docs/gifSuperSnake/SuperSnakeClassic.gif)
![Adventure mode](docs/gifSuperSnake/SuperSnakeAdventure.gif)

## Run locally

Use JDK 17 and the included Gradle wrapper. From the repository root:

```bash
bash gradlew run
bash gradlew test
```

Use the arrow keys to steer and navigate menus. Press **Enter** to select and **Q** to leave a game.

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
 - [View](src/main/java/org/example/snake/viewer)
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

# cs3354

<img src="media/Board.png">

To compile this project run these commands from /src: <br>

> javac -d . *.java <br>

Then run with: <br>

> java mazeGame.MazeGUI <br>

To regenerate docs: <br>

> javadoc -d docs *.java <br>

# Our feature: Conveyor belts

<img src="media/Conveyor.png">

There are four kinds of conveyor belts. Each conveyor belt pushes you in one direction.
You can tell the direction based on the arrow on it. When they are stepped on conveyor belts push
the player 1 tile in that direction. 

To test this feature, play levels 2 or 3 in the /src/levls directory. Run the game with the above commands
and then open either of these levels to see it in action. 
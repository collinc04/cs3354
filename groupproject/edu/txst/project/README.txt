CS 3354 Object-Oriented Programming
Group Project: 16-Bit Maze Game
Team 19

Custom Feature: Super Coin

Our group chose to implement a Super Coin as our custom feature. The Super Coin is a special collectible that is worth 3 regular coins.

Regular coins are represented by yellow tiles and are worth 1 coin each. Super Coins are represented by orange tiles and are worth 3 coins each. This makes it easier for players to tell the two types of coins apart.

The Super Coin uses the tile value 7 in the CSV maze files. When the player moves onto a Super Coin, GameEngine.java detects the tile and adds 3 to the player's total coin count. MazeGUI.java displays the updated number of coins.

How to Test the Super Coin:

1. Compile and run the Java maze game.
2. Select Game > Open.
3. Open the supercoin_test.csv file.
4. Move the player one space to the right to collect the orange Super Coin.
5. Verify that the coin counter increases from 0 to 3.
6. Continue moving right until reaching the regular yellow coin.
7. Verify that the coin counter increases from 3 to 4.

The Super Coin disappears after collection so the player cannot collect the same coin more than once.

The total number of coins collected is used in the game's final scoring formula:

Score = (Steps * -1) + (Coins * 5)

Team 19
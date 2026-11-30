
package mazeGame;

/**
 * Controls player movement, coin collection, conveyor belts, and win detection.
 */
public class GameEngine {

    private static final int ROWS = 6;
    private static final int COLUMNS = 10;

    private static final int FLOOR = 0;
    private static final int WALL = 1;
    private static final int COIN = 2;
    private static final int CONVEYOR_RIGHT = 3;
    private static final int CONVEYOR_DOWN = 4;
    private static final int EXIT = 5;
    private static final int PLAYER = 6;
    private static final int CONVEYOR_LEFT = 7;
    private static final int CONVEYOR_UP = 8;

    private final Board board;
    private int playerRow;
    private int playerCol;
    private int exitRow = -1;
    private int exitCol = -1;
    private int playerCoins;
    private int playerSteps;

    // The tile underneath the player must be preserved.
    private int underlyingTile = FLOOR;

    /**
     * Constructor
     * @param board level to initialize
     */
    public GameEngine(Board board) {
        this.board = board;
        findPlayer();
        findExit();
    }

    /**
     * Returns the number of coins a player has picked up
     * @return number of coins the player has picked up
     */
    public int getCoins() {
        return playerCoins;
    }

    /**
     * Returns the steps a player has taken
     * @return Number of steps player took
     */
    public int getSteps() {
        return playerSteps;
    }

    /**
     * Check if player has won the game
     * @return true if game has been won, false if it has not (standing on exit tile)
     */
    public boolean playerWins() {
	return exitRow >= 0 && exitCol >= 0
			&& playerRow == exitRow
			&& playerCol == exitCol;
    }
    /**
     * Locates the players spawnpoint or current position and marks them with global variables to store coordinates
     */
    private void findPlayer() {
	playerRow = -1;
	playerCol = -1;
	for (int r = 0; r < 6; r++) {
		for (int c = 0; c < 10; c++) {
			if (board.getCell(r, c) == PLAYER) {
				playerRow = r;
				playerCol = c;
				return;
			}
		}
	}
        
        throw new IllegalArgumentException("The level has no player starting position.");
}
    /**
     * Locates the exit tile and sets the exit Row and exit Col variables
     */
    private void findExit() {
	exitRow = -1;
	exitCol = -1;
	for (int r = 0; r < 6; r++) {
		for (int c = 0; c < 10; c++) {
			if (board.getCell(r, c) == EXIT) {
				exitRow = r;
				exitCol = c;
				return;
			}
		}
	}
    throw new IllegalArgumentException("The level has no exit.");
}

    /**
     * Moves the player one tile and applies a conveyor belt movement if needed.
     * 
     * @param dRow destination row
     * @param dCol destination column
     * @return returns true if the move succeeded and false if it did not
     */
    public boolean movePlayer(int dRow, int dCol) {
        if (Math.abs(dRow) + Math.abs(dCol) != 1) {
            return false;
        }

        int targetRow = playerRow + dRow;
        int targetCol = playerCol + dCol;

        if (!isPathClear(targetRow, targetCol)) {
            return false;
        }

        moveOneTile(targetRow, targetCol);

        int conveyor = underlyingTile;
        int conveyorRow = 0;
        int conveyorCol = 0;

        switch (conveyor) {
            case CONVEYOR_RIGHT:
                conveyorCol = 1;
                break;
            case CONVEYOR_DOWN:
                conveyorRow = 1;
                break;
            case CONVEYOR_LEFT:
                conveyorCol = -1;
                break;
            case CONVEYOR_UP:
                conveyorRow = -1;
                break;
            default:
                return true;
        }

        int nextRow = playerRow + conveyorRow;
        int nextCol = playerCol + conveyorCol;

        if (isPathClear(nextRow, nextCol)) {
            moveOneTile(nextRow, nextCol);
        }

        return true;
    }

    /**
     * Checks if the path is clear
     * 
     * @param row row to check
     * @param col column to check
     * @return wether or not path is clear (false or true)
     */
    private boolean isPathClear(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLUMNS) {
            return false;
        }

        return board.getCell(row, col) != WALL;
    }

    /**
     * Method to move one tile
     * 
     * @param newRow new row to go to
     * @param newCol new column to go to
     */
    private void moveOneTile(int newRow, int newCol) {
        int destinationTile = board.getCell(newRow, newCol);

        if (destinationTile == COIN) {
            playerCoins++;
            destinationTile = 0;
        }

        // Restore the tile that was underneath the player.
        board.setCell(playerRow, playerCol, underlyingTile);

        // Remember the tile at the new position.
        underlyingTile = destinationTile;

        playerRow = newRow;
        playerCol = newCol;

        // Draw the player over the underlying tile.
        board.setCell(playerRow, playerCol, PLAYER);

        playerSteps++;
    }
}

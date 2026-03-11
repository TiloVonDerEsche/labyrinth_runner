package code.model;

import java.util.ArrayList;
import java.util.Objects;

import code.view.View;

/**
 * The world is our model of the labyrinth. It saves the information required to
 * accurately reflect the state of the game.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public class World {

	/** The world's width. */
	private final int width;

	/** The world's height. */
	private final int height;

	/**
	 * The easyMap holds only the slime.
	 * **/
	private String[][] easyMap = 	{{"+","+","+","+","+","+","+","+","+","+","+","+"},
							{"+","S",".",".",".",".",".",".",".",".",".","+"},
							{"+","+","+",".","+",".","+","+","+",".","+","+"},
							{"+",".","+",".","+",".",".",".","+",".","X","+"},
							{"+",".",".",".","+","+","+",".","+","+","+","+"},
							{"+",".",".",".",".",".",".",".","+",".",".","+"},
							{"+",".","+","+","+",".","+",".",".",".",".","+"},
							{"+",".",".",".","+",".","+",".","+","+",".","+"},
							{"+",".","+",".",".",".",".",".","P",".",".","+"},
							{"+",".","+",".","+",".","+","+",".","+",".","+"},
							{"+",".",".",".","+",".",".",".",".",".",".","+"},
							{"+","+","+","+","+","+","+","+","+","+","+","+"}
							};

	/**
	 * The mediumMap holds the Slime and the Goblin.
	 * **/
	private String[][] mediumMap = 	{{"+","+","+","+","+","+","+","+","+","+","+","+"},
							{"+","S",".",".",".",".",".",".",".",".",".","+"},
							{"+","+","+",".","+",".","+","+","+","G","+","+"},
							{"+",".","+",".","+",".",".",".","+",".","X","+"},
							{"+",".",".",".","+","+","+",".","+","+","+","+"},
							{"+",".",".",".",".",".",".",".","+",".",".","+"},
							{"+",".","+","+","+",".","+",".",".",".",".","+"},
							{"+",".",".",".","+",".","+",".","+","+",".","+"},
							{"+",".","+",".",".",".",".",".","P",".",".","+"},
							{"+",".","+",".","+",".","+","+",".","+",".","+"},
							{"+",".",".",".","+",".",".",".",".",".",".","+"},
							{"+","+","+","+","+","+","+","+","+","+","+","+"}
							};

	/**
	 * The hardMap holds the Slime, Goblin and the Floating-Eye
	 * **/
	private String[][] hardMap = 	{{"+","+","+","+","+","+","+","+","+","+","+","+"},
							{"+","S",".",".",".",".",".",".",".",".",".","+"},
							{"+","+","+",".","+",".","+","+","+","G","+","+"},
							{"+",".","+",".","+",".",".",".","+",".","X","+"},
							{"+",".",".",".","+","+","+",".","+","+","+","+"},
							{"+",".",".",".",".",".",".",".","+",".",".","+"},
							{"+",".","+","+","+",".","+",".",".",".",".","+"},
							{"+",".",".",".","+",".","+",".","+","+",".","+"},
							{"+",".","+",".",".",".",".",".","P",".",".","+"},
							{"+","E","+",".","+",".","+","+",".","+",".","+"},
							{"+",".",".",".","+",".",".",".",".",".",".","+"},
							{"+","+","+","+","+","+","+","+","+","+","+","+"}
							};

	/**
	 * The actual map of the world. Depending on the difficulty field,
	 * the map will be equal to one of the three maps: 
	 * easyMap, mediumMap or hardMap.
	 * **/
	String[][] map;

	/**
	 * victory is true, when the player has reached the goal, otherwhise false.
	 * **/
	private boolean victory;

	/**
	 * defeat is true, when the player has touched an enemy, otherwhise false.
	 * **/
	private boolean defeat;

	/**
	 * The acceptes values for difficulty are: "Easy", "Medium" and "Hard".
	 * **/
	private String difficulty;
	

	/**
	 * playerDirection saves the Direction of the player. It is initialised to 2,
	 *  meaning that the player spawns facing the towards the user.**/
	private int playerDirection = 2;
	
	/**
	 * The controlable avatar, that can be moved with keypresses.**/
	private Player player = new Player(1, 1, this);	

	
	/**
	 * holds all the enemies currently present in the world.
	 * **/
	private ArrayList<Enemies> enemies = new ArrayList<>();

	/** Set of views registered to be notified of world updates.**/
	final ArrayList<View> views = new ArrayList<>();

	/**
	 * Creates a new world with the given size and difficulty.
	 * 
	 * @param width of the labyrinth
	 * @param height of the labyrinth
	 * @param difficulty of the game
	 */
	public World(int width, int height, String difficulty) {
		// Normally, we would check the arguments for proper values
		
        this.width = width + 2;
        this.height = height + 2; //+2 for borders

		this.difficulty = difficulty;

		reset();
	}

	///////////////////////////////////////////////////////////////////////////
	// Getters and Setters

	/**
	 * getter for the x position of an enemy
	 * @return the x position of the enemy with enemyIndex
	 * 
	 * @param enemyIndex the index of the enemy in the ArrayList enemies
	 * 
	 * @see enemies**/
	public int getEnemyX(int enemyIndex) {
		return enemies.get(enemyIndex).getX();
	}

	/**
	 * getter for the y position of an enemy
	 * @return the y position of the enemy with enemyIndex
	 * 
	 * @param enemyIndex the index of the enemy in the ArrayList enemies
	 * 
	 * @see enemies**/
	public int getEnemyY(int enemyIndex) {
		return enemies.get(enemyIndex).getY();
	}


	/**
	 * resets the player and enemy positions and the game states.
	 * The map corresponding to the selected difficulty will be loaded.
	 * **/
	public void reset() {

		//kill all enemies
		this.enemies.clear();

		//reset the game states
		this.victory = false;
		this.defeat = false;

		//change the map according to the difficulty
		switch(this.difficulty) {
			case "Easy":
				this.map  = easyMap;
				break;
			case "Medium":
				this.map  = mediumMap;
				break;
			case "Hard":
				this.map  = hardMap;
				break;
		}

		//reset the player positions and spawn all the enemies which should be spawned
		for (int row = 0; row < this.height; row++) {
			for (int col = 0; col < this.width; col++) {
					if(Objects.equals(this.map[row][col], "P")) {
						player.setX(col);
						player.setY(row);
					}

					if(Objects.equals(this.map[row][col], "E")) {
						enemies.add(new Eyes(col, row, this));
					}
					if(Objects.equals(this.map[row][col], "G")) {
						enemies.add(new Goblin(col, row, this));
					}
					if(Objects.equals(this.map[row][col], "S")) {
						enemies.add(new Slime(col, row, this));
					}
			}
		}
	}




	///////////////////////////////////////////////////////////////////////////
	// View Management

	/**
	 * Adds the given view of the world and updates it once. Once registered through
	 * this method, the view will receive updates whenever the world changes.
	 * 
	 * @param view the view to be registered.
	 */
	public void registerView(View view) {
		views.add(view);
		view.update(this);
	}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//Interface for View (only getter Methods)

	/**
	 * getter for the wether the game is won
	 * @return wether the game iis won or not
	 */
	public boolean isVictory() {
		return victory;
	}

	/**
	 * getter for the wether the game is lost
	 * @return wether the game is lost or not
	 */
	public boolean isDefeat() {
		return defeat;
	}

	/**
	 * getter for the width of the world
	 * @return the width of the world**/
	public int getWidth() {
		return width;
	}

	/**
	 * getter for the height of the world
	 * @return the height of the world**/
	public int getHeight() {
		return height;
	}

	/**
	 * getter for the list containing the enemies in the dungeon
	 * @return the list of enemies
	 */
	public ArrayList<Enemies> getEnemies() {
		return enemies;
	}

	/**
	 * getter for the map of the world
	 * @return the map of the world**/
	public String[][] getMap() {
		return this.map;
	}
		
	/**
	 * getter for the x Position of the player
	 * @return the x position of the player**/
	public int getPlayerX(){
		return this.player.getX();
	}

	/**
	 * getter for the y position of the player
	 * @return the y position of the player**/
	public int getPlayerY(){
		return this.player.getY();
	}

	/**
	 * getter for the direction the player is facing
	 * @return the direction the player is facing
	 */
	public int getPlayerDirection() {
		return playerDirection;
	}

	/**
	 * getter for the difficulty
	 * @return the difficulty of the game
	 */
	public String getDifficulty() {
		return difficulty;
	}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//Interface for Controlle (movePlayer() & setter Methods)

	/**
	 * moves the player along the given direction and every enemy.
	 * Additionally checks for victory. If the player has won, all
	 *  enemies are killed.
	 * 
	 * @param direction where to move. 1 up, 2 down, 3, left, 4 right
	 */

	public void movePlayer(int direction) {
		player.move(direction);

		for(int i = 0; i < enemies.size(); i++){
			enemies.get(i).move();
		}

		if(victory) {
			//Kill all the enemies after, the player has won
			this.enemies.clear();
		}
	}

	/**
	 * setter for the wether the game is won
	 * @param victory decide whether the game is won or not
	 */
	public void setVictory(boolean victory) {
		this.victory = victory;
	}

	/**
	 * setter for the wether the game is lost
	 * @param defeat decide whether the game is lost
	 */
	public void setDefeat(boolean defeat) {
		this.defeat = defeat;
	}

	/**
	 * setter for the difficulty
	 * @param difficulty the difficulty of the game
	 */
	public void setDifficulty(String difficulty) {
		this.difficulty = difficulty;
	}

	/**
	 * setter for the direction the player is facing
	 * @param playerDirection the direction the player is facing
	 */
	public void setPlayerDirection(int playerDirection) {
		this.playerDirection = playerDirection;
	}

	/**
	 * setter for the list of enemies in the dungeon
	 * @param enemies the list of enemies
	 */
	public void setEnemies(ArrayList<Enemies> enemies) {
		this.enemies = enemies;
	}


}

package code.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import code.model.World;
import code.model.Eyes;
import code.model.Goblin;
import code.model.Slime;

/**
 * A graphical view of the world, with fancy sprites.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public class GraphicView extends JPanel implements View {

	/**
	 * the size of one field. 50 x 50 in this case. All images are 50 x 50 pixels large.
	 */
	private Dimension fieldDimension;

	/**The world, which we are painting.**/
	private World world;

	/**counts from 0 to 7. playerWalkingLoopCounter is used as an index
	 * for getting the right Walking-Loop image out of
	 * **/
	//* {@link #playerWalkingLoopPaths}.
	int playerWalkingLoopCounter;

	//All image-file-paths
	/**Gets the path of the src folder dynamically.**/
	String filePath = new File("").getAbsolutePath();
	/**Holds the floor image path.**/
	String floorPath = filePath.concat("\\textures\\Labyrinth\\Tiles\\Stony_Wall.png");
	/**Holds the wall image path.**/
	String wallPath = filePath.concat("\\textures\\Labyrinth\\Tiles\\Stony_Wall2.png");
	/**Holds the goal image path.**/
	String goalPath = filePath.concat("\\textures\\Labyrinth\\Goal\\Gate.png");
	/**Holds the victory image path.**/
	String victoryPath = filePath.concat("\\textures\\Screens\\Victory\\Victory.png");
	/**Holds the defeat image path.**/
	String defeatPath = filePath.concat("\\textures\\Screens\\Defeat\\Defeat2.png");
	/**Holds the slime image path.**/
	String slimePath = filePath.concat("\\textures\\Enemies\\Slime.png");
	/**Holds the goblin image path.**/
	String goblinPath = filePath.concat("\\textures\\Enemies\\Goblin.png");
	/**Holds the eye image path.**/
	String eyePath = filePath.concat("\\textures\\Enemies\\Floating_Eye.png");

	/**Holds all the image paths of the walking loop.**/
	String[] playerWalkingLoopPaths = {
		//Direction 1
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_1.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_2.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_3.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_4.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_5.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_6.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_7.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_1\\WL_D1_8.png"),
		
		//Direction 2
		
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_1.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_2.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_3.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_4.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_5.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_6.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_7.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_2\\WL_D2_8.png"),

		//Direction 3

		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_1.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_2.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_3.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_4.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_5.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_6.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_7.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_3\\WL_D3_8.png"),

		//Direction 4

		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_1.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_2.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_3.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_4.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_5.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_6.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_7.png"),
		filePath.concat("\\textures\\Player\\Knight\\Walking_Loop\\Direction_4\\WL_D4_8.png")
	};
	


	/**Will display the floor Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage floorImg;

	/**Will display the wall Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage wallImg;

	/**Will display the goal Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage goalImg;

	/**Will display the victory Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage victoryImg;

	/**Will display the defeat Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage defeatImg;

	/**Will display the slime Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage slimeImg;

	/**Will display the goblin Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage goblinImg;

	/**Will display the eye Image at overgiven coordinates in the {@link GraphicView#paint(Graphics)} method.
	 * Gets its image path in the Graphic View constructor: {@link GraphicView#GraphicView(Dimension, World)}.**/
	BufferedImage eyeImg;

	/**Holds all the BufferedImages of the player walking loop, with their paths from {@link GraphicView#playerWalkingLoopPaths}.
	 * Gets filled with the BufferedImages in the constructor:  {@link GraphicView#GraphicView(Dimension, World)}.**/
	ArrayList<BufferedImage> playerWalkingLoop;




	/**constructs a GraphicView object.
	 * 
	 * 
	 * @param fieldDimension specifies how big every grid of the world is.
	 * 
	 * @param world is necessary to access the coordinates of every object.
	 * **/
	public GraphicView(Dimension fieldDimension, World world) {
		this.fieldDimension = fieldDimension;
		this.world = world;

		
		try {
			this.floorImg = ImageIO.read(new File(floorPath));
			this.wallImg = ImageIO.read(new File(wallPath));
			this.goalImg = ImageIO.read(new File(goalPath));
			this.victoryImg = ImageIO.read(new File(victoryPath));
			this.defeatImg = ImageIO.read(new File(defeatPath));
			this.eyeImg = ImageIO.read(new File(eyePath));
			this.goblinImg = ImageIO.read(new File(goblinPath));
			this.slimeImg = ImageIO.read(new File(slimePath));
			this.playerWalkingLoop = new ArrayList<BufferedImage>();

			for(int i = 0; i < playerWalkingLoopPaths.length; i++) {
				this.playerWalkingLoop.add(i, ImageIO.read(new File(playerWalkingLoopPaths[i])));
			}
			
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	










	
	/**
	 * Paints all visible objects into the world.
	 */
	@Override

	public void paint(Graphics g) {


		

		//Paint the floor tiles, that the player can walk on. The paths get painted every frame again, because the player and enemy are walking over them.
		//To avoid coloring the floor tiles with the texture of the enemy and player, the floor tiles need to be repainted every frame.

		////TODO: Only repaint the floor-tiles, which have been walked on / painted to another texture.////
		for (int row = 0; row < this.world.getHeight(); row++) {
			for (int col = 0; col < this.world.getWidth(); col++) {
				if(world.getMap()[row][col] == "." || world.getMap()[row][col] == "S" || world.getMap()[row][col] == "P" || world.getMap()[row][col] == "G" || world.getMap()[row][col] == "E" || world.getMap()[row][col] == "X" || world.getMap()[row][col] == "I" ) {			

					g.drawImage(floorImg , col * this.fieldDimension.width, row * this.fieldDimension.height, null);

					if (world.getMap()[row][col] == "X") {
						g.drawImage(goalImg , col * this.fieldDimension.width, row * this.fieldDimension.height, null);
					}

				}
				else if(world.getMap()[row][col] == "+") {

					g.drawImage(wallImg , col * this.fieldDimension.width, row * this.fieldDimension.height, null);

				}
			}
		}


		//Only paint the player if he is still alive
		if(!world.isDefeat()) {
			g.drawImage(playerWalkingLoop.get(playerWalkingLoopCounter + (world.getPlayerDirection() - 1) * 8) , world.getPlayerX() * this.fieldDimension.width, world.getPlayerY() * this.fieldDimension.height, null);
			playerWalkingLoopCounter++;
			playerWalkingLoopCounter = playerWalkingLoopCounter % 8;
		}


		//Paint all the enemies
		for (int i = 0; i < world.getEnemies().size(); i++) {
			if (world.getEnemies().get(i) instanceof Eyes){
				g.drawImage(eyeImg , world.getEnemies().get(i).getX() * this.fieldDimension.width, world.getEnemies().get(i).getY() * this.fieldDimension.height, null);
			}
			else if(world.getEnemies().get(i) instanceof Goblin){
				g.drawImage(goblinImg , world.getEnemies().get(i).getX() * this.fieldDimension.width, world.getEnemies().get(i).getY() * this.fieldDimension.height, null);
			}
			else if(world.getEnemies().get(i) instanceof Slime){
				g.drawImage(slimeImg , world.getEnemies().get(i).getX() * this.fieldDimension.width, world.getEnemies().get(i).getY() * this.fieldDimension.height, null);
			}
		}


		//if the player has reached the goal, display a victory text roughly in the middle of the screen.
		if(this.world.isVictory()) {
			g.drawImage(victoryImg , (this.world.getWidth() * this.fieldDimension.width) / 6, (this.world.getHeight() * this.fieldDimension.height) / 3, null);
		}

		//If the player touched an enemy, display the defeat text
		else if(this.world.isDefeat()) {
				g.drawImage(defeatImg , (this.world.getWidth() * this.fieldDimension.width) / 6, (this.world.getHeight() * this.fieldDimension.height) / 3, null);
		}

	}


	/**
	 * repaints all the objects inside of the world.
	 * 
	 * @param world isn't used, but is required since we are implementing view.
	 * **/
	@Override
	public void update(World world) { //The parameter world isn't needed anymore, 
									  //but can't be removed without changing the interface view.
		repaint();
	}
	
}

package code.view;

import code.model.Eyes;
import code.model.World;
import code.model.Goblin;
import code.model.Slime;

/**
 * A view that prints the current state of the world to the console upon every
 * update.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public class ConsoleView implements View {

	
	/**
	 * updates the ConsoleView.
	 * **/
	@Override
	public void update(World world) {

		// The player's position
		int playerX = world.getPlayerX();
		int playerY = world.getPlayerY();
		String toPrint;

		for (int row = 0; row < world.getHeight(); row++) {
			for (int col = 0; col < world.getWidth(); col++) {
				toPrint = world.getMap()[row][col];
				// If the player is here, print #, otherwise print .
				if (row == playerY && col == playerX) {
					toPrint = "#";
				}
				for (int i = 0; i < world.getEnemies().size(); i++) {
					if (row == world.getEnemies().get(i).getY() && col == world.getEnemies().get(i).getX()) {
						if (world.getEnemies().get(i) instanceof Eyes) {
							toPrint = "*";
						}
						if (world.getEnemies().get(i) instanceof Goblin) {
							toPrint = "-";
						}
						if (world.getEnemies().get(i) instanceof Slime) {
							toPrint = ",";
						}
					}
				}


				System.out.print(toPrint);
			}

			// A newline after every row
			System.out.println();
		}

		// A newline between every update
		System.out.println();
	}

}

package code.controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;

import code.model.World;

/**
 * Our controller listens for key events on the main window.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public class Controller extends JFrame implements KeyListener, ActionListener, MouseListener {

	/** The world that is updated upon every key press. */
	private World world;
	/**
	 * Creates a new instance.
	 * 
	 * @param world the world to be updated whenever the player should move.
	 */
	public Controller(World world) {
		// Remember the world
		this.world = world;
		
		// Listen for key events
		addKeyListener(this);
		// Listen for mouse events.
		// Not used in the current implementation.
		addMouseListener(this);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	/////////////////// Key Events ////////////////////////////////

	@Override
	public void keyPressed(KeyEvent e) {
		// Check if we need to do something. Tells the world to move the player.

		//Only allow movement control, if the player hasn't won or lost yet.
		if(!world.isVictory() && !world.isDefeat()) {
			switch (e.getKeyCode()) {
				case KeyEvent.VK_UP:
					world.movePlayer(1); // 1 to move up
					world.setPlayerDirection(1);
					break;

				case KeyEvent.VK_DOWN:

					world.movePlayer(2); // 2 to move down
					world.setPlayerDirection(2);
					break;

				case KeyEvent.VK_LEFT:

					world.movePlayer(3); // 3 to move left
					world.setPlayerDirection(3);
					break;

				case KeyEvent.VK_RIGHT:
				
					world.movePlayer(4); // 4 to move right
					world.setPlayerDirection(4);
					break;

				// case KeyEvent.VK_ESCAPE:
				// 	world.openMenu();
				// 	break;
				}
		}
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	/////////////////// Action Events ////////////////////////////////

	@Override
	public void actionPerformed(ActionEvent e) {
		
		switch(e.getActionCommand()) {
			case "Play on Easy":
				System.out.println("Starting game on easy difficulty");
				world.setDifficulty("Easy");
				break;

			case "Play on Medium":
				System.out.println("Starting game on medium difficulty");
				world.setDifficulty("Medium");
				break;

			case "Play on Hard":
				System.out.println("Starting game on hard difficulty");
				world.setDifficulty("Hard");
				break;
		}

		//Reset the player and enemy positions and the game states.
		world.reset();

		
	}

	/////////////////// Mouse Events ////////////////////////////////

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}

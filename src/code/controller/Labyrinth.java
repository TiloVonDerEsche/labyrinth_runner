package code.controller;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Insets;

import javax.swing.JFrame;

import code.model.World;
import code.view.ConsoleView;
import code.view.GraphicView;

import code.view.Menu;



/**
 * This is our main program. It is responsible for creating all of the objects
 * that are part of the MVC pattern and connecting them with each other.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public class Labyrinth {

    /**
     * The main method of the whole project. It is used for initialising the graphical and console view.
     * @param args this main method expects no args
     * **/
	public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {

            	// Dimension of the game board (10x10). Should stay 10 x 10. Other dimensions do not work at the moment. (A dynamic mpa would be required.)
                //TODO: Generate the maps dynamicly.
            	int width =  10;
    			int height = 10;

    			// Create a new game world.
            	World world = new World(width, height, "Medium");;
            	
            	// Size of a field in the graphical view. All the images are set to 50 x 50 pixels. So don't mess with these values.
                //TODO: Resize the images according to the fieldDimension.
            	Dimension fieldDimensions = new Dimension(50, 50);

            	// Create and register graphical view.
            	GraphicView gview = new GraphicView(
                                                    fieldDimensions,
                                                    world
                                                    );
            	world.registerView(gview);
                gview.setVisible(true);

            	// Create and register console view.
        		ConsoleView cview = new ConsoleView();
            	world.registerView(cview);
            	
            	// Create controller and initialize JFrame.
                Controller controller = new Controller(world);
                controller.setTitle("Labyrinth Square");
                controller.setResizable(false);                
                controller.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                controller.getContentPane().add(gview, BorderLayout.CENTER);

                Menu menu = new Menu(controller);
                controller.getContentPane().add(menu, BorderLayout.SOUTH);

                

                // pack() is needed before JFrame size can be calculated.
                controller.pack();

                // Calculate size of window by size of insets (titlebar + border) and size of graphical view.
                Insets insets = controller.getInsets();
        
                int windowX = (width + 2) * fieldDimensions.width + insets.left + insets.right;
                int windowY = (height + 2) * fieldDimensions.height + insets.bottom + insets.top;

                Dimension size = new Dimension(windowX, windowY);

                controller.setSize(size);
                controller.setVisible(true);
            }
        });
    }
}

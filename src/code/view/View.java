package code.view;

import code.model.World;

/**
 * Classes that want to display the {@link World} must implement this interface
 * to be notified when the world updates.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 */
public interface View {

	/**
	 * Called whenever the world updates.
	 * 
	 * @param world the {@link World} object which called this method.
	 */
	void update(World world);

}

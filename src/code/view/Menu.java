package code.view;

import javax.swing.JButton;
import javax.swing.JPanel;

import code.controller.Controller;

/**
 * adds three buttons to the bottom of the screen: easyButton, mediumButton and hardButton,
 * which are used to select the difficulty of the game and reset the world with everything
 * in it.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/
public class Menu extends JPanel{

    /**
     * creates the three buttons: easyButton, mediumButton and hardButton,
     * and adds them to this JPanel called Menu. 
     * 
     * @param controller the ActionListener of the buttons.
     * **/
    //@see actionPerformed(ActionEvent e) of Controller.java
   public Menu(Controller controller) {
        JButton easyButton = new JButton("Play on Easy");
        JButton mediumButton = new JButton("Play on Medium");
        JButton hardButton = new JButton("Play on Hard");

        //Add the controller as ActionListener.
        easyButton.addActionListener(controller);
        mediumButton.addActionListener(controller);
        hardButton.addActionListener(controller);

        //The buttons need to be unfocusable, to ensure that they are not stealing the keypresses away from the game.
        //(Buttons can be activated by pressing space, when they are in focus.)
        easyButton.setFocusable(false);
        mediumButton.setFocusable(false);
        hardButton.setFocusable(false);

        //Add the buttons to the JPanel called Menu.
        this.add(easyButton);
        this.add(mediumButton);
        this.add(hardButton);
   }
}
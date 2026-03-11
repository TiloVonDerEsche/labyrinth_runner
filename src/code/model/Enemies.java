package code.model;

/**
 * defines objects that move with an adjustible algorithm in a given world.
 * Enemies kill players, if they touch them.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/
abstract public class Enemies extends Movable{
    /**
     * the current direction o the enemy is moving. USed by the Goblin and the Eye
     */
    private int curDirec;   //current movement path of the enemy


    /**
     * constructor for enemies
     * @param x the x Position of the Enemy
     * @param y the y Position of the Enemy
     * @param world the world the Enemy belongs to, so the world of the game in this case. Used to see the map.
     */
    Enemies(int x, int y, World world){
        super(x, y, world);
        curDirec = 1;
    }

    /**
     * the move method every enemy-type has to define
     */
    abstract void move();

    /**
     * getter for the direction in which the enemy is moving
     * @return  the current direction in which the enemy is moving
     */
    int getCurDirec() {
        return curDirec;
    }

    /**
     * setter for the direction in which the enemy is moving
     * @param curDirec the current direction in which the enemy is moving
     */
    void setCurDirec(int curDirec) {
        this.curDirec = curDirec;
    }
}
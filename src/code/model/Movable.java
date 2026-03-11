package code.model;

/**
 * defines objects that have an x and y position, which can be changed.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/
abstract class Movable{

    /** The object's x position in the world. **/
    private int x;

    /** The object's y position in the world. **/
    private int y;
    /**
     * the world the Enemy belongs to, so the world of the game in this case. Used to see the map.
     */
    private World world;

    /**
     * getter for the world of this entity
     * @return the world the Enemy belongs to, so the world of the game in this case. Used to see the map.
     */
    World getWorld() {
        return world;
    }

    /**
     * setter for the world of this entity
     * @param world the world the Enemy belongs to, so the world of the game in this case. Used to see the map.
     */
    void setWorld(World world) {
        this.world = world;
    }

    /**
     * Constructs an object with given x and y.
     * @param x the x Position of the Entity
     * @param y the y Position of the Entity
     * @param world the world the Entity belongs to, so the world of the game in this case. Used to see the map.
     * **/
    Movable(int x, int y, World world){
        this.x = x;
        this.y = y;
        this.world = world;
    }

    /**
     * Updates the Graphic- and ConsoleView.
     * **/
    private void updateViews() {
        for (int i = 0; i < this.world.views.size(); i++) {
            this.world.views.get(i).update(this.world);
        }
    }

    /**
     * A utility Method for moving.
     * @param direction the direction in which the Entity wants to move.
     * @return the String symbol, which stands for an object in the @param world, where the object will be after it goes in the @param direction.
     * **/
    String ahead(int direction){
        return this.world.map[this.getY() + Direction.getDeltaY(direction)][this.getX() + Direction.getDeltaX(direction)];
    }


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//Interface for View (getter Methods and isPlayerDead())

    /**
     * getter for x
     * @return x value of the Entity
     */
    public int getX() {
        return x;
    }


    /**
     * getter for y
     * @return y value of the Entity
     */

    public int getY() {
        return y;
    }

    /**
     * setter for y
     * @param y the y value of the Entity
     */


    /**
     * checks if the player is dead, if so stops the game
     */
    void isPlayerDead() {
        for(int i = 0; i < this.world.getEnemies().size(); i++) {
            if(this.world.getPlayerX() == this.world.getEnemyX(i) && this.world.getPlayerY() == this.world.getEnemyY(i)) {
                this.world.setDefeat(true);
                System.out.println("I AM DEAD!");
            }
        }
    }

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//Interface for Controller (setter Methods)

    /**
     * setter for x
     * @param x the x value of the Entity
     */
    void setX(int x) {
        this.x = x;
        updateViews();
    }

    void setY(int y) {
        this.y = y;
        updateViews();
    }

}
package code.model;

/**
 * defines objects that can move in a given world, through user input.
 * A player can die, respawn and win.
 * 
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/
class Player extends Movable{

    /**constructs a player at given x and y position.
     * @param x the x Position of the Player
     * @param y the y Position of the Player
     * @param world the world the Player belongs to, so the world of the game in this case. Used to see the map.**/
    Player(int x, int y, World world) {
        super(x, y, world);
        
    }

    /**
     * moves the player in the @param direction, but only if there isn't a wall.
     * Additionally, declares victory or defeat, if the player steps on the goal or an enemy.
     * @param direction the direction in which the player wants to move.
     * **/
    void move(int direction) {


        System.out.println(Integer.toString(this.getX()) + this.getY());
        //The player wins, if he reaches the goal "X".
        if(this.ahead(direction) == "X") {
            this.setX(this.getX() + Direction.getDeltaX(direction));
            this.setY(this.getY() + Direction.getDeltaY(direction));

            this.getWorld().setVictory(true);

            
            System.out.println("Victory!");
        }




        else if(this.ahead(direction) != "+") { // "+" -> wall
            this.setX(this.getX() + Direction.getDeltaX(direction));
            this.setY(this.getY() + Direction.getDeltaY(direction));
        }




    isPlayerDead();

}

}
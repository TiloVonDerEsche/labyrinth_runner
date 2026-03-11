package code.model;

import java.util.concurrent.ThreadLocalRandom;

import java.util.Objects;

/**
 * the Slime enemies.
 * Slimes can move through walls and will not stop chasing the Player once they see them.
 *
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/

public class Slime extends Enemies {

    /**
     *  Constructor for the Slime Enemies
     * @param x the x Position of the Slime
     * @param y the y Position of the Slime
     * @param world the world the Slime belongs to, so the getWorld() of the game in this case. Used to see the map.
     */

    public Slime(int x, int y, World world) {
        super(x, y, world);
    }

    /**
     *  The movement of the Slime enemies. This move function is used when the Slime doesn't see the Player.
     *  the Slime aimlessly slithers around.
     */

    private void move3() {
        //randomly tries out directions until one leads to a legal move, them moves there
        boolean loop = true;
        int direction = 0;
        while(loop) {
            direction = ThreadLocalRandom.current().nextInt(1, 4 + 1);
            if(!Objects.equals(this.ahead(direction), "+")) {
                loop = false;
            }
        }

        this.setX(this.getX() + Direction.getDeltaX(direction));
        this.setY(this.getY() + Direction.getDeltaY(direction));
        isPlayerDead();
    }

    /**
     *  The movement of the Slime enemies. THis move function is always called when the Slime moves.
     *  It checks if the Slime can see the Player.
     *  If so, the Slime moves towards the player. If not, move3 is called.
     */

    void move() {
        /*
        checks for vision. does so by first checking if the player is on the same row/column, then checks if there
        are any walls in between blocking view. If the Slime sees the player, it moves towards him
         */
        boolean vision = false;
        int direction = 0;
        if(this.getWorld().getPlayerX() == this.getX()) {
            vision = true;
            if(this.getWorld().getPlayerY() < this.getY()){
                direction = 1;
            }
            else{
                direction = 2;
            }
            for(int i = Math.min(this.getWorld().getPlayerY(), this.getY()) + 1; i < Math.max(this.getWorld().getPlayerY(), this.getY()); i++){
                if (Objects.equals(this.getWorld().getMap()[i][this.getX()], "+")){
                    vision = false;
                }
            }
        }
        else if(this.getWorld().getPlayerY() == this.getY()){
            vision = true;
            if(this.getWorld().getPlayerX() < this.getX()){
                direction = 3;
            }
            else{
                direction = 4;
            }
            for(int i = Math.min(this.getWorld().getPlayerX(), this.getX()) + 1; i < Math.max(this.getWorld().getPlayerX(), this.getX()); i++){
                if (Objects.equals(this.getWorld().getMap()[this.getY()][i], "+")){
                    vision = false;
                }
            }
        }
        if (vision){
            if(!this.getWorld().isDefeat()) {
                this.setX(this.getX() + Direction.getDeltaX(direction));
                this.setY(this.getY() + Direction.getDeltaY(direction));
                isPlayerDead();
            }
        }
        else{
            move3();
        }
    }
}
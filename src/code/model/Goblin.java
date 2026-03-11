package code.model;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import java.util.Objects;
/**
 * the Goblin enemies.
 * Goblins can move through walls and will not stop chasing the Player once they see them.
 *
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * **/
public class Goblin extends Enemies {

    /**
     * constructorr for the goblin-enemies
     * @param x the x Position of the Goblin
     * @param y the y Position of the Goblin
     * @param world the world the Goblin belongs to, so the world of the game in this case. Used to see the map.
     */

    public Goblin(int x, int y, World world){
        super(x, y, world);
    }

    /**
     *  The movement of the Goblin enemies. This move function is used when the goblin doesn't see the Player.
     *  the Goblin moves through the Labyrinth trying to find the player.
     */

    private void move3() {
        /*
        randomly tries out directions until one leads to a legal move, them moves there.
        moving backwards is not seen as legal unless absolutely necessary
         */

        boolean addDirec;
        ArrayList<Integer> directions = new ArrayList<>();
        for(int i = 1; i < 5; i++){
            addDirec = true;
            if (!Objects.equals(ahead(i), "+")) {
                if(this.getCurDirec() < 3){
                    if (i == (this.getCurDirec()%2)+1){
                        addDirec = false;
                    }
                }
                else{
                    if (i == (this.getCurDirec()%2)+3){
                        addDirec = false;
                    }
                }
                if(addDirec) {
                    directions.add(i);
                }
            }
        }
        if(directions.size() == 0){
            if(this.getCurDirec() < 3){
                directions.add((this.getCurDirec()%2)+1);
            }
            else {
                directions.add((this.getCurDirec()%2)+3);
            }
        }
        boolean loop = true;
        int direction = 0;
        while(loop) {
            direction = ThreadLocalRandom.current().nextInt(1, 4 + 1);
            if(directions.contains(direction)) {
                loop = false;
            }
        }

        this.setX(this.getX() + Direction.getDeltaX(direction));
        this.setY(this.getY() + Direction.getDeltaY(direction));
        this.setCurDirec(direction);
        isPlayerDead();
    }

    /**
     *  The movement of the Goblin enemies. THis move function is always called when the Goblin moves.
     *  It checks if the goblin can see the Player.
     *  If so, the goblin quickly charges towards him. If not, move3 id called.
     */

    void move() {
        /*
        checks for vision. does so by first checking if the player is on the same row/column, then checks if there
        are any walls in between blocking view. If the Goblin sees the player, it moves towards him twice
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
                this.setCurDirec(direction);
                isPlayerDead();
            }
            if(!this.getWorld().isDefeat()) {
                this.setX(this.getX() + Direction.getDeltaX(direction));
                this.setY(this.getY() + Direction.getDeltaY(direction));
                this.setCurDirec(direction);
                isPlayerDead();
            }
        }
        else{
            move3();
        }
    }
}

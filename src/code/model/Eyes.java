package code.model;

/**
 * the Eye enemies.
 * Eyes can move through walls and will not stop chasing the Player once they see them.
 *
 * @author Lennart Dreyer and Tilo von Eschwege
 * 
 * @version JDK 20.0.1, used APIs: VSCode and IntelliJ
 * 
 * **/
public class Eyes extends Enemies {

    /**
     * constructor for the eye-enemies
     * @param x the x Position of the Eye
     * @param y the y Position of the Eye
     * @param world the world the Eye belongs to, so the world of the game in this case. Used to see the map.
     */
    public Eyes(int x, int y, World world){
        super(x, y, world);
    }

    /**
     *Used to decide where the Eye should move. When the player is seen, the eye starts moving into the direction he
     * was seen until he's caught or seen again.
     */
    void setDirec(){
        if(this.getWorld().getPlayerX() == this.getX()) {
            if(this.getWorld().getPlayerY() < this.getY()){
                this.setCurDirec(1);
            }
            else{
                this.setCurDirec(2);
            }
        }
        else if(this.getWorld().getPlayerY() == this.getY()){
            if(this.getWorld().getPlayerX() < this.getX()){
                this.setCurDirec(3);
            }
            else{
                this.setCurDirec(4);
            }
        }

    }

    /**
     *  The movement of the Eye enemies. They start off by moving up until they spot the player,
     *  then they start chasing them.
     */
    void move(){
        setDirec();
        this.setX(this.getX() + Direction.getDeltaX(this.getCurDirec()));
        this.setY(this.getY() + Direction.getDeltaY(this.getCurDirec()));
        isPlayerDead();

        if(this.getX() <= 0 || this.getX() >= this.getWorld().getMap()[0].length - 1 ||this.getY() <= 0 || this.getY() >= this.getWorld().getMap()[0].length - 1) {
            if(this.getCurDirec() > 2){
                this.setCurDirec((this.getCurDirec() % 2) + 3);
            }
            else{
                this.setCurDirec((this.getCurDirec() % 2) + 1);
            }
        }
        setDirec();
    }
}
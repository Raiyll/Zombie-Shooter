import greenfoot.*;

public class Zombie extends Actor {
    private int speed = 1;

    public void act() {
        Actor player = getWorld().getObjects(Player.class).get(0);
        turnTowards(player.getX(), player.getY());
        move(speed);
    }
}

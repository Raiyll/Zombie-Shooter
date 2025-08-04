import greenfoot.*;

public class Bullet extends Actor {
    public Bullet() {
        setRotation(270); // Arah default (atas)
    }

    public void act() {
        move(10);
        if (isAtEdge()) getWorld().removeObject(this);
        else checkHit();
    }

    private void checkHit() {
        Zombie z = (Zombie)getOneIntersectingObject(Zombie.class);
            if (z != null) {
        GameWorld world = (GameWorld)getWorld();
        world.removeObject(z);
        world.removeObject(this);
        world.increaseScore(); // ⬅️ Tambahin skor
    }
    }
}

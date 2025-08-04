import greenfoot.*;

public class Player extends Actor {
    private int speed = 4;
    private int health = 3;
    private int shootCooldown = 0;
    private HealthBar healthBar;
    
    public void addedToWorld(World w) {
    healthBar = new HealthBar(health);
    w.addObject(healthBar, 700, 30); // pojok kanan atas
    }

    
    public void act() {
        moveControl();
        shoot();
        checkHit();
    
        if (shootCooldown > 0) {
            shootCooldown--;
        }
    }

    private void shoot() {
        if (Greenfoot.isKeyDown("space") && shootCooldown == 0) {
            getWorld().addObject(new Bullet(), getX(), getY());
            shootCooldown = 15; // bisa disesuaikan, makin kecil makin cepat tembaknya
        }
    }


    private void moveControl() {
        if (Greenfoot.isKeyDown("A")) move(-speed);
        if (Greenfoot.isKeyDown("D")) move(speed);
        if (Greenfoot.isKeyDown("W")) setLocation(getX(), getY() - speed);
        if (Greenfoot.isKeyDown("S")) setLocation(getX(), getY() + speed);
    }

    private void checkHit() {
    Zombie z = (Zombie)getOneIntersectingObject(Zombie.class);
    if (z != null) {
        getWorld().removeObject(z);
        health--;
        healthBar.loseHealth(1);

        if (health <= 0) {
            getWorld().showText("GAME OVER", getWorld().getWidth()/2, getWorld().getHeight()/2);
            Greenfoot.stop();
        }
    }
    }

}

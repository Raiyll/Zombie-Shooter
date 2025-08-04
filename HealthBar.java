import greenfoot.*;

public class HealthBar extends Actor {
    private int health;
    private int maxHealth;

    public HealthBar(int max) {
        maxHealth = max;
        health = max;
        updateBar();
    }

    public void loseHealth(int amount) {
        health -= amount;
        updateBar();
    }

    public int getHealth() {
        return health;
    }

    private void updateBar() {
        GreenfootImage img = new GreenfootImage(100, 15);
        img.setColor(Color.GRAY);
        img.fillRect(0, 0, 100, 15);
        img.setColor(Color.RED);
        img.fillRect(0, 0, (int)(100.0 * health / maxHealth), 15);
        setImage(img);
    }
}

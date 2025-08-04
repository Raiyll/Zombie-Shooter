import greenfoot.*;

public class GameWorld extends World {
    private int score = 0;
    public GameWorld() {
        super(800, 600, 1); 
        addObject(new Player(), 400, 300);
        spawnZombie();
        showScore();
        prepare();
    }

    public void act() {
        if (Greenfoot.getRandomNumber(100) < 2) {
            spawnZombie();
        }
    }

    public void spawnZombie() {
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = 0; 
        addObject(new Zombie(), x, y);
    }
    
    public void increaseScore() {
        score++;
        showScore();
    }
    
    private void showScore() {
        showText("Score: " + score, 70, 30);
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
    }
}

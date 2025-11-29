import java.io.Serializable;
import java.util.Random;

public class Enemy implements Serializable {
    private String name;
    private int maxHp;
    private int hp;
    private int minDamage;
    private int maxDamage;
    private boolean stunned;
    private boolean infectedOnScratch;
    
    public Enemy(String name, int maxHp, int minDamage, int maxDamage, boolean infectedOnScratch) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.stunned = false;
        this.infectedOnScratch = infectedOnScratch;
    }
    
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public boolean isStunned() { return stunned; }
    public void setStunned(boolean stunned) { this.stunned = stunned; }
    public boolean canInfectOnScratch() { return infectedOnScratch; }
    
    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }
    
    public int attack() {
        return new Random().nextInt(maxDamage - minDamage + 1) + minDamage;
    }
    
    public boolean isAlive() {
        return hp > 0;
    }
}
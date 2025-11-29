import java.io.Serializable;
import java.util.Random;

// Skill interface
interface Skill {
    void display();
    String getName();
    boolean isReady(int currentEnergy);
    int use();
    void tickCooldown();
    int getEnergyCost();
    int getCooldownTimer();
    int getMinDamage();
    int getMaxDamage();
}

// CombatSkill class
class CombatSkill implements Skill, Serializable {
    private String name;
    private int minDamage;
    private int maxDamage;
    private int energyCost;
    private int cooldownSeconds;
    private long lastUsedTime;
    private boolean onCooldown;
    
    public CombatSkill(String name, int minDamage, int maxDamage, int energyCost, int cooldownSeconds) {
        this.name = name;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.energyCost = energyCost;
        this.cooldownSeconds = cooldownSeconds;
        this.lastUsedTime = 0;
        this.onCooldown = false;
    }
    
    @Override
    public void display() {
        System.out.println("  " + name);
        System.out.println("    Damage: " + minDamage + "-" + maxDamage);
        System.out.println("    Energy: " + energyCost);
        System.out.println("    Cooldown: " + cooldownSeconds + " seconds");
        System.out.println();
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public boolean isReady(int currentEnergy) {
        return currentEnergy >= energyCost && !isOnCooldown();
    }
    
    @Override
    public int use() {
        this.lastUsedTime = System.currentTimeMillis();
        this.onCooldown = true;
        return new Random().nextInt(maxDamage - minDamage + 1) + minDamage;
    }
    
    @Override
    public void tickCooldown() {
        if (onCooldown) {
            long currentTime = System.currentTimeMillis();
            long elapsedSeconds = (currentTime - lastUsedTime) / 1000;
            if (elapsedSeconds >= cooldownSeconds) {
                onCooldown = false;
            }
        }
    }
    
    public boolean isOnCooldown() {
        tickCooldown();
        return onCooldown;
    }
    
    public int getRemainingCooldown() {
        if (!onCooldown) return 0;
        long currentTime = System.currentTimeMillis();
        long elapsedSeconds = (currentTime - lastUsedTime) / 1000;
        return (int) Math.max(0, cooldownSeconds - elapsedSeconds);
    }
    
    @Override
    public int getCooldownTimer() {
        return getRemainingCooldown();
    }
    
    @Override
    public int getEnergyCost() { return energyCost; }
    
    @Override
    public int getMinDamage() { return minDamage; }
    
    @Override
    public int getMaxDamage() { return maxDamage; }
}
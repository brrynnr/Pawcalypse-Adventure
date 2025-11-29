import java.io.Serializable;

// Abstract base class
public abstract class Character implements Serializable {
    protected String name;
    protected int maxHp;
    protected int hp;
    protected int maxEnergy;
    protected int energy;
    protected int level;
    
    public Character(String name, int maxHp, int maxEnergy) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.level = 1;
    }
    
    // Abstract methods
    public abstract void displayStats(int index);
    public abstract String getBackstory();
    
    // Common methods
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }
    public int getLevel() { return level; }
    
    public boolean isAlive() { return hp > 0; }
    
    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }
    
    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }
    
    public void restoreEnergy(int amount) {
        energy = Math.min(maxEnergy, energy + amount);
    }
    
    public void useEnergy(int amount) {
        energy = Math.max(0, energy - amount);
    }
    
    public void setLevel(int level) { this.level = level; }
    public void increaseMaxHp(int amount) { 
        maxHp += amount; 
        hp += amount;
    }
    public void increaseMaxEnergy(int amount) { 
        maxEnergy += amount; 
        energy += amount;
    }
}

// PlayerCharacter class
class PlayerCharacter extends Character {
    private String title;
    private String backstory;
    private int exp;
    private int maxLevel;
    private int katnipz;
    private boolean bloodthirsty;
    private int extraDamageStacks;
    private int purrability;
    private int infectionStacks;
    private Skill[] skills;
    private double escapeBonus;
    private double stunChance;
    private int finalMaxHp;
    private int finalMaxEnergy;
    
    public PlayerCharacter(String name, String title, String backstory,
                         int maxHp, int maxEnergy, int maxLevel,
                         Skill[] skills) {
        super(name, maxHp, maxEnergy);
        this.title = title;
        this.backstory = backstory;
        this.maxLevel = maxLevel;
        this.exp = 0;
        this.katnipz = 0;
        this.bloodthirsty = false;
        this.extraDamageStacks = 0;
        this.purrability = 0;
        this.infectionStacks = 0;
        this.skills = skills;
        this.escapeBonus = 0.0;
        this.stunChance = 0.0;
        this.finalMaxHp = maxHp;
        this.finalMaxEnergy = maxEnergy;
    }
    
    @Override
    public void displayStats(int index) {
        System.out.println("[" + index + "] " + name + " (" + title + ")");
        System.out.println("-----------------------------------------------------");
        System.out.println("Starting HP: " + hp + " | Final HP: " + finalMaxHp);
        System.out.println("Starting E: " + energy + " | Final E: " + finalMaxEnergy);
        System.out.println("Max Level: " + maxLevel);
        System.out.println();
        System.out.println("Backstory:");
        System.out.println(backstory);
        System.out.println();
        System.out.println("Skills:");
        for (Skill skill : skills) {
            skill.display();
        }
        System.out.println("==================================================================================\n");
    }
    
    @Override
    public String getBackstory() {
        return backstory;
    }
    
    // Combat-related methods - IMPROVED ENERGY REGEN
    public void regenEnergyBasicAttack() {
        energy += 15;  // Increased from 10 to 15
        if (energy > maxEnergy) energy = maxEnergy;
    }
    
    public void tickCooldowns() {
        for (Skill skill : skills) {
            skill.tickCooldown();
        }
    }
    
    public void gainExp(int xp, int worldLevelCap) {
        exp += xp;
        int needed = 100 + (level - 1) * 50;
        while (exp >= needed && level < maxLevel && level < worldLevelCap) {
            exp -= needed;
            level++;
            System.out.println("\n*** " + name + " leveled up to Level " + level + "! ***");
            applyBlessingChoice();
            
            // Calculate proper HP and Energy increases to reach final stats
            int hpIncrease = calculateHpIncrease();
            int energyIncrease = calculateEnergyIncrease();
            
            maxHp += hpIncrease;
            hp = Math.min(maxHp, hp + hpIncrease);
            maxEnergy += energyIncrease;
            energy = Math.min(maxEnergy, energy + energyIncrease);
            
            needed = 100 + (level - 1) * 50;
        }
    }
    
    private int calculateHpIncrease() {
        int levelsRemaining = maxLevel - level;
        if (levelsRemaining <= 0) return 0;
        return (finalMaxHp - maxHp) / levelsRemaining;
    }
    
    private int calculateEnergyIncrease() {
        int levelsRemaining = maxLevel - level;
        if (levelsRemaining <= 0) return 0;
        return (finalMaxEnergy - maxEnergy) / levelsRemaining;
    }
    
    private void applyBlessingChoice() {
        System.out.println("Choose a blessing from the Katz Society (you get only one):");
        System.out.println("[1] Xtra Damage (stackable, max 3)");
        System.out.println("[2] Increase HP (+200 max)");
        System.out.println("[3] Increase Energy (+100 max)");
        System.out.println("[4] Bloodthirsty (small lifesteal on kill)");
        System.out.println("[5] Increase Purrability (reduce incoming damage by 5 permanently)");
        int c = new java.util.Scanner(System.in).nextInt();
        switch(c) {
            case 1: 
                if (extraDamageStacks < 3) { 
                    extraDamageStacks++; 
                    System.out.println("Xtra Damage stacked! ("+extraDamageStacks+")"); 
                } else System.out.println("Already max stacks."); 
                break;
            case 2: 
                maxHp += 200; 
                hp += 200; 
                System.out.println("Max HP increased to " + maxHp); 
                break;
            case 3: 
                maxEnergy += 100; 
                energy += 100; 
                System.out.println("Max Energy increased to " + maxEnergy); 
                break;
            case 4: 
                bloodthirsty = true; 
                System.out.println("Bloodthirsty unlocked! You heal a bit after kills."); 
                break;
            case 5: 
                purrability += 5; 
                System.out.println("Purrability increased. Damage taken reduced by additional 5 permanently."); 
                break;
        }
    }
    
    // Getters and setters
    public Skill[] getSkills() { return skills; }
    public int getKatnipz() { return katnipz; }
    public void addKatnipz(int amount) { katnipz += amount; }
    public double getEscapeBonus() { return escapeBonus; }
    public double getStunChance() { return stunChance; }
    public int getExtraDamageStacks() { return extraDamageStacks; }
    public boolean isBloodthirsty() { return bloodthirsty; }
    public int getPurrability() { return purrability; }
    public int getInfectionStacks() { return infectionStacks; }
    public void addInfectionStack() { infectionStacks++; }
    public void setInfectionStacks(int stacks) { this.infectionStacks = stacks; }
    
    // New getters for private fields
    public int getMaxLevel() { return maxLevel; }
    public int getFinalMaxHp() { return finalMaxHp; }
    public int getFinalMaxEnergy() { return finalMaxEnergy; }
    
    public void setPassives(double escapeBonus, int purrability, double stunChance) {
        this.escapeBonus = escapeBonus;
        this.purrability = purrability;
        this.stunChance = stunChance;
    }
    
    public void setFinalStats(int finalHp, int finalEnergy) {
        this.finalMaxHp = finalHp;
        this.finalMaxEnergy = finalEnergy;
    }
}
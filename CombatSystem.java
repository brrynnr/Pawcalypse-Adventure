import java.util.*;

public class CombatSystem {
    private static final Random rand = new Random();
    private static final double CRIT_CHANCE = 0.10;
    private static final double CRIT_MULT = 1.5;
    
    public static void encounter(PlayerCharacter player, Enemy enemy, int worldLevelCap, boolean firstEnemyDefeated) {
        System.out.println("\n===================================================================================");
        System.out.println("                                ENEMY ENCOUNTER                                     ");
        System.out.println("===================================================================================");
        System.out.println(enemy.getName() + " appears!");
        
        Scanner scanner = new Scanner(System.in);
        
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n--- " + player.getName() + " vs " + enemy.getName() + " ---");
            System.out.println(player.getName() + " HP: " + player.getHp() + "/" + player.getMaxHp() + 
                             " | E: " + player.getEnergy() + " | Level: " + player.getLevel() + 
                             " | Katnipz: " + player.getKatnipz());
            System.out.println(enemy.getName() + " HP: " + enemy.getHp());
            
            // Show cooldowns for all skills
            Skill[] skills = player.getSkills();
            System.out.print("Cooldowns: ");
            for (int i = 1; i < skills.length; i++) {
                boolean isLocked = (i == 1 && player.getLevel() < 1) || 
                                  (i == 2 && player.getLevel() < 5) || 
                                  (i == 3 && player.getLevel() < 10);
                
                if (isLocked) {
                    System.out.print("[" + skills[i].getName() + ":locked] ");
                } else {
                    int remainingCooldown = skills[i].getCooldownTimer();
                    System.out.print("[" + skills[i].getName() + ":" + remainingCooldown + "s] ");
                }
            }
            System.out.println();
            
            // Player turn
            playerTurn(player, enemy, scanner);
            
            if (!enemy.isAlive()) {
                handleVictory(player, enemy, worldLevelCap, firstEnemyDefeated);
                return;
            }
            
            // Enemy turn
            enemyTurn(player, enemy);
            
            if (!player.isAlive()) {
                System.out.println(player.getName() + " has been defeated...");
                return;
            }
            
            // End of round effects
            endOfRoundEffects(player);
            System.out.println("-- End of Turn --");
        }
    }
    
    private static void playerTurn(PlayerCharacter player, Enemy enemy, Scanner scanner) {
        System.out.println("Choose action:");
        Skill[] skills = player.getSkills();
        
        System.out.println("[1] " + skills[0].getName() + " (" + skills[0].getMinDamage() + "-" + skills[0].getMaxDamage() + ")");
        for (int i = 1; i < skills.length; i++) {
            boolean isLocked = (i == 1 && player.getLevel() < 1) || 
                              (i == 2 && player.getLevel() < 5) || 
                              (i == 3 && player.getLevel() < 10);
            String lockStatus = isLocked ? " (locked)" : "";
            
            System.out.println("[" + (i + 1) + "] " + skills[i].getName() + lockStatus + " E:" + skills[i].getEnergyCost());
        }
        System.out.println("[" + (skills.length + 1) + "] Try to Run");
        
        int choice = getIntInputInRange(1, skills.length + 1, scanner);
        
        if (choice == skills.length + 1) {
            attemptEscape(player, enemy);
        } else {
            useSkill(player, enemy, skills[choice - 1]);
        }
    }
    
    private static void useSkill(PlayerCharacter player, Enemy enemy, Skill skill) {
        // Check if skill is locked
        Skill[] skills = player.getSkills();
        if ((skill == skills[1] && player.getLevel() < 1) ||
            (skill == skills[2] && player.getLevel() < 5) ||
            (skill == skills[3] && player.getLevel() < 10)) {
            System.out.println("This skill is locked! You need to reach the required level.");
            return;
        }
        
        if (!skill.isReady(player.getEnergy())) {
            System.out.println("Can't use that skill now. Check energy or cooldown.");
            return;
        }
        
        // Check if it's basic attack (skill 0) or energy skill
        boolean isBasicAttack = (skill == skills[0]);
        
        if (!isBasicAttack) {
            int energyCost = skill.getEnergyCost();
            player.useEnergy(energyCost);
        }
        
        int baseDamage = skill.use();
        
        // Apply skill scaling
        int totalDamage = baseDamage + (player.getLevel() * 2) + (player.getExtraDamageStacks() * 5);
        
        // Critical hit chance
        boolean crit = rand.nextDouble() < CRIT_CHANCE;
        if (crit) {
            totalDamage = (int) Math.round(totalDamage * CRIT_MULT);
            System.out.println(player.getName() + " used " + skill.getName() + " (CRITICAL) and dealt " + totalDamage + " damage!");
        } else {
            System.out.println(player.getName() + " used " + skill.getName() + " and dealt " + totalDamage + " damage!");
        }
        
        enemy.takeDamage(totalDamage);
        
        // Apply stun chance (for Klaw)
        if (player.getStunChance() > 0 && rand.nextDouble() < player.getStunChance()) {
            enemy.setStunned(true);
            System.out.println(">> " + enemy.getName() + " is stunned by the attack!");
        }
    }
    
    private static void attemptEscape(PlayerCharacter player, Enemy enemy) {
        double baseEscape = 0.2 + player.getEscapeBonus();
        if (rand.nextDouble() < baseEscape) {
            System.out.println("You barely escaped the fight, but you're still inside the building.");
            player.restoreEnergy(5);
        } else {
            System.out.println("Escape failed! The zombie grabs and scratches you deeply...");
            int scratch = 10 + rand.nextInt(25);
            player.takeDamage(scratch);
            System.out.println("You took " + scratch + " damage while fleeing!");
            
            player.addInfectionStack();
            System.out.println(">> YOU WERE SCRATCHED! The zombie virus is spreading through your veins...");
            System.out.println(">> Infection will deal damage at the end of each turn! (stacks " + player.getInfectionStacks() + ")");
        }
    }
    
    private static void enemyTurn(PlayerCharacter player, Enemy enemy) {
        if (enemy.isStunned()) {
            System.out.println(enemy.getName() + " is stunned and misses its turn.");
            enemy.setStunned(false);
        } else {
            int enemyDmg = enemy.attack();
            int totalReduction = player.getPurrability();
            enemyDmg = Math.max(0, enemyDmg - totalReduction);
            player.takeDamage(enemyDmg);
            System.out.println(enemy.getName() + " attacked and dealt " + enemyDmg + " damage!");
        }
    }
    
    private static void endOfRoundEffects(PlayerCharacter player) {
        // Infection deals damage every turn
        if (player.getInfectionStacks() > 0) {
            int infectionDamage = 3 * player.getInfectionStacks();
            player.takeDamage(infectionDamage);
            System.out.println(">> The zombie virus deals " + infectionDamage + " damage! (infection stacks: " + player.getInfectionStacks() + ")");
            
            if (!player.isAlive()) {
                System.out.println("The infection has consumed you... You succumb to the zombie virus.");
                return;
            }
        }
        
        // IMPROVED ENERGY REGEN - Increased from 10 to 15
        player.regenEnergyBasicAttack();
        player.tickCooldowns();
    }
    
    private static void handleVictory(PlayerCharacter player, Enemy enemy, int worldLevelCap, boolean firstEnemyDefeated) {
        System.out.println("You defeated " + enemy.getName() + "!");
        
        if (!firstEnemyDefeated) {
            System.out.println("\n*** " + player.getName() + " leveled up to Level 2 for defeating the first enemy! ***");
            player.setLevel(2);
            
            int hpIncrease = (player.getFinalMaxHp() - player.getMaxHp()) / (player.getMaxLevel() - 2);
            int energyIncrease = (player.getFinalMaxEnergy() - player.getMaxEnergy()) / (player.getMaxLevel() - 2);
            
            player.increaseMaxHp(hpIncrease);
            player.increaseMaxEnergy(energyIncrease);
        } else {
            int xp = 30 + rand.nextInt(71);
            int katnip = 10 + rand.nextInt(41);
            player.addKatnipz(katnip);
            System.out.println("Gained " + xp + " EXP and +" + katnip + " Katnipz.");
            player.gainExp(xp, worldLevelCap);
        }
        
        if (player.isBloodthirsty()) {
            int heal = Math.min(player.getMaxHp() - player.getHp(), 20 + rand.nextInt(31));
            player.heal(heal);
            System.out.println("Bloodthirsty heals " + heal + " HP.");
        }
    }
    
    private static int getIntInputInRange(int lo, int hi, Scanner scanner) {
        int v;
        while (true) {
            try {
                System.out.print("> ");
                v = Integer.parseInt(scanner.nextLine().trim());
                if (v < lo || v > hi) throw new Exception();
                return v;
            } catch (Exception e) { 
                System.out.println("Please enter a number between " + lo + " and " + hi + "."); 
            }
        }
    }
}
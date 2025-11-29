import java.util.*;

public class Game {
    private static final Random rand = new Random();

    // Character Factory methods - EXACT FINAL STATS AS SPECIFIED
    public static PlayerCharacter createWhisker() {
        Skill[] skills = {
            new CombatSkill("Basic Swipe", 12, 20, 0, 0),
            new CombatSkill("Scratch", 20, 30, 30, 3),
            new CombatSkill("Yarn Trap", 50, 70, 50, 8),
            new CombatSkill("Omega Meow", 70, 100, 120, 30)
        };
        
        PlayerCharacter whisker = new PlayerCharacter(
            "Whisker", "Brawler Feline", 
            "Whiskers is a mainecoon who is jolly and always likes to play with friends. Brave but cautious and the leader of the team.",
            350, 100, 15, skills
        );
        whisker.setPassives(0.0, 5, 0.0);
        whisker.setFinalStats(2500, 500); // EXACT FINAL STATS
        return whisker;
    }
    
    public static PlayerCharacter createLuna() {
        Skill[] skills = {
            new CombatSkill("Basic Pounce", 8, 15, 0, 0),
            new CombatSkill("Snow Pounce", 10, 15, 35, 6),
            new CombatSkill("Arctic Daggers", 20, 30, 25, 3),
            new CombatSkill("Sub-Zero", 120, 150, 450, 25)
        };
        
        PlayerCharacter luna = new PlayerCharacter(
            "Luna", "Snow Assassin",
            "Luna used to sneak into the teacher's lounge for snacks, developing a knack for moving silently; she can slip past zombies with ease.",
            250, 120, 15, skills
        );
        luna.setPassives(0.3, 2, 0.0);
        luna.setFinalStats(1500, 700); // EXACT FINAL STATS
        return luna;
    }
    
    public static PlayerCharacter createKlaw() {
        Skill[] skills = {
            new CombatSkill("Basic Claw", 15, 25, 0, 0),
            new CombatSkill("Heavy Claw Swipe", 35, 45, 250, 5),
            new CombatSkill("Block Push", 25, 30, 150, 7),
            new CombatSkill("TitanTail Slam", 50, 80, 500, 35)
        };
        
        PlayerCharacter klaw = new PlayerCharacter(
            "Klaw", "Muscle Kat",
            "A stray who wandered into the campus gym. Klaw became famous for dragging away entire lunch trays. Now he uses his strength to protect the team.",
            450, 150, 15, skills
        );
        klaw.setPassives(0.0, 3, 0.2);
        klaw.setFinalStats(3500, 1000); // EXACT FINAL STATS
        return klaw;
    }

    // Enemy Factory methods - WORLD 1 (BALANCED)
    public static Enemy generateWorld1Enemy(int playerLevel) {
        int baseHp = 30 + (playerLevel * 20);
        int baseMinD = 3 + (playerLevel * 1);
        int baseMaxD = 6 + (playerLevel * 1);
        
        int roll = rand.nextInt(3);
        switch (roll) {
            case 0: return new Enemy("Zombie Student", baseHp, baseMinD, baseMaxD, false);
            case 1: return new Enemy("Zombie Professor", baseHp + 25, baseMinD + 1, baseMaxD + 1, false);
            default: return new Enemy("Mutated Librarian", baseHp + 40, baseMinD + 2, baseMaxD + 2, false);
        }
    }
    
    public static Enemy generateWorld1MiniBoss(int playerLevel) {
        int baseHp = 80 + (playerLevel * 30);
        int baseMinD = 6 + (playerLevel * 1);
        int baseMaxD = 12 + (playerLevel * 2);
        return new Enemy("Zombie Janitor (MiniBoss)", baseHp, baseMinD, baseMaxD, true);
    }

    // Enemy Factory methods - WORLD 2 (BALANCED)
    public static Enemy generateWorld2Enemy(int playerLevel) {
        int baseHp = 80 + (playerLevel * 40);
        int baseMinD = 8 + (playerLevel * 2);
        int baseMaxD = 15 + (playerLevel * 2);
        
        int roll = rand.nextInt(4);
        switch (roll) {
            case 0: 
                return new Enemy("Gym Zombie", baseHp, baseMinD, baseMaxD, true);
            case 1: 
                return new Enemy("Security Guard Zombie", baseHp + 50, baseMinD + 2, baseMaxD + 2, true);
            case 2: 
                return new Enemy("Mutated Athlete", baseHp + 70, baseMinD + 3, baseMaxD + 3, true);
            default: 
                return new Enemy("Lab Experiment Zombie", baseHp + 60, baseMinD + 4, baseMaxD + 2, true);
        }
    }
    
    public static Enemy generateWorld2MiniBoss(int playerLevel) {
        int baseHp = 250 + (playerLevel * 50);
        int baseMinD = 12 + (playerLevel * 2);
        int baseMaxD = 22 + (playerLevel * 3);
        return new Enemy("Zombie Dean (MiniBoss)", baseHp, baseMinD, baseMaxD, true);
    }

    public static Enemy generateWorld2Boss(int playerLevel) {
        int baseHp = 500 + (playerLevel * 70);
        int baseMinD = 18 + (playerLevel * 3);
        int baseMaxD = 30 + (playerLevel * 4);
        return new Enemy("MUTATED SCIENCE TEACHER (BOSS)", baseHp, baseMinD, baseMaxD, true);
    }

    public void start() {
        System.out.println("\nStarting Pawcalypse Adventure...\n");
        showStory();
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Press '1' to continue to character selection: ");
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("1")) break;
            System.out.print("Invalid input! Please press '1' to continue: ");
        }

        PlayerCharacter chosen = chooseCharacter(scanner);
        System.out.println("\nYou have chosen: " + chosen.getName() + "!");

        loadWorld1(chosen);
        gameLoop(chosen);
    }

    private void showStory() {
        System.out.println("=================================== STORY INTRO ==================================");
        String story = "In the school CIT-University, 3 katz are forced to survive " +
                "in an apocalyptic world where all students and school staff are " +
                "turned into flesh eating zombies. These katz will either fight " +
                "or run away from these foes, to collect katnipz and escape the ever-haunting grounds.";

        System.out.println(story);
        System.out.println("\nYour journey begins now...");
    }

    private PlayerCharacter chooseCharacter(Scanner scanner) {
        PlayerCharacter whisker = createWhisker();
        PlayerCharacter luna = createLuna();
        PlayerCharacter klaw = createKlaw();

        PlayerCharacter[] characters = { whisker, luna, klaw };

        while (true) {
            System.out.println("\n===================================================================================");
            System.out.println("                               Choose Your Character");
            System.out.println("===================================================================================\n");

            for (int i = 0; i < characters.length; i++) {
                characters[i].displayStats(i + 1);
            }

            int choice;
            while (true) {
                System.out.print("Enter your choice [1]Whisker [2]Luna [3]Klaw: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    if (choice >= 1 && choice <= 3) break;
                }
                System.out.println("Invalid input! Please enter 1, 2, or 3.");
                scanner.nextLine();
            }

            PlayerCharacter chosen = characters[choice - 1];
            System.out.println("\nYou chose: " + chosen.getName());
            System.out.println("\nAre you sure you want to use this character?");
            System.out.println("[1] Confirm");
            System.out.println("[2] Change character");

            int confirm;
            while (true) {
                System.out.print("\nEnter your choice: ");
                if (scanner.hasNextInt()) {
                    confirm = scanner.nextInt();
                    if (confirm == 1 || confirm == 2) break;
                }
                System.out.println("Invalid input! Please enter 1 or 2.");
                scanner.nextLine();
            }

            if (confirm == 1) {
                return chosen;
            } else {
                System.out.println("\nReturning to character selection...\n");
            }
        }
    }

    private void loadWorld1(PlayerCharacter chosen) {
        System.out.print("\nLoading");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(600);
                System.out.print(".");
            }
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\n");
        
        System.out.println("===================================================================================\n");
        System.out.println("                        World 1: NGE Building - 1st Floor                          \n");
        System.out.println("===================================================================================\n");
        System.out.println(chosen.getName() + " woke up in the first floor of the NGE building...");
        System.out.println("\tFIGHT YOUR WAY UP TO THE TOP AND SURVIVE.\n");
    }

    private void loadWorld2(PlayerCharacter chosen) {
        System.out.print("\nLoading World 2");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(600);
                System.out.print(".");
            }
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\n");
        
        System.out.println("===================================================================================");
        System.out.println("                        World 2: RTL Building - The Descent                        ");
        System.out.println("===================================================================================");
        System.out.println(chosen.getName() + " escaped NGE Building, but the RTL Building holds darker secrets...");
        System.out.println("Rumors say the science teachers were experimenting with something dangerous.");
        System.out.println("\tFIND THE SOURCE OF THE OUTBREAK BEFORE IT SPREADS FURTHER!");
        System.out.println();
        System.out.println("New Challenges:");
        System.out.println("- Lab experiments gone wrong");
        System.out.println("- Science Teacher boss guarding research data");
        System.out.println("- Find clues about World 3");
        System.out.println("===================================================================================\n");
    }

    private void loadWorld3(PlayerCharacter player) {
        System.out.print("\nLoading World 3");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(600);
                System.out.print(".");
            }
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\n");
        
        System.out.println("===================================================================================");
        System.out.println("                        World 3: ADMIN BUILDING - The Source                       ");
        System.out.println("===================================================================================");
        System.out.println(player.getName() + " has reached the heart of the outbreak!");
        System.out.println("The Admin Building holds the final secret to ending this nightmare.");
        System.out.println("\tCONFRONT THE MASTERMIND AND SAVE WHAT REMAINS OF YOUR WORLD!");
        System.out.println();
        System.out.println("Final Challenges:");
        System.out.println("- The most powerful mutated creatures");
        System.out.println("- Uncover the truth behind the outbreak");
        System.out.println("- Final confrontation with the source");
        System.out.println("===================================================================================\n");
        
        System.out.println("World 3 is under development! Coming soon...");
        System.out.println("\nThanks for playing PAWCALYPSE ADVENTURES!");
        System.exit(0);
    }

    // Game Flow - World 1 -> World 2 -> World 3
    void gameLoop(PlayerCharacter player) {
        int world = 1;

        while (true) {
            if (!player.isAlive()) { 
                System.out.println("You lost chuchu. Game Over."); 
                break; 
            }

            if (world == 1) {
                System.out.println("\n=== Welcome to NGE Building ===");
                System.out.println("Fight your way to survive - World 1\n");
                boolean world1Completed = playWorld1(player, 5);
                if (!player.isAlive()) break;
                if (world1Completed) {
                    world = 2;
                }
            } else if (world == 2) {
                loadWorld2(player);
                boolean world2Completed = playWorld2(player, 10);
                if (!player.isAlive()) break;
                if (world2Completed) {
                    world = 3;
                }
            } else if (world == 3) {
                loadWorld3(player);
                break;
            }
        }
        
        System.out.println("Thanks for playing PAWCALYPSE ADVENTURES.");
    }

    // World 1 - returns true if completed
    boolean playWorld1(PlayerCharacter player, int worldLevelCap) {
        int steps = 0;
        boolean miniBossDefeated = false;
        boolean firstEnemyDefeated = false;

        while (player.isAlive() && (player.getLevel() < worldLevelCap || !miniBossDefeated)) {
            System.out.println("\nPress [1] to walk forward");
            getIntInputInRange(1,1);
            steps++;

            int r = rand.nextInt(100);
            if (r < 65) {
                Enemy e = (player.getLevel() == 5 && !miniBossDefeated) ? 
                    generateWorld1MiniBoss(player.getLevel()) : generateWorld1Enemy(player.getLevel());
                CombatSystem.encounter(player, e, worldLevelCap, firstEnemyDefeated);
                if (!firstEnemyDefeated) firstEnemyDefeated = true;
                
                if (e.getName().equals("Zombie Janitor (MiniBoss)") && e.getHp() <= 0) {
                    miniBossDefeated = true;
                    System.out.println("\n>> MiniBoss defeated! You found the bridge to RTL Building!");
                }
            } else if (r < 75) {
                randomEventFind(player);
            } else {
                safeRoom(player);
            }
        }

        if (player.isAlive() && miniBossDefeated) {
            System.out.println("\nWORLD 1 CLEARED! You found the bridge to RTL Building!");
            System.out.println("Proceed to World 2? [1] Yes [2] No");
            if (getIntInputInRange(1,2) == 1) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    // World 2 - returns true if completed (REMOVED CHECK STATUS OPTION)
    boolean playWorld2(PlayerCharacter player, int worldLevelCap) {
        int floor = 4;
        int steps = 0;
        boolean miniBossDefeated = false;
        boolean bossDefeated = false;
        boolean foundResearchData = false;
        
        System.out.println("Starting at Floor " + floor + " - The science labs hold the answers!");

        while (player.isAlive() && floor > 0 && !bossDefeated) {
            System.out.println("\n--- Floor " + floor + " ---");
            // REMOVED THE "CHECK STATUS" OPTION - ONLY PRESS 1 TO EXPLORE
            System.out.println("Press [1] to explore");
            
            // Only accept input 1 now
            getIntInputInRange(1,1);
            
            steps++;
            
            int encounterChance = 70 - (floor * 5);
            int eventChance = 85 - (floor * 5);
            
            int r = rand.nextInt(100);
            if (r < encounterChance) {
                if (floor == 1 && !bossDefeated) {
                    Enemy boss = generateWorld2Boss(player.getLevel());
                    System.out.println("\n!!! BOSS ENCOUNTER !!!");
                    System.out.println(boss.getName() + " stands guard over the research lab!");
                    CombatSystem.encounter(player, boss, worldLevelCap, true);
                    
                    if (!boss.isAlive()) {
                        bossDefeated = true;
                        foundResearchData = true;
                        System.out.println("\n>> BOSS DEFEATED! You found the research data!");
                        System.out.println("The data points to the ADMIN BUILDING as the outbreak source!");
                        break;
                    }
                } else if (floor == 2 && !miniBossDefeated) {
                    Enemy miniBoss = generateWorld2MiniBoss(player.getLevel());
                    System.out.println("\n!!! MINI BOSS ENCOUNTER !!!");
                    CombatSystem.encounter(player, miniBoss, worldLevelCap, true);
                    
                    if (!miniBoss.isAlive()) {
                        miniBossDefeated = true;
                        System.out.println("\n>> MiniBoss defeated! You found a keycard for the main lab!");
                    }
                } else {
                    Enemy e = generateWorld2Enemy(player.getLevel());
                    CombatSystem.encounter(player, e, worldLevelCap, true);
                }
                
                if (!player.isAlive()) break;
                
            } else if (r < eventChance) {
                world2RandomEvent(player, floor);
            } else {
                world2SafeRoom(player, floor);
            }
            
            // Progress through floors
            if (steps % 3 == 0 || (floor == 2 && miniBossDefeated)) {
                floor--;
                if (floor > 0) {
                    System.out.println("\n>>> Descended to Floor " + floor + "! <<<");
                    
                    if (rand.nextDouble() < 0.3) {
                        betweenFloorsEvent(player);
                    }
                    
                    // Special events on specific floors
                    if (floor == 3) {
                        System.out.println("You find lab notes: 'The mutation serum came from Admin Building...'");
                    } else if (floor == 2 && !miniBossDefeated) {
                        System.out.println("A locked door blocks your path. You need to find the keycard!");
                    }
                }
            }
        }

        if (player.isAlive() && bossDefeated) {
            return completeWorld2(player, foundResearchData);
        }
        return false;
    }

    boolean completeWorld2(PlayerCharacter player, boolean foundResearchData) {
        System.out.println("\n\n******************************************************************");
        System.out.println("                   W O R L D  2  C L E A R E D !");
        System.out.println("******************************************************************");
        System.out.println(player.getName() + " has uncovered the truth!");
        System.out.println("The research data reveals:");
        System.out.println("- The outbreak started in the ADMIN BUILDING");
        System.out.println("- Someone was experimenting with genetic modification");
        System.out.println("- The principal has been missing since the outbreak began");
        System.out.println();
        
        // World 2 completion rewards
        int bonusKatnipz = 200 + rand.nextInt(100);
        player.addKatnipz(bonusKatnipz);
        System.out.println("Found confidential funds: +" + bonusKatnipz + " Katnipz!");
        
        // Level up for world completion
        if (player.getLevel() < 15) {
            player.setLevel(player.getLevel() + 1);
            System.out.println("Gained a level for world completion! Now Level " + player.getLevel());
        }
        
        System.out.println("\nThe final challenge awaits in WORLD 3: ADMIN BUILDING");
        System.out.println("Find the source of the outbreak and end this nightmare!");
        System.out.println("******************************************************************\n");
        
        System.out.println("Proceed to World 3? [1] Yes [2] No");
        
        int choice = getIntInputInRange(1, 2);
        if (getIntInputInRange(1,2) == 1) {
            return true;
        } else {
            return false;
        }
    }

    // World Events and Helper Methods
    void randomEventFind(PlayerCharacter player) {
        int r = rand.nextInt(100);
        if (r < 50) {
            int found = 15 + rand.nextInt(50);
            player.addKatnipz(found);
            System.out.println("You found a stash! +" + found + " Katnipz.");
        } else {
            int heal = 80 + rand.nextInt(120);
            player.heal(heal);
            System.out.println("You found a safe stash: recovered " + heal + " HP.");
        }
    }

    void safeRoom(PlayerCharacter player) {
        System.out.println("You found a quiet classroom. Resting...");
        int heal = 100 + rand.nextInt(100);
        player.heal(heal);
        player.restoreEnergy(80);
        System.out.println("Recovered " + heal + " HP and 80 Energy.");
    }

    // World 2 Specific Events
    void world2RandomEvent(PlayerCharacter player, int currentFloor) {
        int r = rand.nextInt(100);
        
        if (r < 40) {
            int found = 20 + (rand.nextInt(60) + (4 - currentFloor) * 10);
            player.addKatnipz(found);
            System.out.println("You found lab supplies! +" + found + " Katnipz.");
        } else if (r < 60) {
            int heal = 60 + (rand.nextInt(80) + currentFloor * 10);
            player.heal(heal);
            System.out.println("You found a first aid kit! Recovered " + heal + " HP.");
        } else if (r < 75) {
            int energy = 50 + rand.nextInt(50);
            player.restoreEnergy(energy);
            System.out.println("You found energy drinks in the break room! Restored " + energy + " Energy.");
        } else if (r < 85) {
            System.out.println("You find torn lab notes: '...admin building...principal's office...serum...'");
            System.out.println("This might be important for what's coming next!");
        } else {
            int damage = 20 + rand.nextInt(30);
            player.takeDamage(damage);
            System.out.println("A chemical spill! Took " + damage + " damage.");
        }
    }

    void world2SafeRoom(PlayerCharacter player, int currentFloor) {
        String[] roomTypes = {
            "abandoned lab", "storage closet", "teacher's lounge", "empty classroom"
        };
        String room = roomTypes[rand.nextInt(roomTypes.length)];
        
        System.out.println("You found a secure " + room + ". Resting...");
        
        int heal = 80 + (rand.nextInt(100) + currentFloor * 15);
        int energy = 60 + (rand.nextInt(40) + currentFloor * 10);
        
        player.heal(heal);
        player.restoreEnergy(energy);
        
        System.out.println("Recovered " + heal + " HP and " + energy + " Energy.");
    }

    void betweenFloorsEvent(PlayerCharacter player) {
        int event = rand.nextInt(3);
        switch (event) {
            case 0:
                System.out.println("Strange gurgling sounds echo through the stairwell...");
                break;
            case 1:
                System.out.println("You pass a bulletin board with missing posters...");
                System.out.println("The principal has been missing since the outbreak began.");
                break;
            case 2:
                int katnipz = 10 + rand.nextInt(20);
                player.addKatnipz(katnipz);
                System.out.println("Found emergency supplies! +" + katnipz + " Katnipz.");
                break;
        }
    }

    // REMOVED displayPlayerStatus method since it's no longer used

    // Helper methods
    int getIntInputInRange(int lo, int hi) {
        Scanner scanner = new Scanner(System.in);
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
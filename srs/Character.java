public class Character {


    String name;
    int health;
    int maxHealth;
    int level;
    int xp;
    double gold;
    boolean isAlive;
    char type;
    String[] inventory;



    public Character(String name, char type){
        this.name = name;
        this.type = type;
        this.maxHealth=100;
        this.health = maxHealth;
        this.level=1;
        this.xp=2000;
        this.gold=0;
        this.isAlive=true;
        this.type=type;
        this.inventory = new String[]{"Sword", "Shield", "Potion"};




    }


    void printCharacterSheet(){
        System.out.println();
        System.out.println("==== CHARACTER SHEET ====");

        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Max Health: " + maxHealth);
        System.out.println("Level: " + level);
        System.out.println("XP: " + xp);
        System.out.println("Gold: " +gold);
        System.out.println("Is Alive: " + isAlive);
        System.out.println("Charater type: " + type);

        System.out.println(  );

        System.out.println("Inventory: ");
        for (String item : inventory){

            System.out.println(" - " + item);
        }

    }

    boolean isHealthCritical() {
        System.out.println();

        if (health < ((maxHealth / 100) * 25) && health > 0) {
            System.out.println("CRITICAL HEALTH!");
            return true;

        } else {

            return false;
        }
    }

    boolean isAlive(){
        if(health<=0){
            return false;
        }else{
            return true;
        }
    }

    void levelUp () {
        System.out.println();
        System.out.println("==== STATUS ====");
        if (xp > 1000 * level) {
            System.out.println("Ready to level up");
        } else {
            System.out.println("Not ready to level up");
        }
    }

    void showInventory(){
        System.out.println();
        System.out.println("==== Items in inventory ====");
        System.out.println( inventory.length + " Items: ");
        for(int i = 0; i < inventory.length; i++){
            System.out.println("-" + inventory[i]);
        }
    }

    void incomingDamage(int damage){
        System.out.println();
        System.out.println("==== COMBAT ====");
        int healthBefore = health;
        health -= damage;

        System.out.println("Your " + type + " has taken " + damage + " damage");
        System.out.println("Health: " + healthBefore + " --> " + health);

        if(isAlive()){
            System.out.println("Charachter is still alive!");
        }else{
            System.out.println("Character had died");
        }
    }

    void heal(int amount) {
        System.out.println();
        System.out.println("==== Healing ====");
        int beforeHeal = health;
        if (health > 0) {
            health += amount ;
            System.out.println("Your character has healed up " + amount);
            System.out.println("Health: " + beforeHeal + "--> " + health);
        } else {
            System.out.println("Your character is dead and cannot heal");


        }
    }

    void addXp(double amount){
        System.out.println();
        System.out.println("==== XP ====");
        xp +=amount;
        System.out.println(name + " gets " + amount + " xp!");
        System.out.println("Total xp is: " + xp);


    }

    void addGold(double amount){
        System.out.println();
        System.out.println("==== GOLD STATUS ====");
        gold+=amount;
        System.out.println(name + " gets " + amount + " extra gold");
        System.out.println("total gold is: " + gold);

    }

    boolean removeGold(double amount) {
        gold -= amount;
        if (gold > 0) {
            System.out.println("Gold removed: " + amount);
            System.out.println("Total gold: " + gold);
            return true;
        }else{
            System.out.println("Cannot remove gold...");
            return false;
        }
    }

    double getHealthPercentage(){
        System.out.println();
        System.out.println("==== CHARACTERS HEALTH ====");
        double healthPercentage = (double) health/maxHealth * 100;
        System.out.println("Character has " + healthPercentage + " % health");
        return healthPercentage;



    }

    void battle(Character enemy, Character hero) {



        System.out.println();
        System.out.println("==== THE BATTLE BEGINS ====");


        while (hero.health > 0 && enemy.health > 0) {

            int heroAttack = (int)(Math.random()*50) + 1;
            int enemyAttack = (int)(Math.random()*50) + 1;

            enemy.health -= heroAttack;
            if(enemy.health<0){
                enemy.health=0;
            }
            System.out.println(enemy.name + " hits " + hero.name + " with " + heroAttack  + " damage!");

            hero.health -= enemyAttack;
            System.out.println(hero.name + " hits " + enemy.name + " with " + enemyAttack  + " damage!");
            if(hero.health<0){
                hero.health=0;
            }

            System.out.println("----------------------------------------");
            System.out.println("Hero health is now at: " + hero.health);
            System.out.println("Enemy health is now at: " + enemy.health);
            System.out.println("----------------------------------------");


        }

        if(hero.health<=0 && enemy.health>0){
            System.out.println("Enemy has won the battle!!");

        }else if(enemy.health <=0 && hero.health>0){
            System.out.println("Hero has won the battle");
        } else{
            System.out.println("DRAW!");
        }
    }
}




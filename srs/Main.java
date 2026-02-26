
void main() {
    Character hero = new Character("Hero", 'W');
    Character enemy = new Character("Enemy", 'S');

    hero.printCharacterSheet();
    hero.isHealthCritical();
    hero.isAlive();
    hero.levelUp();
    hero.showInventory();
    hero.incomingDamage(0);
    hero.heal(0);
    hero.addXp(50);
    hero.addGold(20.00);
    hero.removeGold(10);
    hero.getHealthPercentage();

    System.out.println();
    System.out.println("-----SECOND CHARACTER-----");

    enemy.printCharacterSheet();
    enemy.isHealthCritical();
    enemy.isAlive();
    enemy.levelUp();
    enemy.showInventory();
    enemy.incomingDamage(0);
    enemy.heal(0);
    enemy.addXp(40);
    enemy.addGold(10.00);
    enemy.removeGold(5);
    enemy.getHealthPercentage();

    //Battle starter her
    hero.battle(hero,enemy);



}






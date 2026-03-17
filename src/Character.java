import java.util.Random;

public class Character {
    Random random = new Random();

    String name;
    int health;
    int level;
    boolean isAlive;

    Character(String name, int health, int level, boolean isAlive){
        this.name = name;
        this.health = health;
        this.level = level;
        this.isAlive = isAlive;
    }

    void attack(Character enemy){
        int takehealth = random.nextInt(10, 20);
        enemy.health -= takehealth;
        if(enemy.health <= 0){
            enemy.health = 0;
            enemy.isAlive = false;
        }
        System.out.println(enemy.name + " remaining health is: " + enemy.health);
    }
    void heal(){
        if(!isAlive) return;
        int heal = random.nextInt(10, 20);
        this.health += heal;
        if(health > 100){
            health = 100;
        }
        System.out.println("You're lucky you healed and your hp is " + health);
    }
    void lvlUp() {
        level++;
        health += 5;
        if(health > 100){
            health = 100;
        }
        System.out.println("After the round " + name + " level is " + level +
                " \nAnd health now is: " + health);
    }
}

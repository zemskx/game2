import java.util.Random;

public class Main {

    public static void main(String [] args){

        Character Thomas = new Character("Thomas", 100, 1, true);
        Character Kyle = new Character("Kyle", 100, 1, true);
        Random random = new Random();

        int round = 1;

        while(Thomas.isAlive && Kyle.isAlive){

            int r1 = random.nextInt(1,101);
            int r2 = random.nextInt(1,101);

            System.out.println("Round " + round);

            Thomas.attack(Kyle);
            if(!Kyle.isAlive){
                break;
            }

            if(Kyle.health <= 60 && r1 < 30){
                Kyle.heal();
            }

            Kyle.attack(Thomas);
            if(!Thomas.isAlive){
                break;
            }

            if(Thomas.health <= 60 && r2 < 30){
                Thomas.heal();
            }
            round++;
            Thomas.lvlUp();
            Kyle.lvlUp();
            System.out.println("******************");
        }
        if(Thomas.isAlive){
            System.out.println("Game is finished Thomas won");
        }
        else if(Kyle.isAlive){
            System.out.println("Game is finished Kyle won");
        }
        System.out.println("******************");
    }
}

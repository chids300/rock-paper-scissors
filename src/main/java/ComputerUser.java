import java.util.Random;
public class ComputerUser extends User {

    final private Random rand = new Random();


    public ComputerUser(){
        setName();
    }

    @Override
    void setName() {
        name = "Computer";
    }

    @Override
    int playTurn() {

        // returns random number between 0 and 2
        return rand.nextInt(3);
    }

}

public class Game {

    User user1;
    User user2;

    public Game(User user1, User user2){
        this.user1 = user1;
        this.user2 = user2;
    }

    public void runGame() {
        GameItem[] items = { new Rock(), new Paper(), new Scissor()};

        while(true) {

            int user1Move = user1.playTurn();
            int user2Move = user2.playTurn();

            // first check if player 1 won
            if(items[user1Move].beatsItem(items[user2Move])){


            }

            // now check if player 2 won
            else if(items[user2Move].beatsItem(items[user1Move])){
                // player 2 wins

            }

            // draw here
            else{

            }



        }


    }

}

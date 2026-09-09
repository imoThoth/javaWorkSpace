import main.WinLoss;

public class WordleGame {

    private String answer;

    public WordleGame(){
        this("Victory");
    }

    public WordleGame(String answer){
        this.answer = answer;
    }

    public WinLoss guess(String userGuess){

        //        if(userGuess.equals("Victory")){
//           return WinLoss.WIN;
//        }else{
//            return WinLoss.LOSS;
//        }
        return userGuess.equals(answer) ? WinLoss.WIN : WinLoss.LOSS;
    }
}

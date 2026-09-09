import main.WinLoss;
import org.junit.Test;

import static org.junit.Assert.*;

public class WinWordleTest {

    @Test
    public void canCreateWordleGame(){
        WordleGame game = new WordleGame();

        assertNotNull(game);
    }

    @Test
    public void canWinWordle(){
        WordleGame game = new WordleGame();
        WinLoss playerOutput = game.guess("Victory");
        assertEquals(WinLoss.WIN, playerOutput);
    }

    @Test
    public void supplyingWords(){
        WordleGame game = new WordleGame("Potatoes");
        WinLoss playerOuput = game.guess("Potatoes");
        assertEquals(WinLoss.WIN, playerOuput);
    }


}

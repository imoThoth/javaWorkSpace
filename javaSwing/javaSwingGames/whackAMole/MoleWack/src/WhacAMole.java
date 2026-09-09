import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class WhacAMole {

    //Create game window, by setting width and height
    int boardWidth = 600;
    int boardHeight = 650; //extra 50px for score panel

    JFrame frame = new JFrame("Mario: Whac A Mole");
    //Text Panel
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    //Board Panel
    JPanel boardPanel = new JPanel();
    JButton[] board = new JButton[9];
    //add images
    ImageIcon moleIcon;
    ImageIcon plantIcon;

    //Keep track of tiles
    JButton currentMoleTile;
    JButton currentPlantTile;
    Random random = new Random();
    Timer setMoleTimer;
    Timer setPlantTimer;
    int score;


    public WhacAMole(){
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); // frame set to centre
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        //Create Text and Panel for Score Board
        textLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Score: 0");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        frame.add(textPanel, BorderLayout.NORTH); //forces textPanel to top of border

        //Create Panel for board
        boardPanel.setLayout(new GridLayout(3, 3));
//        boardPanel.setBackground(Color.BLACK);
        frame.add(boardPanel);

        //Load Images
//        plantIcon = new ImageIcon(getClass().getResource("resource/images/piranha.png")); does not resize image
        Image plantImg = new ImageIcon(getClass().getResource("resource/images/piranha.png")).getImage(); //gets an image icon
        plantIcon = new ImageIcon(plantImg.getScaledInstance(150, 150, Image.SCALE_SMOOTH)); //scale image icon and return scaled imageIcon
        Image moleImg = new ImageIcon(getClass().getResource("resource/images/monty.png")).getImage();
        moleIcon = new ImageIcon(moleImg.getScaledInstance(150, 150, Image.SCALE_SMOOTH));

        score = 0;

        for(int i = 0; i < 9; i++){
            JButton tile = new JButton();
            board[i] = tile;
            boardPanel.add(tile);
//            ImageIcon selectedImage =  i % 2 == 0 ? plantIcon : moleIcon;
            tile.setFocusable(false); //removes rectangle from
//            tile.setIcon(moleIcon); //Adds plant icon to button

            tile.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
//                    Get what tile number
                    JButton tile = (JButton) e.getSource();
                    if(tile == currentMoleTile){
                        score += 10;
                        textLabel.setText("Score: " + score);
                    } else if (tile == currentPlantTile) {
                        textLabel.setText("Game Over");
                        setMoleTimer.stop();
                        setPlantTimer.stop();
                        for(int i = 0; i < 9; i++){
                            board[i].setEnabled(false);
                        }
                    }else if(tile != currentPlantTile || tile != currentMoleTile){
                        int retract = score - 10;
                        textLabel.setText("Score: " + retract );
                    }
                }
            });
        }

        //call new action every second
        setMoleTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //check if tile contains mole
                //if true remove image from icon and set icon to null
                if(currentMoleTile != null){
                    currentMoleTile.setIcon(null);
                    currentMoleTile = null;
                }
                //Add the image to a random tile
                int num = random.nextInt(9); //bounds between 0 - 8
                JButton tile = board[num];

                //if tile is occupied skip turn
                if(currentPlantTile == tile) return;

                currentMoleTile = board[num];
                currentMoleTile.setIcon(moleIcon);
            }
        });

        setMoleTimer.start();

        setPlantTimer = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(currentPlantTile != null){
                    currentPlantTile.setIcon(null);
                    currentPlantTile = null;
                }
                int randomNum = random.nextInt(9);
                JButton tile = board[randomNum];

                if(currentMoleTile == tile) return;


                currentPlantTile = tile;
                currentPlantTile.setIcon(plantIcon);
            }
        });

        setPlantTimer.start();
        frame.setVisible(true); //if componenet loads slowly, move to bottom and only show components when loaded

    }
}

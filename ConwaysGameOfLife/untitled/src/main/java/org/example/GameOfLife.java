package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GameOfLife extends JPanel implements ActionListener {
    private static final int CELL_SIZE = 10;
    private static final int GRID_WIDTH = 80;
    private static final int GRID_HEIGHT = 60;
    private static final int DELAY = 100; // milliseconds between generations

    private boolean[][] grid;
    private boolean[][] nextGrid;
    private Timer timer;
    private boolean running = false;

    public GameOfLife() {
        grid = new boolean[GRID_HEIGHT][GRID_WIDTH];
        nextGrid = new boolean[GRID_HEIGHT][GRID_WIDTH];

        setPreferredSize(new Dimension(
                GRID_WIDTH * CELL_SIZE,
                GRID_HEIGHT * CELL_SIZE
        ));
        setBackground(Color.BLACK);

        timer = new Timer(DELAY, this);

        // Mouse listener for drawing cells
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                toggleCell(e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                setCell(e.getX(), e.getY(), true);
            }
        });
    }

    private void toggleCell(int x, int y) {
        int col = x / CELL_SIZE;
        int row = y / CELL_SIZE;

        if (row >= 0 && row < GRID_HEIGHT && col >= 0 && col < GRID_WIDTH) {
            grid[row][col] = !grid[row][col];
            repaint();
        }
    }

    private void setCell(int x, int y, boolean alive) {
        int col = x / CELL_SIZE;
        int row = y / CELL_SIZE;

        if (row >= 0 && row < GRID_HEIGHT && col >= 0 && col < GRID_WIDTH) {
            grid[row][col] = alive;
            repaint();
        }
    }

    public void randomize() {
        Random rand = new Random();
        for (int row = 0; row < GRID_HEIGHT; row++) {
            for (int col = 0; col < GRID_WIDTH; col++) {
                grid[row][col] = rand.nextBoolean();
            }
        }
        repaint();
    }

    public void clear() {
        for (int row = 0; row < GRID_HEIGHT; row++) {
            for (int col = 0; col < GRID_WIDTH; col++) {
                grid[row][col] = false;
            }
        }
        repaint();
    }

    public void start() {
        running = true;
        timer.start();
    }

    public void stop() {
        running = false;
        timer.stop();
    }

    public void step() {
        updateGrid();
        repaint();
    }

    private int countNeighbors(int row, int col) {
        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;

                int newRow = row + i;
                int newCol = col + j;

                // Wrap around edges (toroidal grid)
                if (newRow < 0) newRow = GRID_HEIGHT - 1;
                if (newRow >= GRID_HEIGHT) newRow = 0;
                if (newCol < 0) newCol = GRID_WIDTH - 1;
                if (newCol >= GRID_WIDTH) newCol = 0;

                if (grid[newRow][newCol]) {
                    count++;
                }
            }
        }

        return count;
    }

    private void updateGrid() {
        // Calculate next generation
        for (int row = 0; row < GRID_HEIGHT; row++) {
            for (int col = 0; col < GRID_WIDTH; col++) {
                int neighbors = countNeighbors(row, col);

                // Apply Conway's rules
                if (grid[row][col]) {
                    // Cell is alive
                    nextGrid[row][col] = (neighbors == 2 || neighbors == 3);
                } else {
                    // Cell is dead
                    nextGrid[row][col] = (neighbors == 3);
                }
            }
        }

        // Copy nextGrid to grid
        boolean[][] temp = grid;
        grid = nextGrid;
        nextGrid = temp;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        step();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw grid
        g.setColor(Color.DARK_GRAY);
        for (int i = 0; i <= GRID_WIDTH; i++) {
            g.drawLine(i * CELL_SIZE, 0, i * CELL_SIZE, GRID_HEIGHT * CELL_SIZE);
        }
        for (int i = 0; i <= GRID_HEIGHT; i++) {
            g.drawLine(0, i * CELL_SIZE, GRID_WIDTH * CELL_SIZE, i * CELL_SIZE);
        }

        // Draw cells
        g.setColor(Color.GREEN);
        for (int row = 0; row < GRID_HEIGHT; row++) {
            for (int col = 0; col < GRID_WIDTH; col++) {
                if (grid[row][col]) {
                    g.fillRect(
                            col * CELL_SIZE + 1,
                            row * CELL_SIZE + 1,
                            CELL_SIZE - 1,
                            CELL_SIZE - 1
                    );
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Conway's Game of Life");
            GameOfLife game = new GameOfLife();

            // Create control panel
            JPanel controlPanel = new JPanel();
            JButton startButton = new JButton("Start");
            JButton stopButton = new JButton("Stop");
            JButton stepButton = new JButton("Step");
            JButton randomButton = new JButton("Random");
            JButton clearButton = new JButton("Clear");

            startButton.addActionListener(e -> game.start());
            stopButton.addActionListener(e -> game.stop());
            stepButton.addActionListener(e -> game.step());
            randomButton.addActionListener(e -> game.randomize());
            clearButton.addActionListener(e -> game.clear());

            controlPanel.add(startButton);
            controlPanel.add(stopButton);
            controlPanel.add(stepButton);
            controlPanel.add(randomButton);
            controlPanel.add(clearButton);

            frame.setLayout(new BorderLayout());
            frame.add(game, BorderLayout.CENTER);
            frame.add(controlPanel, BorderLayout.SOUTH);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
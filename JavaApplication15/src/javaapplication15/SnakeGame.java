package javaapplication15;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;





public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    private void saveHighScore() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
    private class tile {
        int x;
        int y;

        tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    //snake
    tile snakeHead;
    ArrayList<tile> snakeBody;

    //food
    tile food;
    Random random;

    //game logic
    Timer gameLoop;
    int velocityX;
    int velocityY;
    boolean gameOver = false;
    boolean gameStarted = false;
    int highScore = 0;

    // PAUSE VARIABLES
    boolean paused = false;
    JButton pauseButton;
   JButton restartButton;

    SnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.black);
        setLayout(null); // For button positioning
        addKeyListener(this);
        setFocusable(true);
        loadHighScore();
         

        snakeHead = new tile(5, 5);
        snakeBody = new ArrayList<tile>();

        food = new tile(10, 10);
        random = new Random();
        placeFood();

        velocityX = 0;
        velocityY = 0;

        // Create pause button
        createButtons();

        gameLoop = new Timer(100, this);
        gameLoop.start();
    }
    
   private void initGame() {
    snakeHead = new tile(5, 5);
    snakeBody = new ArrayList<tile>();
    food = new tile(10, 10);
    random = new Random();
    placeFood();
}

private void restartGame() {
    snakeBody.clear();
    snakeHead = new tile(5,5);

    velocityX = 0;
    velocityY = 0;

    gameOver = false;

    placeFood();
    gameLoop.start();
    repaint();
}

    private void createButtons() {
        pauseButton = new JButton("P Pause");
        pauseButton.setBounds(boardWidth - 110, 10, 100, 30);
        pauseButton.setFocusable(false);
        pauseButton.setBackground(new Color(50, 50, 50));
        pauseButton.setForeground(Color.WHITE);
        pauseButton.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        pauseButton.setFont(new Font("Arial", Font.BOLD, 12));
        
        pauseButton.addActionListener(e -> togglePause());
        add(pauseButton); 
    
        restartButton = new JButton("R Restart");
      restartButton.setBounds(boardWidth - 220, 10, 100, 30);
        restartButton.setFocusable(false);
        restartButton.setBackground(new Color(50, 50, 50));
        restartButton.setForeground(Color.WHITE);
        restartButton.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        restartButton.setFont(new Font("Arial", Font.BOLD, 12));  
        
         restartButton.addActionListener(e -> restartGame());
              add(restartButton);
        }
        
   
    private void togglePause() {
        paused = !paused;
        
        if (paused) {
            gameLoop.stop();
            pauseButton.setText("▶ Resume");
        } else {
            gameLoop.start();
            pauseButton.setText("⏸ Pause");
            requestFocusInWindow(); // Return focus to game
        }
        repaint();
    }
 
    

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
       
        if (!gameStarted) {
            drawIntro(g);
            return;
        }
        draw(g);
    }

    public void draw(Graphics g) {
        //grid
        for (int i = 0; i < boardWidth / tileSize; i++) {
            g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
            g.drawLine(0, i * tileSize, boardWidth, i * tileSize);
        }

        //food
        g.setColor(Color.red);
        g.fill3DRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize, true);

        //snake head
        g.setColor(Color.green);
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        //snake body
        for (int i = 0; i < snakeBody.size(); i++) {
            tile snakePart = snakeBody.get(i);
            g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize, true);
        }
        
        if (snakeBody.size() > highScore){
        highScore = snakeBody.size();
        }

        //score and game over text
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + snakeBody.size(), 10, 20);
        
        //hscore 
       g.setFont(new Font("Arial", Font.BOLD, 16));
g.setColor(Color.WHITE);

// Combined score text
String scoreText = "Score: " + snakeBody.size() + "   High Score: " + highScore;
g.drawString(scoreText, 10, 20); // top-left corner

        // PAUSE OVERLAY
        if (paused) {
            // Dark overlay
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, boardWidth, boardHeight);
            
            // PAUSED text
            g.setColor(Color.yellow);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            String pauseText = "PAUSED";
            int textWidth = g.getFontMetrics().stringWidth(pauseText);
            g.drawString(pauseText, (boardWidth - textWidth) / 2, boardHeight / 2);
            
            // Instruction text
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String instrText = "PRESS P AGAIN TO CONTINUE";
            int instrWidth = g.getFontMetrics().stringWidth(instrText);
            g.drawString(instrText, (boardWidth - instrWidth) / 2, boardHeight / 2 + 40);
        }
    }
            private void drawIntro(Graphics g){
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String title = "SNAEK GEIM";
            int titleWidth = g.getFontMetrics().stringWidth(title);
            g.drawString(title, (boardWidth - titleWidth) / 2, boardHeight / 2 - 40 );
            
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            
            String start = "Press Y to Start";
            int startWidth = g.getFontMetrics().stringWidth(start);
            g.drawString(start, (boardWidth - startWidth) / 2, boardHeight / 2 + 20);
            
            String exit = "Press E to Exit ";
            int exitWidth = g.getFontMetrics().stringWidth(exit);
            g.drawString(exit, (boardWidth - exitWidth) / 2, boardHeight / 2 + 50);
            
                     
            }

    public void placeFood() {
        food.x = random.nextInt(boardWidth / tileSize);
        food.y = random.nextInt(boardHeight / tileSize);
    }

    public boolean collision(tile tile1, tile tile2) {
        return tile1.x == tile2.x && tile1.y == tile2.y;
    }

    public void move() {
        // Skip movement if paused (safety check)
        if (paused) return;

        //eat food
        if (collision(snakeHead, food)) {
            snakeBody.add(new tile(food.x, food.y));
            placeFood();
        }

        //move snake body
        for (int i = snakeBody.size() - 1; i >= 0; i--) {
            tile snakePart = snakeBody.get(i);
            if (i == 0) {
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            } else {
                tile prevSnakePart = snakeBody.get(i - 1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }

        //move snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //game over conditions
        for (int i = 0; i < snakeBody.size(); i++) {
            tile snakePart = snakeBody.get(i);
            if (collision(snakeHead, snakePart)) {
                gameOver = true;
            }
        }
        
        if (snakeHead.x * tileSize < 0 || snakeHead.x * tileSize > boardWidth ||
            snakeHead.y * tileSize < 0 || snakeHead.y * tileSize > boardHeight) {
            gameOver = true;
        }
    }
    
   

    @Override
public void actionPerformed(ActionEvent e) {
    move();
    repaint();
    
    if (gameOver) {
    gameLoop.stop();
    // ⭐ CHECK AND SAVE HIGH SCORE
        if (snakeBody.size() > highScore) {
            highScore = snakeBody.size();
            saveHighScore();
        }
    }

    if (gameOver) {
        gameLoop.stop();

        int option = JOptionPane.showOptionDialog(
                this,
                " Game Over! your Score: " + snakeBody.size(),
                "Snake Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                new String[]{"Restart", "Exit"},
                "Restart"
        );

        if (option == JOptionPane.YES_OPTION) {
            restartGame();
        } else {
            System.exit(0); // Exit game
        }
    }
}
 private void loadHighScore() {
    try {
        java.io.File file = new java.io.File("HighScore.txt");
        if (file.exists()) {
            java.util.Scanner scanner = new java.util.Scanner(file);
            highScore = scanner.nextInt();
            scanner.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    @Override
    public void keyPressed(KeyEvent e) {
        
        if (!gameStarted){
            if (e.getKeyCode() == KeyEvent.VK_Y){
                gameStarted = true;
                restartGame();
            }
            if (e.getKeyCode() == KeyEvent.VK_E){
                System.exit(0);
           }
        }
        // PAUSE KEY (P)
        if (e.getKeyCode() == KeyEvent.VK_P) {
            togglePause();
            return;
        }
        if (e.getKeyCode() == KeyEvent.VK_R){
        restartGame();
        return;
        }
    

        // Don't allow movement when paused
        if (paused || gameOver) return;

        if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
            velocityX = 0;
            velocityY = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
            velocityX = 0;
            velocityY = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
            velocityX = -1;
            velocityY = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
            velocityX = 1;
            velocityY = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;
    JLabel statusLabel;
    JButton restartButton;

    TicTacToe() {

        setTitle("Tic-Tac-Toe Game");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("Tic-Tac-Toe", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(0,128,0));
        add(title, BorderLayout.NORTH);

        // Game Board
        JPanel board = new JPanel();
        board.setLayout(new GridLayout(3,3,10,10));
        board.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        board.setBackground(Color.WHITE);

        for(int i=0;i<9;i++){
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 50));
            buttons[i].setFocusPainted(false);
            buttons[i].setBackground(new Color(230,255,230));
            buttons[i].addActionListener(this);
            board.add(buttons[i]);
        }

        add(board, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottom = new JPanel();
        bottom.setLayout(new GridLayout(2,1));

        statusLabel = new JLabel("Player X Turn", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD,18));

        restartButton = new JButton("Restart Game");
        restartButton.setFont(new Font("Arial", Font.BOLD,16));
        restartButton.addActionListener(e -> resetGame());

        bottom.add(statusLabel);
        bottom.add(restartButton);

        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        JButton clicked = (JButton)e.getSource();

        if(clicked.getText().equals("")){

            if(playerX){
                clicked.setText("X");
                clicked.setForeground(Color.BLUE);
                statusLabel.setText("Player O Turn");
            }
            else{
                clicked.setText("O");
                clicked.setForeground(Color.RED);
                statusLabel.setText("Player X Turn");
            }

            playerX = !playerX;
            checkWinner();
        }
    }

    void checkWinner(){

        int[][] win = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for(int[] combo : win){

            String b1 = buttons[combo[0]].getText();
            String b2 = buttons[combo[1]].getText();
            String b3 = buttons[combo[2]].getText();

            if(!b1.equals("") && b1.equals(b2) && b2.equals(b3)){

                JOptionPane.showMessageDialog(this, b1 + " Wins!");
                resetGame();
                return;
            }
        }
    }

    void resetGame(){

        for(int i=0;i<9;i++){
            buttons[i].setText("");
        }

        playerX = true;
        statusLabel.setText("Player X Turn");
    }

    public static void main(String[] args) {

        new TicTacToe();
    }
}

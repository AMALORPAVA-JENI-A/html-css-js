import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class tictactoe{
    int boardWidth=600;
    int boardHeight=650;
    JFrame frame=new JFrame("Tic-Tac-Toe");
    JFrame frame0=new JFrame("start");
    JLabel textLabel=new JLabel();
    JPanel textPanel=new JPanel();
    JPanel boardPanel=new JPanel();
    JButton[][] board=new JButton[3][3];
    JButton start=new JButton("START");
    JPanel topic=new JPanel();
   
    String playerx="x";
    String playero="o";
    String currentplayer=playerx;
    boolean gameover=false;
    int turns=0;
    tictactoe()
    {
       

        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        frame0.setVisible(true);
        frame0.setSize(boardWidth,boardHeight);
        frame0.setLocationRelativeTo(null);
        frame0.setResizable(false);
        frame0.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame0.setLayout(new BorderLayout());

        start.setFont(new Font("Arial",Font.BOLD,50));
        start.setBounds(50,50,50,50);
        frame0.add(start);


        textLabel.setBackground(Color.magenta);
        textLabel.setForeground(Color.DARK_GRAY);
        textLabel.setFont(new Font("Arial",Font.BOLD,50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic-tac-Toe");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        frame.add(textPanel,BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3,3));
        boardPanel.setBackground(Color.DARK_GRAY);

        frame.add(boardPanel);
        for(int r=0;r<3;r++)
        {
            for(int c=0;c<3;c++)
            {
                JButton tile=new JButton();
                board[r][c]=tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.MAGENTA);
                tile.setFont(new Font("Arial",Font.BOLD,120));
                tile.setFocusable(false);
                // tile.setText(currentplayer);

                tile.addActionListener(new ActionListener() {
                    
                    public void actionPerformed(ActionEvent e)
                    {
                        JButton tile=(JButton)e.getSource();
                        if(gameover)return;
                        if(tile.getText()=="")
                        {
                        tile.setText(currentplayer);
                        turns++;
                        ckeckWinner();
                        if(!gameover)
                        {
                        currentplayer=currentplayer==playerx?playero:playerx;
                        textLabel.setText(currentplayer+"'s turn.");
                        }
                        }
                    }
                });
            }
        }
    }
    void ckeckWinner()
    {
        for(int r=0;r<3;r++)
        {
            if(board[r][0].getText()=="")continue;

            if(board[r][0].getText()==board[r][1].getText()&&board[r][1].getText()==board[r][2].getText())
            {
                for(int i=0;i<3;i++)
                {
                    setWinner(board[r][i]);
                }
                gameover=true;
                return;
            }
        }
            for(int c=0;c<3;c++)
            {
                if(board[0][c].getText()=="")continue;
            if(board[0][c].getText()==board[1][c].getText()&&board[1][c].getText()==board[2][c].getText())
            {
                for(int i=0;i<3;i++)
                {
                    setWinner(board[i][c]);
                }
                gameover=true;
                return;
            }

            }
         
             if(board[0][0].getText()==board[1][1].getText()&&board[1][1].getText()==board[2][2].getText()&&board[0][0].getText()!="")
             {
                for(int i=0;i<3;i++)
                {
                     setWinner(board[i][i]);
                 }
                 gameover=true;
                 return;
             }

             if(board[0][2].getText()==board[1][1].getText()&&board[1][1].getText()==board[2][0].getText()&&board[0][2].getText()!="")
             {
                
                     setWinner(board[0][2]);
                     setWinner(board[1][1]);
                     setWinner(board[2][0]);
                 gameover=true;
                 return;
             }
            if(turns==9)
            {
                for(int r=0;r<3;r++)
                {
                    for(int c=0;c<3;c++)
                    {
                setTie(board[r][c]);
                    }
                 }
                 gameover=true;
            }
            
    }
    
    void setWinner(JButton tile)
    {
        tile.setForeground(Color.green);
        tile.setBackground(Color.darkGray);
        textLabel.setText(currentplayer+"is the winner!");
    }
    void setTie(JButton tile)
    {
        tile.setForeground(Color.red);
        tile.setBackground(Color.darkGray);
        textLabel.setText("Tie");
    }
}
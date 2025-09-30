
import javax.swing.*;

public class App {
    public static void main(String[] args) {
        int boardwidth = 600;
        int boardheight = 600;

        JFrame frame = new JFrame("Snake");
        frame.setVisible(true);
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Snake snake = new Snake(1,1);
        frame.add(snake);
        frame.pack();
    }    


}

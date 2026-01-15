import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;

public class Knock extends JPanel{

    @Override
    public void paintComponent(Graphics g) {
        g.drawString("A: Knock, knock.", 10, 20);
        g.drawString("B: Who's there?", 10, 35);
        g.drawString("A: Dozen.", 10, 50);
        g.drawString("B: Dozen who?", 10, 65);
        g.drawString("A: Dozen matter, just let me in!", 10, 80);
    }

    public static void main(String[] args) {
        
        var window = new JFrame();

        window.setSize(400,400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setContentPane(new Knock());
        window.setVisible(true);
    }
} 


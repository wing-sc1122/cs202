import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;

class GraphicsExample extends JPanel{

    @Override
    public void paintComponent(Graphics g) {
        //System.out.println("Hello");
        // (string,x,y)
        g.drawString("Hello CS202", 320, 25);
        g.drawString("Aloha from Hawaii", 280, 40);
    }

    public static void main(String[] args) {
        
        var window = new JFrame();

        //Sets the window size to 400 pixels wide, 400 pixels high
        window.setSize(400,400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setContentPane(new GraphicsExample());
        window.setVisible(true);
    }
} 
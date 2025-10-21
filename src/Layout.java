import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JFrame;

public class Layout extends JFrame {

    public Layout() {
        super( "Not Hello World" );
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 100);
        setLocation(50,50);
        setLayout(new FlowLayout());

        for(int i=0; i<40; i++)
            add(new JButton("kliknij"+(i+1)));

        setVisible(true);
    }

}

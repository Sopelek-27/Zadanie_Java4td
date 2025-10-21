import java.awt.EventQueue;

public class Main {
    public static void main(String[] args) {


        Hello hello = new Hello();

        {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    new Hello();
                }
            });
        }
        Layout layout = new Layout();
        JPanel jPanel = new JPanel();
        myszka myszka = new myszka();
        text text = new text();
        przycisk przycisk = new przycisk();
        obrazy obrazy = new obrazy();
        klawiatura klawiatura = new klawiatura();
    }
}

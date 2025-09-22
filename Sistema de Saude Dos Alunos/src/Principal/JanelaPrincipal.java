package Principal;
import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal {
    static JFrame frame = new JFrame();
    public static void main(String[] args) {
        GuiPrincipal guiprincipal = new GuiPrincipal();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(guiprincipal.getPanel());
        frame.setPreferredSize(new Dimension(550,400));
        frame.setVisible(true);
        frame.pack();
    }
}

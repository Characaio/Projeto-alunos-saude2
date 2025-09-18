package Principal;

import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        for (Particula particula: Janela.particulas) {
            g2.setColor(particula.cor);
            g2.drawOval((int)particula.x, (int)particula.y, particula.Width, particula.Height);
            g2.fillOval((int)particula.x, (int)particula.y, particula.Width, particula.Height);
        }

    }
}
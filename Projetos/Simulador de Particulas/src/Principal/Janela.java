package Principal;

import javax.swing.*;
import javax.swing.Timer;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.AreaAveragingScaleFilter;
import java.util.*;
import java.security.Key;

public class Janela {

    private final static JFrame frame = new JFrame();
    public static ArrayList<Particula> particulas = new ArrayList<>();
    public static HashMap<int[],ArrayList<Particula>> gridlinda = new HashMap<>();
    static int Width = 700;
    static int Height = 500;
    public static int GridSizeX = 20;
    public static int GridSizeY = 20;
    public static double CellSizeX = Width/GridSizeX;
    public static double CellSizeY = Height/GridSizeY;
    private final static Random random = new Random();
    public static Color crie_cor(){
        return new Color(random.nextInt(0,255),
                random.nextInt(0,255),
                random.nextInt(0,255));
    }
    public static void main(String[] args) {
        boolean rodar = true;



        particulas.add(new Particula(100,100,Color.BLUE));
        frame.setSize(new Dimension(
            Width, Height
        ));
        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                super.componentResized(e);

                Width = frame.getWidth();
                Height = frame.getHeight();
                //frame.setExtendedState(Frame.MAXIMIZED_BOTH);
                //System.out.println(Toolkit.getDefaultToolkit().getScreenSize());
                System.out.printf("Width : %d  Height: %d \n",Width,Height);
            }
        });

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);

                if (e.getKeyChar() == 'z') {
                    Point ponto = MouseInfo.getPointerInfo().getLocation();
                    SwingUtilities.convertPointFromScreen(ponto,frame);
                    particulas.add(new Particula(ponto.x-20,ponto.y-40,crie_cor()));
                } else{
                    atualizar_modo(e.getKeyChar());
                }
            }
        });
        frame.setContentPane(new JanelaPrincipal());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        Timer timer = new Timer(16, e -> {
            //gridlinda.clear();
            for (Particula particula: particulas){
                particula.Atualizar_Fisica();
            }

            //System.out.println(gridlinda.keySet());

            frame.repaint();
        });
        timer.start();

        frame.addMouseListener(new MouseInputListener() {
            @Override
            public void mouseClicked(MouseEvent e){
            }

            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("lindo");
                //subtrair da posição X pela Width
                //subtrair da posição Y pelo Height*2

                particulas.add(new Particula(e.getX()-20,e.getY()-40,crie_cor()));
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }

            @Override
            public void mouseDragged(MouseEvent e) {

            }

            @Override
            public void mouseMoved(MouseEvent e) {

            }
        });

    }

    private static void atualizar_modo(char tecla) {
        switch (tecla){
            case 'p':
                // pausar
            case 'e':
                // gas
            case 'b':
                // saltitantes
            case 'z':
                // atração ao mouse
            case 'r':
                // limpar tela
            case 'i':
                //
            case
        }
    }

}

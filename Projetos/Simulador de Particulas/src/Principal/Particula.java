package Principal;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class Particula {
    public int[] Gridatual;
    public String MinhaGrid;
    public double x;
    public double y;
    public final int Width =  20;
    public final int Height = 20;
    private double velocityX;
    private double velocityY;
    private double velocidade;
    public boolean colisão;
    private final Random random = new Random();
    public Color cor;
    public int buffer = 0;
    public Particula(double Xog, double Yog,Color corog){
        x = Xog;
        y = Yog;
        cor = corog;
        int limite1 = 1;
        int limite2 = 5;
        Gridatual = new int[]{(int)x/Janela.GridSizeX,(int)y/Janela.GridSizeY};
        ArrayList<Particula> lista = new ArrayList<>();
        if (lista == null){
            Janela.gridlinda.get(Gridatual);
            lista.add(this);
        }
        Janela.gridlinda.put(Gridatual,lista);
        //velocityX = 0;
        //velocityY = 0;
        velocityX = Math.round(random.nextDouble(-1,1)*100.0)/100.0;
        velocityY = Math.round(random.nextDouble(-1,1)*100.0)/100.0;
        velocidade = random.nextDouble(limite1,limite2);
    }
    public void colidir(Particula particulanova){

        double centroX = this.x + this.Width / 2.0;
        double centroY = this.y + this.Width / 2.0;
        double centroX2 = particulanova.x + particulanova.Width / 2.0;
        double centroY2 = particulanova.y + particulanova.Width / 2.0;
        double dx = centroX - centroX2;
        double dy = centroY - centroY2;

        double dist = Math.sqrt((dx*dx)+(dy*dy));

        if (dist < (this.Width/2.0) + (particulanova.Width/2.0) ){
            //System.out.println("Colidi");
            //System.out.printf("dist %f ",dist);
            double[] MinhaVelocidade = new double[]{velocityX,velocityY};
            double[] OutraVelocidade = new double[]{particulanova.velocityX, particulanova.velocityY};

            velocityX = OutraVelocidade[0];
            velocityY = OutraVelocidade[1];
            
            particulanova.velocityX = MinhaVelocidade[0];
            particulanova.velocityY = MinhaVelocidade[1];
        }
    }
    public void Atualizar_Fisica(){
        x += velocityX * velocidade;
        y += velocityY * velocidade;


        if (x+(Width*1.5) >= Janela.Width || x <= 0){
            velocityX *= -1;
            
        }
        if (y+(Height*2.75) >= Janela.Height || y <= 0){
            velocityY *= -1;

        }
    }
}
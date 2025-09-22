package Principal;

import javax.swing.*;
public class ui {

        public static void main(String[] args) {
            JFrame frame = new JFrame("Sistema Escolar");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            // Criar um JTabbedPane
            JTabbedPane abas = new JTabbedPane();

            // Aba 1 - Notas
            JPanel painelNotas = new JPanel();
            painelNotas.add(new JLabel("Aqui vão as notas"));

            // Aba 2 - Avisos
            JPanel painelAvisos = new JPanel();
            painelAvisos.add(new JLabel("Aqui vão os avisos"));

            // Adicionar abas
            abas.add("Notas", painelNotas);
            abas.add("Avisos", painelAvisos);

            frame.add(abas);
            frame.setVisible(true);
        }

}

package Principal;

import javax.swing.*;

public class GuiPrincipal {

    private JPanel panel1;
    private JTabbedPane tabbedPane1;
    private JTextField textField1;
    private JTextField textField2;
    private JComboBox comboBox1;
    private JLabel NomeDoUsuario;
    private JLabel MatériaDoProf;
    private JTextField entradaEmail;
    private JTextField entradaSenha;
    private JButton botLogar;

    public JPanel getPanel(){

        botLogar.addActionListener(e ->{
            String Email = entradaEmail.getText();
            String Senha = entradaSenha.getText();
            String usuario = ConexãoSql.pegar_nome_do_professor(Email);
            String materia = ConexãoSql.pegar_materia_do_professor(Email);
            JOptionPane.showMessageDialog(
                    null,
                    "Logado",
                    "Bem vindo " + usuario,
                    JOptionPane.WARNING_MESSAGE
            );
        NomeDoUsuario.setText(usuario);
        MatériaDoProf.setText(materia);
        });
        return panel1;
    }
}

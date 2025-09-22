package Principal;

import java.util.Arrays;

public class Professores {
    private String nome;
    private String idade;
    private String especialidade;
    private String[] formação;

    public String pegar_formação(){
        return Arrays.toString(formação);
    }

    public String[] pegar_dados(){
        return new String[]{nome,idade,especialidade,pegar_formação()};
    }

    Professores(String nome, String idade, String especialidade, String[] formação){
        this.nome = nome;
        this.idade = idade;
        this.especialidade = especialidade;
        this.formação = formação;
    }
}

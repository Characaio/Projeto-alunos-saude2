package Principal;

import java.util.Arrays;

public class Alunos {
    private String nome;
    private String idade;
    private String serie;
    private String[] problemas;
    private Notas notas;
    Alunos(String nome, String idade, String serie, String[] problemas,Notas notas) {
        this.nome = nome;
        this.idade = idade;
        this.serie = serie;
        this.notas = notas;
        this.problemas = problemas;
    }

    public String getProblemas() {
        return Arrays.toString(problemas);
    }

    public String[] pegar_dados(){
        return new String[]{nome,idade,serie,getProblemas()};
    }


}

package Principal;

public class Notas {

    private String
            Português,Matematica,
            Historia, Geografia,
            Fisica,Quimica,
            Biologia,EducaçãoFisica,
            Artes,Inglês,
            Filosofia,Sociologia;
    private final int[] exatas = new int[]{};//Inclinação a Exatas
    private final int[] humanas = new int[]{};//Inclinação a Humanas
    private final int[] biologicas = new int[]{};//Inclinação a coisas biológicas
    public String pegar_tendencia(){
        //pega a tendência do aluno, se ele é de Humanas ou de exatas,
        // também pega a inclinação dele e possiveis interesses
        String TendenciaNegativa="",TendenciaPositiva="",TendenciaNeutra="",InteresseEspecifico="";
        String Relatorio = String.format("%s com %s e %s, altas chance de ter interesse em %s",TendenciaNegativa,TendenciaPositiva,TendenciaNeutra,InteresseEspecifico);

        return Relatorio;
    }
    public void colocar_notas(String[] Notas){
        this.Português = Notas[0];
        this.Matematica = Notas[1];
        this.Historia = Notas[2];
        this.Geografia = Notas[3];
        this.Fisica = Notas[4];
        this.Quimica = Notas[5];
        this.Biologia = Notas[6];
        this.EducaçãoFisica = Notas[7];
        this.Artes = Notas[8];
        this.Inglês = Notas[9];
        this.Filosofia = Notas[10];
        this.Sociologia = Notas[11];
    }

    /**
     *
     * @param Notas 11 notas na ordem de:
     *             Português,Matematica,Historia,Geografia,Fisica,Quimica,Biologia,Educação Fisica, Artes,Ingês,Filosofia,Sociologia
     */
    Notas (String[] Notas){
       colocar_notas(Notas);

    }

}

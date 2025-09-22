package Principal;
import java.util.Scanner;
public class trabalho {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        int votos1 = 0;
        int votos2 = 0;
        int escolha;
        for (int i=0;i<=20;i++){
                System.out.println("Você vai votar no candidato 1 ou 2?");
                escolha = scan.nextInt();
                if (escolha == 1){
                    System.out.println("mais um voto para o candidato 1");
                    votos1 += 1;
                } else if (escolha == 2){
                    System.out.println("mais um voto para o candidato 2");
                    votos2 += 1;
                } else{
                    System.out.println("Candidato invalido");
            }
        }
        if (votos1 == votos2){
            System.out.println("Foi empate entre os dois candidatos");
        } else if(votos1 > votos2){
            System.out.println("O candidato 1 ganhou com "+ votos1);
        } else if(votos1 < votos2){
            System.out.println("O candidato 2 ganhou com "+ votos2);
        } else{
            System.out.println("que merda aconteceu?");
        }
    }
}

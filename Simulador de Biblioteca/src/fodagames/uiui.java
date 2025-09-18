package fodagames;

import Principal.*;
import java.util.Scanner;
public class uiui {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("mete teu nome");
        String nome = scan.nextLine();

        System.out.println("Coloque sua idade");
        int Idade = scan.nextInt();
        String IdadeValor;

        scan.nextLine();
        System.out.println("Coloque sua rua");
        String Rua = scan.nextLine();

        IdadeValor = Integer.toString(Idade);


        System.out.printf("Nome: %s  Idade: %s  Rua: %s",nome,IdadeValor,Rua);




    }
}

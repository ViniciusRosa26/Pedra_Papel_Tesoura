package ABC;


import java.util.Random;
import java.util.Scanner;

public class JOGO {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("JOGO PEDRA, PAPEL, TESOURA");
        System.out.println("ESCOLHA SUA OPÇÃO: PEDRA, PAPEL OU TESOURA");


        String decisionuser = sc.nextLine();
        Decision decision = Decision.valueOf(decisionuser.toUpperCase());

        Decision[] everyDecision = Decision.values();

        Random random = new Random();
        Decision aleatoryDecision = everyDecision[random.nextInt(everyDecision.length)];


        System.out.println("DECISÃO DO COMPUTADOR: " +  aleatoryDecision);

        if (decision.equals(aleatoryDecision)){
            System.out.println("EMPATE");
        }

        else if (decision == Decision.PEDRA && aleatoryDecision == Decision.TESOURA ||
                 decision == Decision.PAPEL && aleatoryDecision == Decision.PEDRA ||
                 decision == Decision.TESOURA && aleatoryDecision == Decision.PAPEL){

            System.out.println("VOCÊ VENCEU");
        }

        else{
            System.out.println("VOCÊ PERDEU");

        }


        sc.close();
    }
}

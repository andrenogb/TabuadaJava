import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        int numeroTabuada;
        int voltarMenu;

        do {
            System.out.println("********** Bem vindo ao app da tabuada!**********\n");
            System.out.println("Digite o numero que voce gostaria de saber a tabuada.");
            numeroTabuada = leitor.nextInt();
            System.out.println("A tabuada do " + numeroTabuada + " é:");

            for (int i = 1; i <= 10; i++) {


                int resultadoTabuada = numeroTabuada * i;

                System.out.println(numeroTabuada + "X" + i + "=" + resultadoTabuada);

            }
            System.out.println("Gostaria de tentar outro numero?");
            System.out.println("1 - Sim");
            System.out.println("2 - Nao");
            voltarMenu = leitor.nextInt();

            if(voltarMenu == 2){
                System.out.println("Fechando programa... Obrigado!!!");
            }


        } while (voltarMenu == 1);

        leitor.close();
    }
}

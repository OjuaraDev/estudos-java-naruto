import java.util.Scanner;

public class CadastroNinjas {
    static void main() {

        String[] nomes = new String[10];
        int contador = 0;
        int opcao = 0;
        Scanner escolha = new Scanner(System.in);

        while (opcao != 3 ){
            System.out.println("""
                    1 - Cadastrar novos Ninjas.
                    2 - Listar os Ninjas.
                    3 - Encerrar Programa.
                    """);
            opcao = escolha.nextInt();
            escolha.nextLine();

            switch (opcao){
                case 1:
                    if (contador < nomes.length){
                        System.out.println("Digite o Nome do Ninja:");
                        nomes[contador] = escolha.nextLine();
                        contador++;
                        System.out.println("Ninja cadastrado com Sucesso!");
                    } else {
                        System.out.println("Limite Atingido!");
                    }
                    break;
                case 2:
                    if (contador ==0) {
                        System.out.println("Nenhum Ninja cadastrado.");
                    } else {
                        System.out.println("Lista de Ninjas cadastrados:");
                        for (int i = 0; i < contador; i++) {
                            System.out.println((i +1) + " - " + nomes[i] + "\n");
                            }
                        }
                    break;
                case 3:
                    System.out.println("Encerrando o Programa...");
                    break;
                default:
                    System.out.println("Opção Inválida! Digite outra Opção:");
                    break;
                    }
        }

        escolha.close();
    }
}

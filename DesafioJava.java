import java.util.Scanner;

public class DesafioJava {
    public static void main(String[] args) {
        String nome = "João";
        String tipoConta = "Corrente";
        double saldo = 1599.99;

        System.out.println("*****************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo atual:" + saldo);
        System.out.println("\n*****************************");


        String menu = """
                ** Digite sua opção **
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor
                4 - Sair
                
                """;


        //Menu de opções
        Scanner leitura = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1){
                System.out.println("O saldo atualizado é: " + saldo);
            } else if (opcao == 2){
                System.out.println("Quanto deseja transferir? ");
                double valor = leitura.nextDouble();
                if (valor > saldo){
                    System.out.println("Saldo insuficiente");
                } else {
                    saldo -= valor;
                    System.out.println("Novo Saldo: " + valor);
                }
            } else if (opcao == 3) {
                System.out.println("Valor recebido: ");
                double valor = leitura.nextDouble();
                saldo += valor;
                System.out.println("Novo saldo: " + saldo);
            } else if (opcao !=4) {
                System.out.println("Opção inválida");
            }

        }


    }


}

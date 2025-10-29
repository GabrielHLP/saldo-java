import java.util.Scanner; // Importa a classe Scanner, que é usada para ler a entrada do usuário a partir do console.

/**
 * Classe principal do desafio de simulação de conta bancária.
 * Este programa exibe um menu interativo para o usuário realizar operações
 * bancárias básicas, como consultar saldo, transferir e receber valores.
 */
public class Desafio {

    /**
     * Método principal (main) que executa a aplicação de conta bancária.
     *
     * @param args Argumentos da linha de comando (não utilizados neste programa).
     */
    public static void main(String[] args){
        // --- Declaração e Inicialização das Variáveis ---
        String nome = "Clark Kent";        // Armazena o nome do titular da conta.
        String tipoConta = "Corente";     // Armazena o tipo da conta (Nota: "Corrente" é a grafia usual).
        double saldo = 1599.99;           // Armazena o saldo inicial da conta.
        int opcao = 0;                    // Armazena a opção do menu escolhida pelo usuário. Inicializada com 0.

        // --- Exibição Inicial dos Dados do Cliente ---
        // Imprime um cabeçalho e os dados iniciais da conta no console.
        System.out.println("********************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("tipo de conta: " + tipoConta);
        System.out.println("Saldo atual " + saldo);
        System.out.println("********************************");

        // --- Definição do Menu ---
        // Utiliza um "Text Block" (recurso do Java 15+) para definir a string do menu
        // que será exibida ao usuário.
        String menu = """
                **Digite sua opção**
                
                1- consultar saldo
                2- tranbferir valor
                3- receber valor
                4- sair
                
                """;

        // Inicializa o objeto Scanner para ler a entrada do usuário (do teclado).
        Scanner leitura = new Scanner(System.in);

        // --- Loop Principal do Menu ---
        // O loop 'while' continuará executando enquanto a 'opcao' for diferente de 4 (Sair).
        while(opcao != 4) {
            // Exibe o menu de opções para o usuário.
            System.out.println(menu);
            // Lê o próximo número inteiro digitado pelo usuário e o armazena na variável 'opcao'.
            opcao = leitura.nextInt();

            // --- Estrutura de Decisão (if-else if) ---
            // Verifica qual opção o usuário escolheu e executa a ação correspondente.

            if (opcao == 1){
                // Opção 1: Consultar Saldo
                System.out.println("O saldo atualizado é: " + saldo);

            }else if (opcao == 2){
                // Opção 2: Transferir Valor
                System.out.println("Qual o valor que deseja transferir? ");
                double valor = leitura.nextDouble(); // Lê o valor (double) que o usuário quer transferir.

                // Verifica se o saldo é suficiente para a transferência.
                if (valor > saldo){
                    System.out.println("Não há valor para realizar a transferencia");
                }else {
                    // Se o saldo for suficiente, subtrai o 'valor' do 'saldo'.
                    saldo -= valor; // Equivalente a: saldo = saldo - valor;
                    System.out.println("Novo saldo" + saldo);
                }

            }else if (opcao == 3){
                // Opção 3: Receber Valor
                System.out.println("valor recebido");
                double valor = leitura.nextDouble(); // Lê o valor (double) que o usuário recebeu.
                // Adiciona o 'valor' recebido ao 'saldo'.
                saldo += valor; // Equivalente a: saldo = saldo + valor;
                System.out.println("Novo saldo" + saldo);

            }else if(opcao != 4){
                // Tratamento de Opção Inválida
                // Se a opção não for 1, 2, 3 ou 4, exibe esta mensagem.
                System.out.println("Opçao invalida");
            }

            // Se a opção for 4, o loop 'while' avaliará a condição (opcao != 4) como falsa
            // e o programa sairá do loop, encerrando a execução.
        }
        leitura.close();
    }
}

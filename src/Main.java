import java.lang.IO.*;

void main() {

    String titular = IO.readln("Digite o nome do titular: ");
    double limite = Double.parseDouble(IO.readln("Digite o limite da conta (R$): "));

    ContaBancaria conta = new ContaBancaria(titular, 0.0, limite);

    int opcao = -1;

    // 2. Loop do menu interativo
    while (opcao != 0) {
        IO.println("\n================ MENU BANCÁRIO ================");
        IO.println("1 - Depositar");
        IO.println("2 - Sacar");
        IO.println("3 - Consultar Dados da Conta e Saldo");
        IO.println("0 - Sair");
        IO.println("===============================================");

        opcao = Integer.parseInt(IO.readln("Escolha uma opção: "));

        switch (opcao) {
            case 1 -> {
                double valor = Double.parseDouble(IO.readln("Digite o valor do depósito: R$ "));
                conta.deposito(valor);
                IO.println("Depósito efetuado! Saldo atual: R$ " + conta.getSaldo());
            }
            case 2 -> {
                double valor = Double.parseDouble(IO.readln("Digite o valor do saque: R$ "));
                boolean realizouSaque = conta.sacar(valor);

                if (realizouSaque) {
                    IO.println("Saque efetuado com sucesso!");
                }
                IO.println("Saldo atual: R$ " + conta.getSaldo());
            }
            case 3 -> IO.println(conta);
            case 0 -> IO.println("Encerrando o programa... Obrigado!");
            default -> IO.println("Opção inválida! Escolha um número do menu.");
        }
    }
}

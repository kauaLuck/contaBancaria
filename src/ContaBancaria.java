public class ContaBancaria {
    private String titular;
    private double saldo;
    private double limite;

    @Override
    public String toString() {
        return "------------- Conta Bancaria -----------------" +
                "\ntitular = " + titular  +
                "\nsaldo = " + saldo +
                "\nlimite = " + limite +
                "\n--------------------------------------------";
    }

    public ContaBancaria(String titular, double saldo, double limite) {
        this.titular = titular;
        this.saldo = 0.0;
        this.limite = limite;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(int limite) {
        this.limite = limite;
    }

    public void deposito(double valor){
        if (valor > 0 ){
            this.saldo += valor;

        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= (this.saldo + this.limite)) {
            this.saldo -= valor;
            return true;
        } else {
            System.out.println("Erro: Saque negado! Valor ultrapassa o saldo + limite disponível.");
            return false;
        }
    }

}

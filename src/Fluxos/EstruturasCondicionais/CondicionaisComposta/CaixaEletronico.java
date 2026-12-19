package Fluxos.EstruturasCondicionais.CondicionaisComposta;

public class CaixaEletronico {
    public static void main(String[] args) {
        double saldo = 25.0;
        double valorSolicitado = 17.0;

        if(valorSolicitado <= saldo) {
            saldo -= valorSolicitado;
            System.out.println("Saque realizado com sucesso");
            System.out.println("Saldo atualizado: " + saldo);
        }

        else {
            System.out.println("Saldo insuficiente");
            System.out.println("Mantém o saldo antigo: " + saldo);
        }
    }
}

import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Double saldo = 25.0;
        Double valorSolicitado = 0.0;
        Scanner scanner =new Scanner(System.in);

        System.out.println("Insira o valor a ser sacado: ");
        valorSolicitado = scanner.nextDouble();

        if (saldo >= valorSolicitado) {
            saldo = saldo - valorSolicitado;
        } else  {
            System.out.println("Saldo insuficiente");
        }
        System.out.println("Saldo atual: " + saldo);

        saldo = 15.0;
        valorSolicitado = 0.0;

        System.out.println("Insira o valor a ser sacado: ");
        valorSolicitado = scanner.nextDouble();

        if (saldo >= valorSolicitado) {
            saldo = saldo - valorSolicitado;
        } else {
            System.out.println("Saldo insuficiente");
        }
        System.out.println("Saldo atual: " + saldo);
    }
}
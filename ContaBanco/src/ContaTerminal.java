<<<<<<< HEAD
import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);
            scanner.useLocale(Locale.US);

            System.out.println("Por favor, informe seu nome: ");
            String nomeCliente = scanner.nextLine();

            System.out.println("Informe sua agência: ");
            String agencia = scanner.next();

            System.out.println("Informe o número: ");
            int numero = scanner.nextInt();

            scanner.nextLine(); // Limpa o buffer do scanner

            System.out.println("Por último, informe o saldo: ");
            double saldo = scanner.nextDouble();

            System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo " + saldo + " já está disponível para saque!");

            scanner.close();

    }
}

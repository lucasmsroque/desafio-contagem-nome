import java.util.Scanner;

public class ContagemNome {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Leitura do nome
        System.out.print("Digite o nome do usuário: ");
        String nome = scanner.nextLine();

        // 2. Leitura do número positivo
        System.out.print("Digite um número positivo: ");
        int n = scanner.nextInt();

        // 3. Contagem crescente (de 0 até n) usando for
        System.out.println("\nContagem crescente:");
        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }

        // 4. Contagem decrescente (de n até 0) usando while
        System.out.println("\nContagem decrescente:");
        int contador = n;
        while (contador >= 0) {
            System.out.println(contador);
            contador--;
        }

        // 5 e 6. Exibição condicional do nome
        System.out.println("\nNome:");
        if (nome.length() > 6) {
            // Mais de 6 letras: exibe o nome n vezes
            for (int i = 0; i < n; i++) {
                System.out.println(nome);
            }
        } else {
            // 6 letras ou menos: exibe apenas uma vez
            System.out.println(nome);
        }

        scanner.close();
    }
}

import java.util.Scanner;

public class Main {
    private static final int LIMITE_CARROS = 50;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = lerQuantidade(scanner);
        Carro[] carros = new Carro[quantidade];

        for (int i = 0; i < quantidade; i++) {
            System.out.println("\nCadastro do carro " + (i + 1));

            System.out.print("Nome: ");
            String nome = lerTexto(scanner);

            System.out.print("Marca: ");
            String marca = lerTexto(scanner);

            System.out.print("Modelo: ");
            String modelo = lerTexto(scanner);

            System.out.print("Ano: ");
            int ano = lerInteiro(scanner);

            System.out.print("Preco: ");
            double preco = lerDouble(scanner);

            carros[i] = new Carro(nome, marca, modelo, ano, preco);
        }

        exibirResumo(carros);
        scanner.close();
    }

    private static int lerQuantidade(Scanner scanner) {
        int quantidade;

        do {
            System.out.print("Quantos carros deseja cadastrar? (1 a " + LIMITE_CARROS + "): ");
            quantidade = lerInteiro(scanner);

            if (quantidade < 1 || quantidade > LIMITE_CARROS) {
                System.out.println("Quantidade invalida. Informe um valor entre 1 e " + LIMITE_CARROS + ".");
            }
        } while (quantidade < 1 || quantidade > LIMITE_CARROS);

        return quantidade;
    }

    private static void exibirResumo(Carro[] carros) {
        double somaPrecos = 0;

        System.out.println("\nNomes dos carros cadastrados:");
        for (Carro carro : carros) {
            System.out.println("- " + carro.getNome());
            somaPrecos += carro.getPreco();
        }

        System.out.println("\nQuantidade de carros criados: " + carros.length);
        System.out.printf("Soma do preco total: R$ %.2f%n", somaPrecos);
    }

    private static String lerTexto(Scanner scanner) {
        return scanner.nextLine().replace("\uFEFF", "").trim();
    }

    private static int lerInteiro(Scanner scanner) {
        return Integer.parseInt(lerTexto(scanner));
    }

    private static double lerDouble(Scanner scanner) {
        String valor = lerTexto(scanner);

        if (valor.contains(",")) {
            valor = valor.replace(".", "").replace(",", ".");
        }

        return Double.parseDouble(valor);
    }
}

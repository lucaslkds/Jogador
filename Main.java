package exe2;
import java.util.Scanner; // Importa a classe Scanner para ler dados digitados pelo usuário

// Classe principal
// A classe onde o programa será executado
public class Main {

    // Método main: ponto de início da execução do programa
    public static void main(String[] args) {

        // Cria o Scanner para ler os dados digitados pelo usuário
        Scanner scanner = new Scanner(System.in);

        // Declara uma variável do tipo Jogador
        // Isso permitirá que o objeto seja polimórfico
        Jogador jogador;

        // Pede ao usuário para escolher o tipo de jogador
        System.out.println("Escolha o tipo de jogador:");
        System.out.println("1 - Futebol");
        System.out.println("2 - Futsal");
        System.out.print("Digite a opção desejada: ");

        // Lê a opção digitada pelo usuário
        int tipo = scanner.nextInt();

        // Limpa a quebra de linha após o nextInt()
        scanner.nextLine();

        // Pede o nome do jogador
        System.out.print("Digite o nome do jogador: ");
        String nome = scanner.nextLine();

        // Pede a idade do jogador
        System.out.print("Digite a idade do jogador: ");
        int idade = scanner.nextInt();

        // Limpa a quebra de linha após o nextInt()
        scanner.nextLine();

        // Pede a posição do jogador
        System.out.print("Digite a posição do jogador: ");
        String posicao = scanner.nextLine();

        // Estrutura condicional para decidir qual tipo de jogador será criado
        if (tipo == 1) {
            // Cria um jogador de futebol
            jogador = new JogadorFutebol(nome, idade, posicao);
        } else if (tipo == 2) {
            // Cria um jogador de futsal
            jogador = new JogadorFutsal(nome, idade, posicao);
        } else {
            // Se o usuário escolher uma opção inválida
            System.out.println("Opção inválida.");
            scanner.close();
            return; // Encerra o programa
        }

        // Chama o método para apresentar o jogador
        jogador.apresentar();

        // Chama o método treinar() para simular o treinamento
        jogador.treinar();

        // Chama o método jogar() para simular o jogo
        jogador.jogar();

        // Fecha o Scanner ao final do programa
        scanner.close();
    }
}
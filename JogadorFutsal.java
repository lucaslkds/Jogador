package exe2;
// Classe JogadorFutsal, que herda da classe Jogador
// Representa um jogador de futsal com comportamentos específicos
public class JogadorFutsal extends Jogador {

    // Construtor da classe JogadorFutsal que chama o construtor da classe Jogador
    public JogadorFutsal(String nome, int idade, String posicao) {
        super(nome, idade, posicao); // Chama o construtor da classe mãe (Jogador)
    }

    // Sobrescrita do método treinar(), específico para futsal
    @Override
    public void treinar() {
        System.out.println("O jogador de futsal está treinando em quadra com passes rápidos e movimentação curta.");
    }

    // Sobrescrita do método jogar(), específico para futsal
    @Override
    public void jogar() {
        System.out.println("O jogador de futsal está jogando uma partida em quadra.");
    }
}
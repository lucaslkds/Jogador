package exe2;
// Classe JogadorFutebol, que herda da classe Jogador
// Representa um jogador de futebol com comportamentos específicos
public class JogadorFutebol extends Jogador {

    // Construtor da classe JogadorFutebol que chama o construtor da classe Jogador
    public JogadorFutebol(String nome, int idade, String posicao) {
        super(nome, idade, posicao); // Chama o construtor da classe mãe (Jogador)
    }

    // Sobrescrita do método treinar(), específico para futebol
    @Override
    public void treinar() {
        System.out.println("O jogador de futebol está treinando no campo com bola e exercícios táticos.");
    }

    // Sobrescrita do método jogar(), específico para futebol
    @Override
    public void jogar() {
        System.out.println("O jogador de futebol está jogando uma partida em campo aberto.");
    }
}
package exe2;
public class Jogador {

    // Atributo privado para armazenar o nome do jogador
    private String nome;

    // Atributo privado para armazenar a idade do jogador
    private int idade;

    // Atributo privado para armazenar a posição do jogador em campo
    private String posicao;

    // Construtor da classe Jogador, que inicializa nome, idade e posição
    public Jogador(String nome, int idade, String posicao) {
        this.nome = nome;
        this.idade = idade;
        this.posicao = posicao;
    }

    // Método que retorna o nome do jogador
    public String getNome() {
        return nome;
    }

    // Método que altera o nome do jogador
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método que retorna a idade do jogador
    public int getIdade() {
        return idade;
    }

    // Método que altera a idade do jogador
    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Método que retorna a posição do jogador
    public String getPosicao() {
        return posicao;
    }

    // Método que altera a posição do jogador
    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    // Método para apresentar o jogador com suas informações
    public void apresentar() {
        System.out.println("Olá! O jogador se chama " + nome + ", tem " + idade + " anos e atua na posição " + posicao + ".");
    }

    // Método para indicar que o jogador está treinando (será sobrescrito nas classes filhas)
    public void treinar() {
        System.out.println("O jogador está treinando.");
    }

    // Método para indicar que o jogador está jogando (será sobrescrito nas classes filhas)
    public void jogar() {
        System.out.println("O jogador está jogando.");
    }
}
import java.util.ArrayList;
import java.util.List;

public class Time {

    private int id;
    private String nome;
    private String cidade;
    private int capacidade;

    private List<Jogador> jogadores;

    public Time() {
        jogadores = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome do time nao pode ser vazio.");
            return;
        }

        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty()) {
            System.out.println("Erro: a cidade do time nao pode ser vazia.");
            return;
        }

        this.cidade = cidade;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        if (capacidade <= 0) {
            System.out.println(
                    "Erro: a capacidade deve ser maior que zero."
            );
            return;
        }

        this.capacidade = capacidade;
    }

    // O próprio Time controla a entrada de jogadores.
    public boolean adicionarJogador(Jogador jogador) {

        if (jogador == null) {
            return false;
        }

        if (!possuiVaga()) {
            return false;
        }

        jogadores.add(jogador);

        return true;
    }

    // O próprio Time controla a remoção de jogadores.
    public boolean removerJogador(Jogador jogador) {

        if (jogador == null) {
            return false;
        }

        return jogadores.remove(jogador);
    }

    // O próprio Time calcula sua folha salarial.
    public double calcularFolhaSalarial() {

        double total = 0;

        for (Jogador jogador : jogadores) {
            total += jogador.getSalario();
        }

        return total;
    }

    // Retorna a quantidade atual de jogadores.
    public int getTotalJogadores() {
        return jogadores.size();
    }

    // O próprio Time verifica se ainda possui espaço.
    public boolean possuiVaga() {
        return jogadores.size() < capacidade;
    }

    // Retorna quantas vagas ainda estão disponíveis.
    public int getVagasDisponiveis() {
        return capacidade - jogadores.size();
    }

    // Verifica se o time está lotado.
    public boolean estaLotado() {
        return jogadores.size() >= capacidade;
    }

    // Permite consultar os jogadores do time.
    public List<Jogador> getJogadores() {
        return jogadores;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class Liga {

    private String nome;
    private List<Time> times;
    private List<Jogador> jogadores;
    private List<Partida> partidas;

    public Liga(String nome) {
        this.nome = nome;
        this.times = new ArrayList<>();
        this.jogadores = new ArrayList<>();
        this.partidas = new ArrayList<>();
    }

    public void cadastrarTime(String nome, String cidade, int capacidade) {

        Time time = new Time();

        time.setId(times.size() + 1);
        time.setNome(nome);
        time.setCidade(cidade);
        time.setCapacidade(capacidade);

        times.add(time);

        System.out.println("Time cadastrado: " + nome);
    }

    public void cadastrarJogador(String nome, String posicao,
                                 double salario, int timeId) {

        Time time = buscarTime(timeId);

        if (time == null) {
            System.out.println(
                    "Erro: time " + timeId + " nao encontrado."
            );
            return;
        }

        Jogador jogador = new Jogador();

        jogador.setId(jogadores.size() + 1);
        jogador.setNome(nome);
        jogador.setPosicao(posicao);
        jogador.setSalario(salario);
        jogador.setTimeId(timeId);

        if (!time.adicionarJogador(jogador)) {
            System.out.println("Erro: time sem capacidade.");
            return;
        }

        jogadores.add(jogador);

        System.out.println(
                "Jogador cadastrado: "
                + nome + " -> " + time.getNome()
        );
    }

    public void transferirJogador(int jogadorId,
                                   int timeOrigemId,
                                   int timeDestinoId) {

        Jogador jogador = buscarJogador(jogadorId);

        Time origem = buscarTime(timeOrigemId);
        Time destino = buscarTime(timeDestinoId);

        if (jogador == null) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        if (origem == null || destino == null) {
            System.out.println(
                    "Time de origem ou destino nao encontrado."
            );
            return;
        }

        if (jogador.getTimeId() != timeOrigemId) {
            System.out.println(
                    "Jogador nao pertence ao time de origem informado."
            );
            return;
        }

        if (!destino.possuiVaga()) {
            System.out.println(
                    "Time de destino sem capacidade."
            );
            return;
        }

        origem.removerJogador(jogador);

        destino.adicionarJogador(jogador);

        jogador.transferirPara(timeDestinoId);

        System.out.println(
                "Transferencia realizada: jogador "
                + jogadorId
                + " -> time "
                + timeDestinoId
        );
    }

    public double calcularFolhaSalarial(int timeId) {

        Time time = buscarTime(timeId);

        if (time == null) {
            return 0;
        }

        return time.calcularFolhaSalarial();
    }

    public void sortearPartidas() {

        partidas.clear();

        for (int i = 0; i < times.size(); i++) {

            for (int k = i + 1; k < times.size(); k++) {

                Partida partida = new Partida(
                        times.get(i),
                        times.get(k)
                );

                partidas.add(partida);
            }
        }

        System.out.println(
                "Partidas sorteadas: "
                + partidas.size()
        );
    }

    public void calcularEstatisticas() {

        System.out.println(
                "\n=== Estatisticas da Liga: "
                + nome
                + " ==="
        );

        for (Time time : times) {

            System.out.printf(
                    "%-20s | Jogadores: %2d | Folha: R$ %,.2f%n",
                    time.getNome(),
                    time.getTotalJogadores(),
                    time.calcularFolhaSalarial()
            );
        }
    }

    // CORREÇÃO DO LONG METHOD:
    // O método principal apenas coordena a geração da classificação.
    public void gerarClassificacao() {

        System.out.println(
                "\n=== Classificacao ==="
        );

        exibirClassificacao();
    }

    // Responsável somente por exibir os times.
    private void exibirClassificacao() {

        for (int i = 0; i < times.size(); i++) {

            Time time = times.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + time.getNome()
                    + " ("
                    + time.getCidade()
                    + ")"
            );
        }
    }

    // Calcula os pontos de um time.
    private int calcularPontos(Time time) {

        int pontos = 0;

        for (Partida partida : partidas) {

            if (partida.getTimeAId() == time.getId()) {

                if (partida.getGolsTimeA() > partida.getGolsTimeB()) {
                    pontos += 3;
                } else if (partida.getGolsTimeA() == partida.getGolsTimeB()) {
                    pontos += 1;
                }

            } else if (partida.getTimeBId() == time.getId()) {

                if (partida.getGolsTimeB() > partida.getGolsTimeA()) {
                    pontos += 3;
                } else if (partida.getGolsTimeB() == partida.getGolsTimeA()) {
                    pontos += 1;
                }
            }
        }

        return pontos;
    }

    // Calcula o saldo de gols de um time.
    private int calcularSaldoGols(Time time) {

        int saldo = 0;

        for (Partida partida : partidas) {

            if (partida.getTimeAId() == time.getId()) {

                saldo += partida.getGolsTimeA();
                saldo -= partida.getGolsTimeB();

            } else if (partida.getTimeBId() == time.getId()) {

                saldo += partida.getGolsTimeB();
                saldo -= partida.getGolsTimeA();
            }
        }

        return saldo;
    }

    // Calcula o aproveitamento do time.
    private double calcularAproveitamento(Time time) {

        int pontos = calcularPontos(time);

        int partidasJogadas = 0;

        for (Partida partida : partidas) {

            if (partida.getTimeAId() == time.getId()
                    || partida.getTimeBId() == time.getId()) {

                partidasJogadas++;
            }
        }

        if (partidasJogadas == 0) {
            return 0;
        }

        int pontosMaximos = partidasJogadas * 3;

        return ((double) pontos / pontosMaximos) * 100;
    }

    public void salvarEmArquivo(String caminho) {

        try (FileWriter fw = new FileWriter(caminho)) {

            fw.write(
                    "Liga: "
                    + nome
                    + "\n"
            );

            fw.write(
                    "Times: "
                    + times.size()
                    + "\n"
            );

            fw.write(
                    "Jogadores: "
                    + jogadores.size()
                    + "\n"
            );

            fw.write(
                    "Partidas: "
                    + partidas.size()
                    + "\n"
            );

            for (Time time : times) {

                fw.write(
                        "  "
                        + time.getNome()
                        + " | Folha: R$"
                        + time.calcularFolhaSalarial()
                        + "\n"
                );
            }

            System.out.println(
                    "Dados salvos em: "
                    + caminho
            );

        } catch (IOException e) {

            System.out.println(
                    "Erro ao salvar: "
                    + e.getMessage()
            );
        }
    }

    public Jogador buscarJogador(int id) {

        for (Jogador jogador : jogadores) {

            if (jogador.getId() == id) {
                return jogador;
            }
        }

        return null;
    }

    public Time buscarTime(int id) {

        for (Time time : times) {

            if (time.getId() == id) {
                return time;
            }
        }

        return null;
    }

    public String getNome() {
        return nome;
    }

    public List<Time> getTimes() {
        return times;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }
}

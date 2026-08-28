public class Main {

    public static void main(String[] args) {

        Liga liga = new Liga(
                "Liga Brasileira de Demonstracao"
        );

        liga.cadastrarTime(
                "Flamengo",
                "Rio de Janeiro",
                25
        );

        liga.cadastrarTime(
                "Palmeiras",
                "Sao Paulo",
                25
        );

        liga.cadastrarTime(
                "Gremio",
                "Porto Alegre",
                25
        );

        liga.cadastrarJogador(
                "Gabigol",
                "Atacante",
                300000,
                1
        );

        liga.cadastrarJogador(
                "Diego",
                "Meia",
                200000,
                1
        );

        liga.cadastrarJogador(
                "Dudu",
                "Atacante",
                280000,
                2
        );

        System.out.println(
                "\n--- Folha antes da transferencia ---"
        );

        System.out.printf(
                "Flamengo: R$ %,.2f%n",
                liga.calcularFolhaSalarial(1)
        );

        System.out.printf(
                "Palmeiras: R$ %,.2f%n",
                liga.calcularFolhaSalarial(2)
        );

        liga.transferirJogador(
                1,
                1,
                2
        );

        System.out.println(
                "\n--- Folha apos a transferencia ---"
        );

        System.out.printf(
                "Flamengo: R$ %,.2f%n",
                liga.calcularFolhaSalarial(1)
        );

        System.out.printf(
                "Palmeiras: R$ %,.2f%n",
                liga.calcularFolhaSalarial(2)
        );

        liga.sortearPartidas();

        liga.calcularEstatisticas();

        liga.gerarClassificacao();

        liga.salvarEmArquivo(
                "liga_dados.txt"
        );

        Time flamengo = liga.buscarTime(1);
        Time palmeiras = liga.buscarTime(2);

        // CORREÇÃO DO LONG PARAMETER LIST
        // Agora a partida recebe somente os dois times.
        Partida partida = new Partida(
                flamengo,
                palmeiras
        );

        // Os outros dados são definidos separadamente.
        partida.definirData("2024-06-01");
        partida.definirPlacar(2, 1);
        partida.definirLocal("Maracana");
        partida.definirArbitro(99);

        System.out.println(
                "\nPartida: Time "
                + partida.getTimeAId()
                + " x Time "
                + partida.getTimeBId()
                + " | "
                + partida.getGolsTimeA()
                + " x "
                + partida.getGolsTimeB()
                + " em "
                + partida.getLocal()
        );
    }
}
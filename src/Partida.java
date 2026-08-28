public class Partida {

    private int timeAId;
    private int timeBId;
    private String data;
    private int golsTimeA;
    private int golsTimeB;
    private String local;
    private int arbitroId;

    // CORREÇÃO:
    // O construtor agora recebe apenas os dois times.
    // Antes recebia 7 parâmetros.
    public Partida(Time timeA, Time timeB) {

        this.timeAId = timeA.getId();
        this.timeBId = timeB.getId();

        this.data = "TBD";
        this.golsTimeA = 0;
        this.golsTimeB = 0;
        this.local = timeA.getCidade();
        this.arbitroId = 0;
    }

    // Permite definir a data da partida
    public void definirData(String data) {
        this.data = data;
    }

    // Permite definir o placar da partida
    public void definirPlacar(int golsTimeA, int golsTimeB) {
        this.golsTimeA = golsTimeA;
        this.golsTimeB = golsTimeB;
    }

    // Permite definir o local
    public void definirLocal(String local) {
        this.local = local;
    }

    // Permite definir o árbitro
    public void definirArbitro(int arbitroId) {
        this.arbitroId = arbitroId;
    }

    public int getTimeAId() {
        return timeAId;
    }

    public int getTimeBId() {
        return timeBId;
    }

    public String getData() {
        return data;
    }

    public int getGolsTimeA() {
        return golsTimeA;
    }

    public int getGolsTimeB() {
        return golsTimeB;
    }

    public String getLocal() {
        return local;
    }

    public int getArbitroId() {
        return arbitroId;
    }
}
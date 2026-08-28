public class Jogador {

    private int id;
    private String nome;
    private String posicao;
    private double salario;
    private int timeId;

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
        this.nome = nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getTimeId() {
        return timeId;
    }

    public void setTimeId(int timeId) {
        this.timeId = timeId;
    }

    // CORREÇÃO DO DATA CLASS:
    // O próprio jogador controla sua transferência.
    public void transferirPara(int novoTimeId) {
        this.timeId = novoTimeId;
    }

    // CORREÇÃO DO DATA CLASS:
    // O próprio jogador controla o reajuste do seu salário.
    public void aumentarSalario(double valor) {
        if (valor > 0) {
            this.salario += valor;
        }
    }

    // CORREÇÃO DO DATA CLASS:
    // Permite aplicar um aumento percentual no salário.
    public void receberAumentoPercentual(double percentual) {
        if (percentual > 0) {
            this.salario += this.salario * (percentual / 100);
        }
    }

    // CORREÇÃO DO DATA CLASS:
    // O próprio jogador verifica uma condição relacionada ao seu salário.
    public boolean possuiSalarioMaiorQue(double valor) {
        return this.salario > valor;
    }
}
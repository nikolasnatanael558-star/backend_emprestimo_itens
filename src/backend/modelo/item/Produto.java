package backend.modelo.item;

public abstract class Produto {
    private String tipo, nome, patrimonio;
    private boolean estaDisponivel;

    public Produto(String nome, String patrimonio) {
        this.nome = nome;
        this.patrimonio = patrimonio;
        this.estaDisponivel = true;
    }

    public Produto(String nome, String patrimonio, boolean estaDisponivel) {
        this.nome = nome;
        this.patrimonio = patrimonio;
        this.estaDisponivel = estaDisponivel;
    }

    public abstract String getTipo();

    public abstract long getTempoParaDevolucao();

    public void marcarComoDisponivel(){
        estaDisponivel = true;
    }
    public void marcarComoEmprestado(){
        estaDisponivel = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public boolean getEstaDisponivel() {
        return estaDisponivel;
    }

    public void setEstaDisponivel(boolean estaDisponivel) {
        this.estaDisponivel = estaDisponivel;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "tipo='" + tipo + '\'' +
                ", nome='" + nome + '\'' +
                ", patrimonio='" + patrimonio + '\'' +
                ", estaDisponivel=" + estaDisponivel +
                '}';
    }
}
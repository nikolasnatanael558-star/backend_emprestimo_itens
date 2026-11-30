package backend.modelo;

public class Pessoa{
    private String nome;
    private String matricula;
    private boolean pegouEmprestado;
    private double valorMulta;

    public Pessoa(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.pegouEmprestado = false;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", pegouEmprestado=" + pegouEmprestado +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setPegouEmprestado(boolean b){
        pegouEmprestado = true;
    }

    public void setPagarMulta(double valorMulta){
        this.valorMulta = valorMulta;
    }
}

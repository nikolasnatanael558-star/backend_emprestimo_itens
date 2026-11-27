package backend.Classes;

import backend.Classes.Itens.Notebook;
import backend.Classes.Itens.Produto;

import java.time.LocalDate;

public class Pessoa{
    private String nome;
    private String matricula;
    private boolean pegouEmprestado=false;
    private double valorMulta;

    public Pessoa(String matricula, String nome) {
        this.nome = nome;
        this.matricula = matricula;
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

    public void setPegouEmprestado(){
        pegouEmprestado = true;
        LocalDate dataEmprestado = LocalDate.now();
    }

    public void setPagarMulta(double valorMulta){
        this.valorMulta = valorMulta;
    }
}

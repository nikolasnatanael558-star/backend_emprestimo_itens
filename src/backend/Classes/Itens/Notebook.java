package backend.Classes.Itens;

import backend.Classes.Pessoa;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Notebook extends Produto{
    int diasParaMulta=5;
    double valorMulta;
    public Notebook(String nome, String patrimonio) {
        super(nome, patrimonio);
    }
    @Override
    public void foiDevolvido(){
        super.foiDevolvido();
                long dias = ChronoUnit.DAYS.between(diaEmprestado, diaDevolvido);
                if (dias > diasParaMulta){
                    valorMulta = (dias - diasParaMulta)*5;
                    pessoa.
                }

    }
}
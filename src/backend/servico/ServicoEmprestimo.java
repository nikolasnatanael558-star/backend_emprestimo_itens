package backend.servico;

import backend.Entidades.Itens.Produto;

import java.util.ArrayList;

public abstract class ServicoEmprestimo {
    public void listarProdutos(ArrayList<Produto> listaProdutos){
        for (Produto p: listaProdutos){
            System.out.println("Tipo "+p.getTipo()+" Patrimonio "+p.getPatrimonio()+" Descricao "+p.getNome());
    }
    }
}

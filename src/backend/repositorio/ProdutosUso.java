package backend.repositorio;

import backend.modelo.item.Produto;

import java.util.ArrayList;

public interface ProdutosUso {
    public ArrayList<Produto> carregarAcervo();

    public void cadastrarProduto(String nome, String patrimonio, String item);

    Produto getProduto(String patrimonio);


    //public void deletarProduto();
}

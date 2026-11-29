package backend.repositório;

import backend.Entidades.Itens.Produto;

import java.util.ArrayList;

public interface ProdutosUso {
    public ArrayList<Produto> carregarAcervo();

    public void cadastrarProduto(String nome, String patrimonio, String item);


    //public void deletarProduto();
}

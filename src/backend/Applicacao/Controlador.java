package backend.Applicacao;

import backend.Entidades.Itens.*;
import backend.repositório.ProdutoRepositorio;
import backend.servico.ServicoEmprestimo;

import java.util.ArrayList;
import java.util.Scanner;

public class Controlador {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProdutoRepositorio acervo = new ProdutoRepositorio();
        ServicoEmprestimo emprestimo = new ServicoEmprestimo() {
        };
        acervo.carregarCSV();
        // Cadastrar
        while (true) {

            System.out.println("Sistema de Emprestimos de utensilios.");
            System.out.println("-----------------------------------------");
            System.out.println("Escolha o valor referente a opção desejada: " +
                    "\n1. Listar Produtos. " +
                    "\n2.Listar Emprestimos " +
                    "\n3. Cadastrar Produto" +
                    "\n4. Registrar Emprestimo. " +
                    "\n5. Registrar Devolução." +
                    "\n6. Sair.");

            int opcao = sc.nextInt();

            if (opcao == 1){
                ArrayList<Produto> produtos = acervo.carregarCSV();
                emprestimo.listarProdutos(produtos);
            }
        }
    }
}

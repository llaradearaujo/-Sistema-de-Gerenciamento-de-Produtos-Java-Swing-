package controller;

import dao.ProdutoDao;
import modelo.Produto;

import java.util.ArrayList;

public class ProdutoController {
    private ProdutoDao p = new ProdutoDao();

    public void adicionarProduto(String nome, int quantidade, double preco, String validade){

        Produto produto = new Produto(nome, preco, quantidade, validade);
        p.adicionarProduto(produto);
    }

    public ArrayList<Produto> listar() {
        return p.listarProdutos();
    }

    public void removerProduto(int produto) {
        p.removerProduto(produto);
    }
    public void atualizarProduto(int index, String nome, int quantidade, double preco, String validade) {
        p.atualizarProduto(index, nome, preco, quantidade, validade);
    }


}
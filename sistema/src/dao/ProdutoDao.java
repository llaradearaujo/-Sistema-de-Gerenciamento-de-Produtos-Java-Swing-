package dao;

import modelo.Produto;

import java.util.ArrayList;

public class ProdutoDao {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public ArrayList<Produto> listarProdutos() {
        return produtos;
    }

    public void removerProduto(int produto) {
        produtos.remove(produto);
    }

    public void atualizarProduto(int index, String nome, double preco, int quantidade, String validade) {
        Produto produto = new Produto(nome, preco, quantidade, validade);
        produtos.set(index, produto);
    }
}


package controller;

import dao.UsuarioDao;

public class UsuarioController {
    private UsuarioDao u = new UsuarioDao();

    public boolean autenticar(String nome, String senha) {
        return u.autenticar(nome, senha);
    }
}

package dao;

import modelo.Usuario;

import java.util.ArrayList;

public class UsuarioDao {
    ArrayList<Usuario> usuarios = new ArrayList<>();

    public UsuarioDao() {
        usuarios.add(new Usuario("admin", "admin123"));
        usuarios.add(new Usuario("diva", "1234"));
    }

    public boolean autenticar(String nome, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equals(nome) && usuario.getSenha().equals(senha)) {
                return true;
            }
        }
        return false;
    }


}

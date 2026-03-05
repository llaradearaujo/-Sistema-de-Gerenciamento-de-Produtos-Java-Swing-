import controller.UsuarioController;
import view.TelaLogin;
import view.TelaProduto;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        TelaLogin telaLogin = new TelaLogin();
        telaLogin.setVisible(true);


        while (!telaLogin.autenticacao()) {
            // Se o usuário fechar a janela de login
            if (!telaLogin.isVisible()) {
                JOptionPane.showMessageDialog(null, "Login cancelado. Fechando aplicação...");
                System.exit(0);
                return;
            }
            // Aguarda o usuário clicar no botão de login
            try {
                Thread.sleep(100); // Pequeno delay para não travar a UI
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Login bem-sucedido
        telaLogin.dispose(); // Fecha a tela de login

        // Cria e mostra a tela de produto
        TelaProduto telaProduto = new TelaProduto();
        telaProduto.setLocationRelativeTo(null);
        telaProduto.setVisible(true);
    }

}
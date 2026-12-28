import javax.swing.*;
//cliente conecta ao servidor pelo rmi, mas agora quem cuida do rmi e o remote proxy
public class Cliente {
    public void iniciar(){ //passando pela funcao iniciar
        ServicoPessoa servico; //cria um servico que implementa a interface servico pessoa
        try{ //try, por ser conexão pode dar erro
            servico = new ProxyServicoRemoto("rmi://localhost/ServicoPessoa"); //remote proxy: faz o lookup e cuida da rede
        } catch (Exception e){ //caso da um erro mostra um optionPane para mostrar erro
            JOptionPane.showMessageDialog(null, "Não foi possível conectar.");
            return;
        }

         TabelaGUI gui = new TabelaGUI(servico); //cria o objeto gui que serve para a interface visual para o usuario, passando de parametro o remote proxy

        if (gui.autenticar()) { //se o metodo autenticar é true
            gui.setVisible(true); // a gui fica visivel
        } else { // se não
            System.exit(0); //o sistema sai
        }
    }
    public static void main(String[] args) {
        new Cliente().iniciar(); //inicia o cliente
    }
}
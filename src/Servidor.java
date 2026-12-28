import java.rmi.*;
import java.rmi.registry.LocateRegistry;
//servidor
public class Servidor {

    public void iniciar() throws Exception {
        PessoaDAO dao = new ProxyVirtualPessoaDAO(); //virtual proxy: ainda nao conecta em nada, so quando for usado (a escolha banco/CSV foi para dentro dele)
        ServicoPessoa SujeitoReal = new ServicoPessoaReal(dao); //servico pessoa recebe o real com parametro os elementos do dao
        ServicoPessoa proxy = new ProxyServicoPessoa(SujeitoReal, dao); //protection proxy: confere login e cargo antes do real

        LocateRegistry.createRegistry(1099); //cria o registro dessa porta
        Naming.bind("rmi:///ServicoPessoa", proxy); //da o nome a porta e passa o objeto remoto

        System.out.println("Servidor ligado");
    }

    public static void main(String[] args){
        try{
            new Servidor().iniciar(); //inicia o servidor
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
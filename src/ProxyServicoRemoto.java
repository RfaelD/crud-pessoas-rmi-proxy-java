import java.rmi.*;
import java.util.*;
//REMOTE PROXY (lado do cliente): representa no cliente um objeto que esta em outra maquina
//a GUI chama este objeto como se o servico fosse local; ele cuida de toda a parte de rede do RMI
public class ProxyServicoRemoto implements ServicoPessoa{
    private String endereco; //endereco do objeto remoto no registro
    private ServicoPessoa stub; //o stub que o RMI devolve no lookup

    public ProxyServicoRemoto(String endereco) throws RemoteException {
        this.endereco = endereco;
        conectar(); //ja tenta conectar ao ser criado, para o cliente saber logo se o servidor esta ligado
    }

    private ServicoPessoa conectar() throws RemoteException { //faz o lookup so se ainda nao tiver um stub
        if(stub == null){
            try{
                stub = (ServicoPessoa) Naming.lookup(endereco);
            } catch (NotBoundException | java.net.MalformedURLException e){
                throw new RemoteException("Serviço não encontrado em " + endereco, e);
            }
        }
        return stub;
    }

    private void desconectar(){ //joga o stub fora, para o proximo conectar() fazer um lookup novo
        stub = null;
    }

    //em cada metodo: tenta uma vez; se a rede falhar, reconecta e tenta de novo uma unica vez

    @Override
    public ArrayList<Pessoa> listar(String matricula, String senha) throws RemoteException, AcessoNegadoException{
        try{
            return conectar().listar(matricula, senha);
        } catch (RemoteException e){
            desconectar();
            return conectar().listar(matricula, senha);
        }
    }

    @Override
    public void atualizar(String matricula, String senha, int indice, Pessoa pessoa) throws RemoteException, AcessoNegadoException{
        try{
            conectar().atualizar(matricula, senha, indice, pessoa);
        } catch (RemoteException e){
            desconectar();
            conectar().atualizar(matricula, senha, indice, pessoa);
        }
    }

    @Override
    public void remover(String matricula, String senha, int indice) throws RemoteException, AcessoNegadoException{
        try{
            conectar().remover(matricula, senha, indice);
        } catch (RemoteException e){
            desconectar();
            conectar().remover(matricula, senha, indice);
        }
    }

    @Override
    public void salvar(String matricula, String senha) throws RemoteException, AcessoNegadoException{
        try{
            conectar().salvar(matricula, senha);
        } catch (RemoteException e){
            desconectar();
            conectar().salvar(matricula, senha);
        }
    }
}
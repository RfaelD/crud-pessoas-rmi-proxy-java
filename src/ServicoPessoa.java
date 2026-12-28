import java.rmi.*;
import java.util.*;

public interface ServicoPessoa extends Remote{ // interface para o Proxy e a implementação real
    ArrayList<Pessoa> listar(String matricula, String senha) throws RemoteException, AcessoNegadoException;
    void atualizar(String matricula, String senha, int indice, Pessoa pessoa) throws RemoteException, AcessoNegadoException;
    void remover (String matricula, String senha, int indice) throws RemoteException, AcessoNegadoException;
    void salvar ( String matricula, String senha) throws RemoteException, AcessoNegadoException;
}
import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
//PROTECTION PROXY: controla o acesso ao servico real
//alem de conferir o login, agora tambem confere se o cargo da pessoa pode alterar os dados
public class ProxyServicoPessoa extends UnicastRemoteObject implements ServicoPessoa{
    private ServicoPessoa real; //vai usar esse real para chamar os metodos apos verificar
    private PessoaDAO dao; //vai usar para buscar pela matricula para comparar as informações

    public ProxyServicoPessoa(ServicoPessoa real, PessoaDAO dao) throws RemoteException {
        super();
        this.real = real;
        this.dao = dao;
    }

    private Pessoa verificar(String matricula, String senha) throws AcessoNegadoException{ //agora devolve a pessoa logada, para saber o cargo dela
        if(matricula == null || senha == null){ //vai conferir ambas a senha e matricula não são nulas
            throw new AcessoNegadoException("Matricula ou senha incorreta"); //ja lança um erro com a mensagem de acesso negadi
        }

        Pessoa p = dao.buscarMatricula(matricula); //Pessoa p vai receber os dados pelo buscar matricula

        if (p==null || !p.getSenha().equals(senha)){ //vai conferir se p recebeu algum dado sequer, e se a senha estão condizentes
            throw new AcessoNegadoException("Senha incorreta"); //se não, ja lança um erro com a mensagem de acesso negado
        }
        return p;
    }

    private void verificarPermissao(Pessoa p) throws AcessoNegadoException{ //so quem tem o cargo de coordenador pode alterar os dados
        if(!"Coordenador".equalsIgnoreCase(p.getCargo())){
            throw new AcessoNegadoException("Seu cargo não tem permissão para alterar os dados");
        }
    }

    @Override
    public ArrayList<Pessoa> listar(String matricula, String senha) throws RemoteException, AcessoNegadoException{
        verificar(matricula, senha); //qualquer pessoa logada pode listar
        return real.listar(matricula, senha); //vai listar pelo metodo do servico real
    }

    @Override
    public void atualizar(String matricula, String senha, int indice, Pessoa pessoa) throws RemoteException, AcessoNegadoException{
        Pessoa logada = verificar(matricula, senha); //primeiro confere o login
        verificarPermissao(logada); //depois confere se o cargo pode alterar
        real.atualizar(matricula, senha, indice, pessoa);//vai atualizar pelo metodo do servico real
    }

    @Override
    public void remover(String matricula, String senha, int indice) throws RemoteException, AcessoNegadoException{
        Pessoa logada = verificar(matricula, senha);
        verificarPermissao(logada);
        real.remover(matricula, senha, indice); //vai remover pelo metodo do servico real
    }

    @Override
    public void salvar(String matricula, String senha)throws RemoteException, AcessoNegadoException{
        Pessoa logada = verificar(matricula, senha);
        verificarPermissao(logada);
        real.salvar(matricula, senha);//vai salvar pelo metodo do servico real
    }
}
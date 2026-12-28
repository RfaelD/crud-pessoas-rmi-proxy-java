import java.util.*;

public class ServicoPessoaReal implements ServicoPessoa{ //implementação real vai ser basicamente puxar os metodos do dao, porem recebendo matricula e senha de parametros 
    private PessoaDAO dao;

    public ServicoPessoaReal(PessoaDAO dao) {
        this.dao = dao;
    }

    @Override
    public ArrayList<Pessoa> listar(String matricula, String senha){
        return  dao.listar();
    }

    @Override
    public void atualizar(String matricula, String senha, int indice, Pessoa pessoa){
        dao.atualizar(indice, pessoa);
    }

    @Override
    public void remover (String matricula, String senha, int indice){
        dao.remover(indice);
    }

    @Override
    public void salvar ( String matricula, String senha){
        dao.salvar();
    }
}
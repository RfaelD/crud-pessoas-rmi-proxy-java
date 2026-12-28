import java.util.*;

public interface PessoaDAO { //Interface dao, ele que vai manipular o banco de dados
    ArrayList<Pessoa> listar();
    Pessoa buscarMatricula(String matricula);
    void remover(int indice);
    void atualizar(int indice, Pessoa pessoa);
    void salvar();
}
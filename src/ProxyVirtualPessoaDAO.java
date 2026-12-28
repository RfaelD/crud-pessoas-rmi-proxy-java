import java.util.ArrayList;
//VIRTUAL PROXY: adia a criacao de um objeto caro ate o momento em que ele e realmente usado
//aqui o objeto caro e o DAO real (abrir a conexao com o banco ou ler o CSV inteiro)
//o servidor sobe na hora, e a conexao so e feita quando chega a primeira operacao (o primeiro login)
public class ProxyVirtualPessoaDAO implements PessoaDAO{
    private PessoaDAO real; //comeca null: o DAO real ainda nao existe

    private PessoaDAO dao(){ //cria o DAO real so na primeira vez que alguem precisar dele
        if(real == null){
            try{
                real = PessoaDaoBD.instanciar();
                System.out.println("Primeiro acesso: conectado ao banco de dados");
            } catch (Exception e){
                System.out.println("Primeiro acesso: banco de dados inacessivel (" + e.getMessage() + "), usando arquivo CSV local");
                real = PessoaDAOCSV.instanciar();
            }
        }
        return real;
    }

    @Override
    public synchronized ArrayList<Pessoa> listar() {
        return dao().listar();
    }

    @Override
    public synchronized void atualizar(int indice, Pessoa pessoa) {
        dao().atualizar(indice, pessoa);
    }

    @Override
    public synchronized void remover(int indice) {
        dao().remover(indice);
    }

    @Override
    public synchronized Pessoa buscarMatricula(String matricula) {
        return dao().buscarMatricula(matricula);
    }

    @Override
    public synchronized void salvar() {
        dao().salvar();
    }
}
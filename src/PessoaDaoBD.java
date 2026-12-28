import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PessoaDaoBD implements PessoaDAO{
    private static PessoaDaoBD instanciaUnica; //instancia unica (singlaton)
    private Connection connection; //conexão

    private String nomeBC = "jdbc:mysql://localhost/escola"; //nome do banco de dados
    private String nomeUser = "root"; //nome do usuario
    private String password = ""; //senha do banco de dados

    private PessoaDaoBD() throws SQLException, ClassNotFoundException{ // construtor, que procura a classe driver e a conexão
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(nomeBC, nomeUser, password);
        connection.setAutoCommit(false); //não vai atualizar automaticamente
    }
    public static PessoaDaoBD instanciar() throws SQLException, ClassNotFoundException{ //singlaton
        if(instanciaUnica == null){ //se instanciaUnica for igual a null
            instanciaUnica = new PessoaDaoBD(); //vai instanciar outra 
        }
        return instanciaUnica; //retorna essa instancia
    }
    private void fechar(PreparedStatement statement, ResultSet tabela){ //serve para fechar o statement e tabela quando finalizar o método 
        try{
            if(tabela != null){ //confere se há uma tabela
                tabela.close(); //se tiver, fecha
            }
        } catch (SQLException e){
             e.printStackTrace();
        }
        try{
            if(statement != null){ //confere se há um statement
                statement.close(); //se tiver, fecha
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    private String matriculaIndice(int indice){ //vai pegar o indice da pessoa com a matricula
        ArrayList<Pessoa> lista = listar();
        if(indice >= 0 && indice < lista.size()){ //confere se o indice é valido
            return lista.get(indice).getMatricula(); //vai pegar o indice da matricula
        }
        return null; 
    }
    private Pessoa montarPessoa(ResultSet tabela) throws SQLException{ //monta uma pessoa, e recebe um tabela como parametro para passar os valores
        return new Pessoa(
            tabela.getString("matricula"), 
            tabela.getString("nome"), 
            tabela.getString("email"), 
            tabela.getString("senha"),
            tabela.getString("cargo"), 
            tabela.getString("turma"), 
            tabela.getString("setor")
        );
    }

    @Override
    public synchronized ArrayList<Pessoa> listar(){ //método listar
        ArrayList<Pessoa> lista = new ArrayList<Pessoa>();//cria um arraylist temp do tipo pessoa
        String sql = "SELECT * FROM pessoa ORDER BY matricula"; //comando que sera passado: seleciona todos de pessoa ordenado por matricula
        PreparedStatement statement = null; //cria o statement
        ResultSet tabela = null; //cria a tabela

        try{
            statement = connection.prepareStatement(sql); //o statement recebe pelo metodo prepareStatement do connection a string sql
            tabela = statement.executeQuery(); //tabela recebe o comando do statement executado

            while(tabela.next()){ //enquanto não passar para um vazio
                lista.add(montarPessoa(tabela)); //vai add a lista passando o metodo do montar pessoa
            }
        } catch (SQLException e){
            e.printStackTrace();
        } finally { //encerrando esta tabela e o statement
            fechar(statement, tabela);
        }
        return lista;
    }

    @Override 
    public synchronized Pessoa buscarMatricula(String matricula){ //método buscarMatricula
        String sql = "SELECT * FROM pessoa WHERE matricula = ?"; //comando que sera passado: seleciona de pessoas onde a matricula é iqual ao parametro passado 
        PreparedStatement statement = null; //cria o statement
        ResultSet tabela = null; //cria a tabela

        try{
            statement = connection.prepareStatement(sql); //o statement recebe pelo metodo prepareStatement do connection a string sql
            statement.setString(1, matricula); // troca o ? por o parametro matricula
            tabela = statement.executeQuery(); //tabela recebe o comando do statement executado
        
            if(tabela.next()){ //enquanto não passa para um vazio
                return montarPessoa(tabela); //vai retornar a pessoa montada
            }
       } catch (SQLException e){
        e.printStackTrace();
       } finally { //encerrando esta tabela e o statement
        fechar(statement, tabela);
       }
       return null;
    }

    @Override
    public synchronized void atualizar(int indice, Pessoa pessoa){ //comando para atualizar 
        String matriculaAlvo = matriculaIndice(indice); //recebe a matricula pelo indice
        if(matriculaAlvo == null){ //se não tiver não passa
            return;
        }
        //comando sql que atualiza tudo, onde a matricula é igual a passada
        String sql = "UPDATE pessoa SET matricula = ?, nome = ?, email = ?, senha = ?, cargo = ?, turma = ?, setor = ? WHERE matricula = ?";
        PreparedStatement statement = null; //cria o statement

        try{
            statement = connection.prepareStatement(sql);//o statement recebe pelo metodo prepareStatement do connection a string sql
            statement.setString(1, pessoa.getMatricula()); // troca o ? 
            statement.setString(2, pessoa.getNome()); // troca o ? 
            statement.setString(3, pessoa.getEmail()); // troca o ?
            statement.setString(4, pessoa.getSenha()); // troca o ? 
            statement.setString(5, pessoa.getCargo()); // troca o ? 
            statement.setString(6, pessoa.getTurma()); // troca o ? 
            statement.setString(7, pessoa.getSetor()); // troca o ? 
            statement.setString(8, matriculaAlvo); // troca o ? pela matricula procurada
            statement.executeUpdate(); // executa o comando
        } catch (SQLException e){
            e.printStackTrace();
        } finally { //encerrando esta tabela e o statement
            fechar(statement, null);
        }
    } 
    
    @Override
    public synchronized void remover(int indice){//comando para deletar
        String matriculaAlvo = matriculaIndice(indice); //recebe a matricula pelo indice
        if(matriculaAlvo == null){ //se não tiver não passa
            return;
        }
        //comando sql que deleta tudo, onde a matricula é igual a passada
        String sql = "DELETE FROM pessoa  WHERE matricula = ?";
        PreparedStatement statement = null; //cria o statement

        try{
            statement = connection.prepareStatement(sql); //o statement recebe pelo metodo prepareStatement do connection a string sql
            statement.setString(1, matriculaAlvo); // troca o ? pela matricula procurada
            statement.executeUpdate(); // executa o comando
        } catch (SQLException e){
            e.printStackTrace();
        } finally { //encerrando esta tabela e o statement
            fechar(statement, null);
        }
    } 

    @Override 
    public synchronized void salvar(){ //comando para salvar
        try{
            connection.commit(); //salvar todas as alterações ja que alteração automaticas estão desativadas
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class PessoaDAOCSV implements PessoaDAO{
    private static PessoaDAOCSV instanciaUnica; //instancia unica (singlaton)
    private String caminho; //arquivo que vai ser usado
    private ArrayList<Pessoa> pessoas; //lista onde vai salvar as informações 

    public PessoaDAOCSV(){ // Construtor 
        caminho="tabela.csv"; //define o endereço do arquivo 
        pessoas = carregar(); //o array vai ser carregado pelo metodo
    }

    public static PessoaDAOCSV instanciar(){ //singlaton
        if(instanciaUnica == null){ //se instanciaUnica for igual a null
            instanciaUnica = new PessoaDAOCSV(); //vai instanciar outra 
        }
        return instanciaUnica; //retorna essa instancia
    }

    private ArrayList<Pessoa> carregar(){ //metodo para carregar o arrayList
        ArrayList<Pessoa> lista = new ArrayList<Pessoa>(); //ArrayList temporario sendo criado
        BufferedReader br = null; //cria a variavel para ler o arquivo

        try{
            br = new BufferedReader(new InputStreamReader(new FileInputStream(caminho))); //recebe o arquivo
        
            String linha; //variavel para linha 

            br.readLine(); //ler uma linha (cabeçalho)

            while((linha = br.readLine()) != null ){ //enquanto a linha não for null(não chegou a fim)
                String[] campo = linha.split(";", -1); //vai separar a linha usando de delimitador o ;, em um array de string de nome campo 
                if(campo.length >= 7){ //se o campo passou(ou igualou) das 7 possiveis variaveis
                    lista.add(new Pessoa(campo[0], campo[1], campo[2], campo[3], campo[4], campo[5], campo[6])); //vai adicionar a listan temporaria, uma pessoa, esses valores
                }
            }
            br.close();
        }catch(Exception e){
            e.printStackTrace();
        } finally { //fecha a leitura, memory leak
            fechar(br);
        }
        return lista;
    }

    private void fechar(Closeable arquivo){ //recebe de parametro o arquivo
        try{ 
            if(arquivo != null){  //se o arquivo não estiver vazio
                arquivo.close(); //vai fechar ele
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override 
    public synchronized Pessoa buscarMatricula(String matricula){ //buscar matricula que retorna uma pessoa, passando o parametro matricula
        for(Pessoa p : pessoas){ //para cada pessoa no arrayList de pessoas
            if(p.getMatricula().equals(matricula)){ //vai conferir se a pessoa atual tem a matricula igual a matricula sendo procurada
                return p; //se sim, retorna essa pessoa
            }
        }
        return null; //caso saiu do for sem passar pelo if, vai encerrar passando null
    }

    @Override 
    public synchronized ArrayList<Pessoa> listar(){ //listar
        return new ArrayList<Pessoa>(pessoas); //retornar um novo arrayList de pessoas
    }

    @Override 
    public synchronized void remover(int indice){ //remover, recebe o indice
        pessoas.remove(indice); //vai remover a pessoa no indice selecionado da lista 
    }

    @Override 
    public synchronized void atualizar(int indice, Pessoa pessoa){ //atualizar, recebe o indice, e uma pessoa
        if(indice >= 0 && indice < pessoas.size()){ //confere se o indice é valido
            pessoas.set(indice, pessoa); //se for: vai "substituir" a pessoa no indice por outra 
        }
    }

    @Override
    public synchronized void salvar(){
        BufferedWriter bw = null;
        try{
            bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(caminho)));

            bw.write("matricula;nome;email;senha;cargo;turma;setor");
            bw.newLine();

            for(Pessoa p : pessoas){
                    bw.write(p.getMatricula() + ";" + p.getNome() + ";" + p.getEmail() + ";" + p.getSenha() + ";" + p.getCargo() + ";" + p.getTurma() + ";" + p.getSetor());
                bw.newLine();
            }
            bw.close(); //fecha o writter
        }catch(Exception e){
            e.printStackTrace();
        } finally{
            fechar(bw); //fecha o arquivo 
        }
    }
}
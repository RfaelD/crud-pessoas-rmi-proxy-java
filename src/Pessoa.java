import java.io.Serializable;

public class Pessoa implements Serializable { //classe pessoa, é o padrão do objeto que vai ser usado no banco de dados
    //possui os atributos privados proprios
    private String matricula;
    private String nome;
    private String email;
    private String senha;
    private String cargo;
    private String turma;
    private String setor;
    
    public Pessoa(String matricula, String nome, String email, String senha, String cargo, String turma, String setor) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.turma = turma;
        this.cargo = cargo;
        this.setor = setor;
    }
    // possui os getters/setters para os atributos
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() {  return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo;  }

    public String getTurma() { return turma; }
    public void setTurma(String turma) {  this.turma = turma; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
    
}
    import java.awt.FlowLayout;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.rmi.RemoteException;
    import java.util.ArrayList;
    
    import javax.swing.JButton;
    import javax.swing.JFrame;
    import javax.swing.JLabel;
    import javax.swing.JOptionPane;
    import javax.swing.JTextField;
    
    public class TabelaGUI extends JFrame { //Tabela GUI, ela que vai construir a interface gráfica 
    
        private ServicoPessoa servico; //variavel servico para usar os metodos 
        private String matriculaLogin; 
        private String senhaLogin; 
    
        private ArrayList<Pessoa> dados = new ArrayList<Pessoa>(); //ArrayList dados que sera usado pela gui
        private int index = 0; //defini o index como 0
    
        //Todos os JTextFields, para os campos que podem ser escritos 
        private JTextField matriculaField;
        private JTextField nomeField;
        private JTextField emailField;
        private JTextField senhaField;
        private JTextField cargoField;
        private JTextField turmaField;
        private JTextField setorField;
    
        public TabelaGUI(ServicoPessoa servico) { //construtor para a janela, vai receber o servico do cliente
            this.servico = servico; 

            setTitle("Tabela");
            setSize(600, 400);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            setLayout(new FlowLayout(FlowLayout.LEFT));
            //Fields e Labels para todos os parametros que podem ser passados
            add(new JLabel("Matricula:"));
            matriculaField = new JTextField(50);
            add(matriculaField);

            add(new JLabel("Nome:"));
            nomeField = new JTextField(50);
            add(nomeField);

            add(new JLabel("Email:"));
            emailField = new JTextField(50);
            add(emailField);

            add(new JLabel("Senha:"));
            senhaField = new JTextField(50);
            add(senhaField);

            add(new JLabel("Cargo:"));
            cargoField = new JTextField(50);
            add(cargoField);

            add(new JLabel("Turma:"));
            turmaField = new JTextField(50);
            add(turmaField);

            add(new JLabel("Setor:"));
            setorField = new JTextField(50);
            add(setorField);
                
            //botão para o anterior 
            JButton prevButton = new JButton("Anterior");
            prevButton.addActionListener(new ActionListener() { //vai add a ação 
                @Override
                public void actionPerformed(ActionEvent e) {
                    mostrarAnterior(); //chama o metodo mostrarAnterior 
                }
            });
            add(prevButton);
            
            //botão para o proximo  
            JButton nextButton = new JButton("Proximo");
            nextButton.addActionListener(new ActionListener() {  //vai add a ação 
                @Override
                public void actionPerformed(ActionEvent e) {
                    mostrarProximo();  //chama o metodo mostraProximo 
                }
            });
            add(nextButton);
            
            //botão para atualizar  
            JButton updateButton = new JButton("Atualizar");
            updateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    atualizarDado();  //chama o metodo atualizarDado 
                }
            });
            add(updateButton);
            
            //botão para deletar
            JButton deleteButton = new JButton("Deletar");
            deleteButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    deletarDado();  //chama o metodo deletadoDado 
                }
            });
            add(deleteButton);
            
            //botão para salvar
            JButton saveButton = new JButton("Salvar");
            saveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    salvarDados(); //chama o metodo salvarDados
                }
            });
            add(saveButton);

            mostrarDado();
        }
        //metodo autenticar
        public boolean autenticar(){ 
            for(int tentativa = 0; tentativa < 3; tentativa++){ //número de tentativas maximas é 3 

                String m = JOptionPane.showInputDialog(null, "Matricula:", "Login", JOptionPane.QUESTION_MESSAGE); //option para escrever matricula
                if(m == null){  //se tiver vazio
                    return false; //retorna falso 
                }
                String s = JOptionPane.showInputDialog(null, "Senha:", "Login", JOptionPane.QUESTION_MESSAGE); //option para escrever senha
                if(s == null){ //se tiver vazio
                    return false; //retorna falso 
                }

                try{
                    dados = servico.listar(m, s); //dados vai receber o arraylist entregue pelo listar do metodo do servico 
                    matriculaLogin = m; //matricula login vai receber o parametro m passando 
                    senhaLogin = s; //senha login vai receber o parametro s passando
                    index = 0; //index vai para o 0
                    mostrarDado(); //mostra os dados 
                    return true; //retorna true se deu certo 

                } catch (AcessoNegadoException e){ //se houve erro de acesso negado 
                    JOptionPane.showMessageDialog(null, "Erro de login"); //vai mostrar erro de mensagem de login
                }
                catch (RemoteException e) {
                    JOptionPane.showMessageDialog(null, "Erro de comunicação com o servidor.");
                return false; //se der erro de comunicação com o servidor 
            }
            }
            return false; //se acabou as tentativas volta falso 
        }

        private void recarregar() throws RemoteException, AcessoNegadoException{ //vai recarregar os dados
            dados = servico.listar(matriculaLogin, senhaLogin);  //lista todas as pessoas
            //ajeita o indice
            if ( index >= dados.size()){ 
                index = dados.size() -1;
            }
            if(index < 0 ){
                index = 0;
            }
        }

        private void mostrarErro(Exception e) { 
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        private void mostrarDado() { //mostrar o dado

            if (!dados.isEmpty() && index >= 0 && index < dados.size()) {//confere se o indice é valido se for 

                Pessoa p = dados.get(index); //vai pegar os dados da pessoa pelo get do indice
                //vai settar os textos dos fields com os get do objeto
                matriculaField.setText(p.getMatricula());
                nomeField.setText(p.getNome());
                emailField.setText(p.getEmail());
                senhaField.setText(p.getSenha());
                cargoField.setText(p.getCargo());
                turmaField.setText(p.getTurma());
                setorField.setText(p.getSetor());
            }
        }

        private void mostrarAnterior() { //mostrar anterior
            //vai conferir se o indice é valido
            if (index > 0) {
                index--; //se for vai reduzir um no indice
                mostrarDado(); //e mostrar o dado desse indice
            }
        }

        private void mostrarProximo() {
            //vai conferir se o indice é valido
            if (index < dados.size() - 1) {
                index++; //se for vai adicionar um no indice
                mostrarDado(); //e mostrar o dado desse indice
            }
        }

        private void atualizarDado() {

            if (!dados.isEmpty() && index >= 0 && index < dados.size()) { //confere se o indice é valido se for 

                Pessoa p = new Pessoa( //vai criar uma nova pessoa, recebendo de atributos os valores dos fields
                    matriculaField.getText(), 
                    nomeField.getText(), 
                    emailField.getText(), 
                    senhaField.getText(), 
                    cargoField.getText(), 
                    turmaField.getText(), 
                    setorField.getText());
                try{
                    servico.atualizar(matriculaLogin, senhaLogin, index, p); //vai passar ao metodo do servico, atualizar, essa pessoa nova e seu indice
                    recarregar(); //vai reiniciar os dados
                    mostrarDado(); //vai mostrar os dados
                } catch (Exception e){ //se houve um erro, o mostra
                    mostrarErro(e);
                }
            }
        }

        private void deletarDado() { //deletar o dado 

            if (!dados.isEmpty() && index >= 0 && index < dados.size()) { //se o indice estiver valido
                try{
                    servico.remover(matriculaLogin, senhaLogin, index); //vai passar ao metodo do servico, remover, pelo indice 
                    if(index > 0){ //se o indice for mais que 1
                        index--; //vai reduzir um
                    }
                    recarregar(); //vai recarregar a lista
                    mostrarDado(); //mostrar os dados 
                } catch (Exception e){ //se houve um erro, o mostra
                    mostrarErro(e);
                }
            }
        }

        private void salvarDados() {

            try {
                servico.salvar(matriculaLogin, senhaLogin);  //vai passar ao metodo do servico, salvar
            } catch (Exception e) { //se houve um erro, o mostra
                mostrarErro(e);
            }
        }
    }
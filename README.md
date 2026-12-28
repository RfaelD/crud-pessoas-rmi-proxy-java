# Cadastro de pessoas com Java RMI e Proxy

Sistema cliente-servidor em Java para consultar, atualizar e remover pessoas. O cliente tem uma janela em Swing e conversa com o servidor por RMI. Os dados ficam no MySQL ou, se o banco não estiver disponível, em um arquivo CSV.

Projeto acadêmico do curso técnico em Informática da UFCI-MG (antigo CEFET-MG), campus Contagem.

## Funcionalidades

- Login por matrícula e senha, com até 3 tentativas
- Navegar pelos registros
- Atualizar, remover e salvar (somente o cargo Coordenador)
- Troca automática para CSV quando o MySQL não responde no primeiro acesso

## Padrões de projeto

| Padrão | Classe | Para que serve |
|---|---|---|
| Proxy de proteção | `ProxyServicoPessoa` | Confere o login e o cargo antes de chamar o serviço |
| Proxy remoto | `ProxyServicoRemoto` | Cuida da conexão RMI no cliente e tenta de novo uma vez se ela cair |
| Proxy virtual | `ProxyVirtualPessoaDAO` | Só conecta ao banco ou lê o CSV no primeiro uso |
| DAO | `PessoaDAO` | Separa o acesso aos dados do resto do sistema |
| Singleton | `PessoaDaoBD`, `PessoaDAOCSV` | Mantém uma única instância de cada acesso aos dados |

## Caminho de uma chamada

```
TabelaGUI -> ProxyServicoRemoto -> (RMI) -> ProxyServicoPessoa -> ServicoPessoaReal -> ProxyVirtualPessoaDAO -> MySQL ou CSV
```

## Como rodar com CSV

Você precisa do JDK instalado. Na pasta do projeto:

```
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Servidor
```

Deixe o servidor aberto e, em outro terminal na mesma pasta:

```
java -cp bin Cliente
```

Login de teste: matrícula `001`, senha `123`.

## Como rodar com MySQL

1. Importe `database/criar_tabela.sql`.
2. Baixe o MySQL Connector/J e coloque o `.jar` na pasta `lib`.
3. Confira o usuário e a senha do banco em `src/PessoaDaoBD.java`.
4. Compile como acima e inicie o servidor com o driver:

```
java -cp "bin;lib/*" Servidor     (Windows)
java -cp "bin:lib/*" Servidor     (Linux e Mac)
```

O servidor mostra no terminal se está usando o banco ou o CSV.

## Limitações

- Ainda não tem a opção de cadastrar novas pessoas
- As senhas são guardadas sem criptografia, porque o projeto é só para estudo. Não use dados reais.

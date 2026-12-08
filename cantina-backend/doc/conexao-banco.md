# Conexão com o banco da cantina

**Aluno(a):** Felipe Walker. **Turma:** TDS - UC9.

## 1. O que é JDBC e para que serve?

JDBC é a sigla para _Java Database Connectivity_. Ela é uma API do próprio Java, ou seja, um conjunto de tipos e métodos já prontos (do pacote `java.sql`) que usamos no código para acessar bancos de dados.

Essa API ajuda a aplicação Java a abrir a conexão e se comunicar com o banco de dados de forma padronizada. Mais para frente, vamos usar essa conexão para enviar comandos SQL e guardar informações importantes, como produtos e pedidos da cantina, para que os dados continuem salvos mesmo depois que o programa for fechado.

## 2. Quem participa da conexão?

| Parte          | Exemplo no projeto                                                         | Responsabilidade                                                                                                                                       |
| :------------- | :------------------------------------------------------------------------- | :----------------------------------------------------------------------------------------------------------------------------------------------------- |
| Aplicação Java | `CantinaApp.java` (no pacote `br.com.senac`)                               | É a classe que executamos. Ela lê a URL em `ConfiguracaoBanco`, solicita a conexão, consulta as informações no console e fecha a conexão ao finalizar. |
| API JDBC       | Tipos do pacote `java.sql` (`DriverManager`, `Connection`, `SQLException`) | Define os tipos e as operações padrão do Java para trabalhar com bancos de dados.                                                                      |
| Driver SQLite  | Biblioteca `sqlite-jdbc` (versão `3.53.2.1`, declarada no `pom.xml`)       | Fornece a implementação específica que permite à API JDBC acessar o SQLite, já que cada banco tem um jeito próprio de funcionar.                       |
| Banco de dados | Arquivo `dados/cantina.db`                                                 | É o destino no computador onde o SQLite armazena o banco da cantina.                                                                                   |

Para iniciar a comunicação, a `CantinaApp` lê a URL guardada na classe `ConfiguracaoBanco` e chama `DriverManager.getConnection(...)` passando essa URL. O `DriverManager` procura um driver disponível no projeto que atenda ao tipo de banco informado. Quando encontra o driver do SQLite, esse driver abre o acesso ao arquivo e devolve um objeto que usamos como `Connection`. `Connection` é uma interface do Java que representa esse acesso aberto ao banco de dados, e a variável `conexao` guarda esse objeto para consultarmos suas informações antes de fechá-lo.

## 3. Como interpretar a URL?

```
jdbc:sqlite:dados/cantina.db
```

- `jdbc:` indica que esse texto segue o formato de URL de conexão JDBC.
- `sqlite:` identifica que o banco de dados acessado é o SQLite, ajudando o `DriverManager` a escolher o driver certo.
- `dados/cantina.db` indica o caminho do arquivo do banco que o programa vai abrir (ou criar, se ainda não existir).

Esse caminho é **relativo** e parte da pasta de trabalho onde o programa é executado. Como abrimos o projeto pela pasta raiz (`cantina-backend`), o Java procura a pasta `dados` dentro dessa raiz e o arquivo `cantina.db` dentro dela.

## 4. O que aconteceu ao executar o projeto?

- Classe que iniciou o programa: `br.com.senac.CantinaApp`
- Pasta de execução mostrada no console: `[COLE AQUI A PASTA MOSTRADA NO CONSOLE, ex: C:\Users\FELIPEGUSTAVOWALKER\...\cantina-backend]`
- Produto do banco: `SQLite`
- URL exibida: `jdbc:sqlite:dados/cantina.db`
- Caminho completo do arquivo localizado: `[COLE AQUI O CAMINHO COMPLETO, ex: C:\Users\FELIPEGUSTAVOWALKER\...\cantina-backend\dados\cantina.db]`

Saída real do console:

```text
Pasta de execução: [COLE AQUI A PASTA MOSTRADA NO SEU CONSOLE]
Conexão aberta: true
Banco: SQLite
URL: jdbc:sqlite:dados/cantina.db
```

Responda:

1. **Qual chamada abriu a conexão?**  
   A chamada `DriverManager.getConnection(ConfiguracaoBanco.URL)`.

2. **Para que serve a variável `conexao`?**  
   Ela recebe e guarda o objeto devolvido na abertura da conexão. Esse objeto representa o acesso ao banco de dados (ele não é uma tabela nem uma lista de produtos) e serve para conferirmos o estado e as informações da conexão agora, e para enviar comandos SQL nas próximas aulas.

3. **O que fecha a conexão ao terminar o bloco?**  
   A estrutura `try-with-resources`, quando declaramos a conexão dentro dos parênteses do `try (Connection conexao = ...)`. Ao sair do bloco `try`, o próprio Java fecha a conexão automaticamente.

4. **Qual é a diferença entre preparar uma URL, abrir a conexão e criar tabelas?**  
   Preparar a URL é apenas guardar um texto com o tipo de banco e o caminho do destino, sem acessar o banco de fato (como na aula 1). Abrir a conexão é chamar o `getConnection` para tentar estabelecer o acesso ao banco, o que no SQLite também pode criar o arquivo vazio se ele não existir e a pasta existir. Já criar tabelas é uma etapa diferente e posterior, onde enviamos comandos SQL para criar a estrutura em que os dados da cantina serão salvos.

## 5. SQLite e PostgreSQL

```
SQLite:     jdbc:sqlite:dados/cantina.db
PostgreSQL: jdbc:postgresql://localhost:5432/cantina
```

1. **Qual URL aponta para um arquivo? Onde ele fica nesta atividade?**  
   A URL do SQLite (`jdbc:sqlite:dados/cantina.db`). Nesta atividade, o arquivo `cantina.db` fica dentro da pasta `dados`, na raiz do projeto `cantina-backend`.

2. **Na URL PostgreSQL, quais são o servidor, a porta e o nome do banco?**
   - Servidor: `localhost` (máquina local)
   - Porta: `5432`
   - Nome do banco: `cantina`

3. **O servidor PostgreSQL precisa estar em outro computador?**  
   Não. O servidor é um processo que recebe os pedidos da aplicação, então ele pode rodar tanto no mesmo computador (`localhost`) quanto em outro computador na rede.

4. **Além da URL, o que precisaríamos preparar para conectar ao PostgreSQL?**  
   Precisaríamos adicionar o driver JDBC do PostgreSQL no `pom.xml`, ter o servidor PostgreSQL instalado e em execução, ter o banco de dados `cantina` criado no servidor e informar os dados de acesso (usuário e senha).

As execuções A, B e final foram registradas em `doc/evidencias-aula-02.md`.

## 6. Dúvidas e dificuldades

No início precisei prestar atenção para diferenciar bem o papel da API JDBC do papel do driver SQLite, e também para lembrar que abrir a conexão e criar o arquivo `cantina.db` ainda não cria as tabelas da cantina. Também verifiquei o pacote correto da `CantinaApp` (`br.com.senac`) e a pasta de execução no console para garantir que o caminho relativo funcionasse. Não houve erros pendentes na execução final.

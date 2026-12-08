# Evidências da Aula 02 — Destinos da conexão

**Aluno(a):** Felipe Walker. **Turma:** TDS - UC9.

## Exercício 3 — Testar dois arquivos SQLite

| Etapa | URL usada                              | Pasta de execução                 | Caminho completo do arquivo localizado           |
| :---- | :------------------------------------- | :-------------------------------- | :----------------------------------------------- |
| A     | `jdbc:sqlite:dados/teste-a/cantina.db` | `[COLE AQUI A PASTA DE EXECUÇÃO]` | `[COLE AQUI O CAMINHO]\dados\teste-a\cantina.db` |
| B     | `jdbc:sqlite:dados/teste-b/cantina.db` | `[COLE AQUI A PASTA DE EXECUÇÃO]` | `[COLE AQUI O CAMINHO]\dados\teste-b\cantina.db` |
| Final | `jdbc:sqlite:dados/cantina.db`         | `[COLE AQUI A PASTA DE EXECUÇÃO]` | `[COLE AQUI O CAMINHO]\dados\cantina.db`         |

### Respostas

1. **Os arquivos de A e B representam o mesmo banco? Justifique pelo caminho.**  
   Não. Apesar de os dois arquivos terem o mesmo nome (`cantina.db`), eles estão em caminhos diferentes (`dados/teste-a/cantina.db` e `dados/teste-b/cantina.db`). Como no SQLite cada arquivo é um banco independente, eles representam dois bancos separados.

2. **Se a pasta de execução mudar, o que pode acontecer com um caminho relativo?**  
   Como o caminho relativo começa a partir da pasta de execução, se essa pasta mudar o programa vai procurar a pasta `dados` nesse novo local. Isso pode fazer a aplicação abrir ou criar outro arquivo de banco no lugar errado, ou então gerar erro caso a pasta `dados` não exista lá.

3. **Ter conectado significa que as tabelas da cantina já existem? Explique.**  
   Não. Conectar significa apenas que o programa conseguiu abrir o acesso ao arquivo do banco de dados. Quando o arquivo é novo, ele até pode ser criado vazio (com 0 bytes). As tabelas da cantina só vão existir depois que enviarmos comandos SQL para criá-las.

_(Após os testes A e B, a constante `URL` em `ConfiguracaoBanco.java` foi restaurada para `jdbc:sqlite:dados/cantina.db`, salva e executada novamente com sucesso pelo Run Java.)_

---

## Exercício 4 (Extra opcional) — Investigar uma falha de caminho

> _(Se você não fez o exercício extra, pode apagar esta seção antes de entregar.)_

- **URL testada:** `jdbc:sqlite:dados/teste-pasta-ausente/cantina.db`
- **Conferência:** A pasta `dados/teste-pasta-ausente` não existia no projeto no momento do teste.

**Mensagem completa exibida no console:**

```text
Falha JDBC: [COLE AQUI A MENSAGEM COMPLETA EXIBIDA NO SEU CONSOLE]
```

**Explicação:**  
O SQLite consegue criar automaticamente o arquivo do banco (`cantina.db`) quando ele ainda não existe, desde que a pasta de destino já exista e tenha permissão de escrita. Porém, o SQLite não cria pastas ausentes por conta própria. Como a pasta `dados/teste-pasta-ausente` não existia, o sistema não encontrou o caminho para criar o arquivo e a conexão falhou, caindo no bloco `catch (SQLException e)`.

**Restauração:**  
Depois do teste, a URL em `ConfiguracaoBanco.java` foi restaurada para `jdbc:sqlite:dados/cantina.db`, o arquivo foi salvo e a `CantinaApp` foi executada novamente pelo Run Java, voltando a conectar normalmente.

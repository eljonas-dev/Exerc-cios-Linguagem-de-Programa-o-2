# Cadastro de Aluno - Academia

Projeto Java Swing com persistência no SQL Server, conforme o trabalho prático.

## Requisitos
- JDK 17 ou superior
- VS Code com Extension Pack for Java
- Maven
- SQL Server (com TCP/IP habilitado e acesso pela porta 1433)

## 1. Banco de dados
Execute `sql/criar_banco.sql` no SQL Server Management Studio.

## 2. Configurar conexão
Abra `src/main/java/Main.java` e ajuste:
- `URL`: servidor/instância, porta e nome do banco
- `USUARIO`: usuário do SQL Server
- `SENHA`: senha desse usuário

O exemplo usa autenticação SQL Server (`sa`). Não use `SUA_SENHA` literalmente.

## 3. Executar no VS Code
Abra a pasta do projeto no VS Code. Aguarde o Maven baixar a dependência JDBC.
Abra `src/main/java/Main.java` e clique em **Run** acima do método `main`.

Também é possível executar pelo terminal na raiz do projeto:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=Main
```
Para o segundo comando, se desejar, adicione o plugin exec-maven-plugin ao pom.xml. A forma mais simples é executar pelo botão Run do VS Code.

## Observações
- O botão Incluir grava os dados na tabela `Aluno`.
- O botão Apresenta Dados monta um JSON com os valores que estão nos campos da tela e o mostra em um `JOptionPane`.
- O botão Limpar esvazia os campos.
- O botão Sair encerra a aplicação.
- Conforme o enunciado, não foram adicionadas validações de negócio. Os campos numéricos precisam estar em formatos que possam ser convertidos para `int` e `float`.

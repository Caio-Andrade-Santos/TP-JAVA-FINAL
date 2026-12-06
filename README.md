Banco de Dados – SQL Server

O projeto utiliza o Microsoft SQL Server para armazenar os dados dos alunos cadastrados.

A conexão é realizada por meio do JDBC, utilizando autenticação do Windows (Windows Authentication).

Configurações da conexão:

Servidor: 127.0.0.1

Porta: 1433

Banco de dados: TP-FINAL

Autenticação: Windows Authentication

A tabela Aluno armazena as seguintes informações:

id: identificador do aluno (gerado automaticamente).

nome: nome do aluno.

idade: idade do aluno.

peso: peso do aluno.

altura: altura do aluno.

objetivo: objetivo do aluno.

Para executar o projeto em outro computador, é necessário ter o SQL Server instalado, configurar a conexão local e executar o script de criação da tabela.

Observação: os dados ficam armazenados localmente em cada instância do SQL Server, não sendo compartilhados automaticamente entre os computadores.

CREATE TABLE Aluno (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    peso FLOAT NOT NULL,
    altura FLOAT NOT NULL,
    objetivo VARCHAR(150) NOT NULL
);

CREATE DATABASE AcademiaDB;
GO

USE AcademiaDB;
GO

CREATE TABLE Aluno (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100),
    idade INT,
    peso FLOAT,
    altura FLOAT,
    objetivo VARCHAR(150)
);
GO

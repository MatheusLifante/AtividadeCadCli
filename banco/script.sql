CREATE DATABASE IF NOT EXISTS cadastro_java;
USE cadastro_java;

CREATE TABLE IF NOT EXISTS CadCli (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    nome_pai VARCHAR(100),
    nome_mae VARCHAR(100) NOT NULL,
    sobrenome VARCHAR(100) NOT NULL,
    endereco VARCHAR(100) NOT NULL,
    cep CHAR(100) NOT NULL,
    cpf CHAR(100) NOT NULL,
    data_nasc CHAR(100) NOT NULL,
);
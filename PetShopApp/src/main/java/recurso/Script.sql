DROP DATABASE IF EXISTS petshop;
CREATE DATABASE petshop;
USE petshop;

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    tipo ENUM('FUNCIONARIO', 'CLIENTE') NOT NULL
);

CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    id_usuario INT UNIQUE,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE funcionario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    id_usuario INT UNIQUE,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE tipo_pet (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL
);

CREATE TABLE raca (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    id_tipo INT NOT NULL,
    FOREIGN KEY (id_tipo) REFERENCES tipo_pet(id)
);

CREATE TABLE pet (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    id_tipo INT NOT NULL,
    id_raca INT NOT NULL,
    id_cliente INT NOT NULL,
    FOREIGN KEY (id_tipo) REFERENCES tipo_pet(id),
    FOREIGN KEY (id_raca) REFERENCES raca(id),
    FOREIGN KEY (id_cliente) REFERENCES cliente(id)
);

CREATE TABLE servico (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    descricao VARCHAR(100) NOT NULL,
    valor DECIMAL(10,2) NOT NULL CHECK (valor > 0)
);

CREATE TABLE agendamento (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data DATETIME NOT NULL,
    status ENUM('Pendente', 'Confirmado', 'Cancelado', 'Concluido') NOT NULL DEFAULT 'Pendente',
    id_pet INT NOT NULL,
    id_servico INT NOT NULL,
    id_funcionario INT,
    FOREIGN KEY (id_pet) REFERENCES pet(id),
    FOREIGN KEY (id_servico) REFERENCES servico(id),
    FOREIGN KEY (id_funcionario) REFERENCES funcionario(id)
);

INSERT INTO tipo_pet (nome) VALUES
('Cachorro'),
('Gato');

INSERT INTO raca (nome, id_tipo) VALUES
('Poodle', 1),
('Labrador', 1),
('Bulldog', 1),
('Pastor Alemão', 1),
('Siamês', 2),
('Persa', 2),
('Maine Coon', 2);

INSERT INTO servico (nome, descricao, valor) VALUES
('Banho', 'Banho completo com shampoo e secagem', 30.00),
('Tosa', 'Tosa higiênica completa', 50.00),
('Consulta', 'Avaliação básica de saúde do pet', 70.00),
('Vacinação', 'Aplicação de vacinas essenciais', 90.00);

INSERT INTO usuario (login, senha, tipo) VALUES
('func1', '123', 'FUNCIONARIO'),
('func2', '123', 'FUNCIONARIO'),
('func3', '123', 'FUNCIONARIO');

INSERT INTO funcionario (nome, id_usuario) VALUES
('João Silva', 1),
('Maria Souza', 2),
('Carlos Lima', 3);
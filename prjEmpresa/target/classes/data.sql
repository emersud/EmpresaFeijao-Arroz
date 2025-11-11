use db_rh_empresa_2025;
-- =========================================
-- DEPARTAMENTOS
-- =========================================
INSERT INTO tb_departamento (depnome) VALUES
('Recursos Humanos'),
('Financeiro'),
('Tecnologia da Informação'),
('Marketing'),
('Vendas'),
('Logística'),
('Produção'),
('Pesquisa e Desenvolvimento'),
('Suporte Técnico'),
('Jurídico');

-- =========================================
-- FUNCIONÁRIOS
-- Cada um vinculado a um departamento (1 a 10)
-- =========================================
INSERT INTO tb_funcionario (funnome, funnascimento, salario, departamento_depcogigo) VALUES
('Ana Souza', '1990-01-15', 4200.00, 1),
('Bruno Lima', '1988-06-20', 3800.00, 1),
('Carlos Mendes', '1995-09-10', 5000.00, 2),
('Daniela Ribeiro', '1992-12-05', 4700.00, 2),
('Eduardo Silva', '1993-07-07', 5200.00, 3),
('Fernanda Costa', '1994-11-23', 4100.00, 3),
('Gabriel Santos', '1996-04-17', 6000.00, 4),
('Helena Oliveira', '1989-03-30', 4500.00, 4),
('Igor Almeida', '1991-10-25', 4800.00, 5),
('Joana Ferreira', '1997-02-12', 4300.00, 5),
('Kleber Rocha', '1985-09-09', 5500.00, 6),
('Larissa Matos', '1998-07-18', 3900.00, 6),
('Marcos Paulo', '1992-05-05', 6200.00, 7),
('Natália Souza', '1990-08-28', 4900.00, 7),
('Otávio Moreira', '1993-03-14', 5300.00, 8),
('Patrícia Gomes', '1991-06-21', 4700.00, 8),
('Ricardo Lopes', '1989-11-11', 5800.00, 9),
('Sabrina Duarte', '1994-12-02', 4600.00, 9),
('Thiago Nunes', '1995-10-30', 4400.00, 10),
('Viviane Castro', '1997-01-25', 4200.00, 10);

-- =========================================
-- DEPENDENTES
-- Vinculados aos 10 primeiros funcionários
-- =========================================
INSERT INTO tb_dependente (depenome, depenascimento, funcionario_funcodigo) VALUES
('Pedro Souza', '2010-04-15', 1),
('Maria Souza', '2010-04-15', 1),
('Mariana Lima', '2012-07-20', 2),
('Julia Mendes', '2010-06-05', 3),
('Lucas Mendes', '2015-09-05', 3),
('Beatriz Ribeiro', '2014-11-11', 4),
('João Silva', '2017-02-03', 5),
('Camila Costa', '2013-08-30', 6),
('André Santos', '2016-01-19', 7),
('Isabela Oliveira', '2018-05-27', 8),
('Felipe Almeida', '2011-03-09', 9),
('Sofia Ferreira', '2019-06-22', 10);

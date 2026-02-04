-- =========================
-- TABELA FABRICANTE
-- =========================
CREATE TABLE fabricante (
                            id BIGINT PRIMARY KEY AUTO_INCREMENT,
                            nome VARCHAR(255) NOT NULL,
                            pais_origem VARCHAR(255) NOT NULL
);

-- =========================
-- TABELA VEICULO
-- =========================
CREATE TABLE veiculo (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         modelo VARCHAR(255) NOT NULL,
                         ano INT NOT NULL,
                         preco DOUBLE NOT NULL
);
CREATE TABLE fabricante_veiculo (
                                    fabricante_id BIGINT NOT NULL,
                                    veiculo_id BIGINT NOT NULL,
                                    PRIMARY KEY (fabricante_id, veiculo_id),
                                    FOREIGN KEY (fabricante_id) REFERENCES fabricante(id),
                                    FOREIGN KEY (veiculo_id) REFERENCES veiculo(id)
);


-- =========================
-- DADOS INICIAIS (OPCIONAL)
-- =========================
INSERT INTO fabricante (nome, pais_origem) VALUES
                                               ('Toyota', 'Japão'),
                                               ('Volkswagen', 'Alemanha'),
                                               ('Ford', 'Estados Unidos');

INSERT INTO veiculo (modelo, ano, preco) VALUES
                                             ('Corolla', 2022, 120000.00),
                                             ('Golf', 2021, 135000.00),
                                             ('Mustang', 2020, 300000.00);


INSERT INTO fabricante_veiculo (fabricante_id, veiculo_id)
VALUES (1, 1);

INSERT INTO fabricante_veiculo (fabricante_id, veiculo_id)
VALUES (1, 2);


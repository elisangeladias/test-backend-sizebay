-- apagar tabelas antigas se existirem
DROP TABLE IF EXISTS transacoes;
DROP TABLE IF EXISTS clientes;

-- criar tabelas
CREATE TABLE clientes (
                          id SERIAL PRIMARY KEY,
                          limite INTEGER NOT NULL,
                          saldo INTEGER NOT NULL
);

CREATE TABLE transacoes (
                            id SERIAL PRIMARY KEY,
                            cliente_id INTEGER NOT NULL,
                            valor INTEGER NOT NULL,
                            tipo CHAR(1) NOT NULL,
                            descricao VARCHAR(10),
                            realizada_em TIMESTAMP NOT NULL,
                            FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);

-- inserir 5 clientes
INSERT INTO clientes (id, limite, saldo) VALUES
                                             (1, 100000, 0),
                                             (2, 80000, 0),
                                             (3, 1000000, 0),
                                             (4, 10000000, 0),
                                             (5, 500000, 0);

-- inserir 20 transações aleatórias para o cliente 1
INSERT INTO transacoes (cliente_id, valor, tipo, descricao, realizada_em)
SELECT
    1,
    (random() * 500)::int + 1,
    CASE WHEN random() > 0.5 THEN 'c' ELSE 'd' END,
    'mock',
    NOW() - (random() * interval '10 days')
FROM generate_series(1, 20);

CREATE TABLE app_order (
    order_id VARCHAR(50) PRIMARY KEY,
    user_id VARCHAR(50),
    amount DOUBLE
);

INSERT INTO app_order (order_id, user_id, amount) VALUES ('O1','1', 100.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O2','1', 250.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O3','2', 300.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O4','3', 150.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O5','3', 75.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O6','4', 500.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O7','5', 120.0);
INSERT INTO app_order (order_id, user_id, amount) VALUES ('O8','6', 200.0);

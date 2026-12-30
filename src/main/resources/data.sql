INSERT INTO items (name, votes)
SELECT 'Cappuccino', 0
WHERE NOT EXISTS (SELECT 1 FROM items WHERE name = 'Cappuccino');

INSERT INTO items (name, votes)
SELECT 'Espresso', 0
WHERE NOT EXISTS (SELECT 1 FROM items WHERE name = 'Espresso');

INSERT INTO items (name, votes)
SELECT 'Latte', 0
WHERE NOT EXISTS (SELECT 1 FROM items WHERE name = 'Latte');

INSERT INTO items (name, votes)
SELECT 'Mocha', 0
WHERE NOT EXISTS (SELECT 1 FROM items WHERE name = 'Mocha');

INSERT INTO items (name, votes)
SELECT 'Cold Coffee', 0
WHERE NOT EXISTS (SELECT 1 FROM items WHERE name = 'Cold Coffee');
INSERT INTO tickets(even_name, price, available_stock)
SELECT
    seed.even_name,
    seed.price,
    seed.available_stock
FROM(
    VALUES
        ('Konser nyayi ucup', 50000, 10),
        ('Kontes Balap Ucup', 21000, 20),
        ('Meet and Great Ucup', 45000, 21)
) as seed(even_name, price, available_stock)
WHERE not EXISTS(
    SELECT 1
    from tickets as existing
    WHERE existing.even_name = seed.even_name
)
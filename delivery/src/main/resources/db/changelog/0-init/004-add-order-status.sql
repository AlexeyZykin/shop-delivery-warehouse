-- 1. Создаем тип enum
CREATE TYPE order_status AS ENUM ('NEW', 'DELIVERY', 'SUCCESS', 'ERROR');

-- 2. Добавляем колонку с этим типом
ALTER TABLE delivery.orders ADD COLUMN status order_status NOT NULL DEFAULT 'SUCCESS';

-- 3. Удаляем дефолтное значение (если нужно, чтобы новые записи без указания статуса не получали SUCCESS автоматически)
ALTER TABLE delivery.orders ALTER COLUMN status DROP DEFAULT;

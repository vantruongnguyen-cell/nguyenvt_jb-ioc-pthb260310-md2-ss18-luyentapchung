
CREATE TABLE Product (
    Product_Id SERIAL PRIMARY KEY,
    Product_Name VARCHAR(100) NOT NULL UNIQUE,
    Product_Price FLOAT NOT NULL CHECK (Product_Price > 0),
    Product_Title VARCHAR(200) NOT NULL,
    Product_created DATE NOT NULL DEFAULT CURRENT_DATE,
    Product_catalog VARCHAR(100) NOT NULL,
    Product_Status BIT DEFAULT '1'
);

-- 1. Lấy tất cả sản phẩm
CREATE OR REPLACE FUNCTION get_all_products() 
RETURNS SETOF Product AS $$
BEGIN
    RETURN QUERY SELECT * FROM Product;
END; $$ LANGUAGE plpgsql;

-- 2. Thêm mới sản phẩm
CREATE OR REPLACE PROCEDURE add_product(
    p_name VARCHAR, p_price FLOAT, p_title VARCHAR, 
    p_created DATE, p_catalog VARCHAR, p_status BIT
) AS $$
BEGIN
    INSERT INTO Product(Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status)
    VALUES (p_name, p_price, p_title, p_created, p_catalog, p_status);
END; $$ LANGUAGE plpgsql;

-- 3. Cập nhật sản phẩm
CREATE OR REPLACE PROCEDURE update_product(
    p_id INT, p_name VARCHAR, p_price FLOAT, p_title VARCHAR, 
    p_catalog VARCHAR, p_status BIT
) AS $$
BEGIN
    UPDATE Product SET 
        Product_Name = p_name, Product_Price = p_price, 
        Product_Title = p_title, Product_catalog = p_catalog, 
        Product_Status = p_status
    WHERE Product_Id = p_id;
END; $$ LANGUAGE plpgsql;

-- 4. Xóa sản phẩm
CREATE OR REPLACE PROCEDURE delete_product(p_id INT) AS $$
BEGIN
    DELETE FROM Product WHERE Product_Id = p_id;
END; $$ LANGUAGE plpgsql;

-- 5. Thống kê theo danh mục
CREATE OR REPLACE FUNCTION statistics_by_catalog()
RETURNS TABLE(catalog_name VARCHAR, total_count BIGINT) AS $$
BEGIN
    RETURN QUERY SELECT Product_catalog, COUNT(*) FROM Product GROUP BY Product_catalog;
END; $$ LANGUAGE plpgsql;
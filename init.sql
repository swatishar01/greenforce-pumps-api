


USE greenforcepump;

-- Create the product table
CREATE TABLE product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(2000), -- Increased length for description
    model_number VARCHAR(100),
    performance_data_url VARCHAR(500)
);
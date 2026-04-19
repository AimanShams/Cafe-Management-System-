CREATE DATABASE IF NOT EXISTS CafeDB;
USE CafeDB;
CREATE TABLE IF NOT EXISTS MenuItems (
    ItemID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Description VARCHAR(255),
    Price DECIMAL(8,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS Customers (
    CustomerID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100),
    Phone VARCHAR(20)
);
CREATE TABLE IF NOT EXISTS Orders (
    OrderID INT AUTO_INCREMENT PRIMARY KEY,
    CustomerID INT,
    OrderDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    Status VARCHAR(20),
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);
CREATE TABLE IF NOT EXISTS OrderDetails (
    OrderDetailID INT AUTO_INCREMENT PRIMARY KEY,
    OrderID INT,
    ItemID INT,
    Quantity INT,
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID),
    FOREIGN KEY (ItemID) REFERENCES MenuItems(ItemID)
);
CREATE TABLE IF NOT EXISTS Payments (
    PaymentID INT AUTO_INCREMENT PRIMARY KEY,
    OrderID INT,
    Amount DECIMAL(8,2),
    PaymentDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PaymentMethod VARCHAR(20),
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID)
);
INSERT INTO MenuItems (Name, Price) VALUES
('Chai', 150),
('Coffee', 200),
('Water Bottle', 60),
('Coke', 80),
('Pepsi', 80),
('Zinger Burger', 300),
('Chicken Paratha', 150),
('Pasta', 300),
('Samosa', 30),
('Brownie', 250),
('Loaded Fries', 400),
('Simple Fries', 200),
('Biryani', 200);
INSERT INTO Customers (Name, Phone) VALUES
('Ali Khan', '03001234567'),
('Sara Ahmed', '03111234567'),
('Bilal Iqbal', '03211234567'),
('Fatima Noor', '03331234567'),
('Usman Tariq', '03441234567');
INSERT INTO Orders (CustomerID, Status) VALUES
(1, 'Pending'),
(2, 'Completed'),
(3, 'Pending'),
(4, 'Completed'),
(5, 'Pending');
INSERT INTO OrderDetails (OrderID, ItemID, Quantity) VALUES
(1, 2, 2),   -- Order 1: 2x Coffee
(1, 4, 1),   -- Order 1: 1x Coke

(2, 6, 1),   -- Order 2: 1x Zinger Burger
(2, 5, 2),   -- Order 2: 2x Pepsi

(3, 1, 3),   -- Order 3: 3x Chai
(3, 13, 2),  -- Order 3: 2x Biryani

(4, 11, 1),  -- Order 4: 1x Loaded Fries
(4, 10, 2),  -- Order 4: 2x Brownie

(5, 7, 1),   -- Order 5: 1x Chicken Paratha
(5, 9, 3);   -- Order 5: 3x Samosa
INSERT INTO Payments (OrderID, Amount, PaymentMethod) VALUES
(1, 480, 'Cash'),
(2, 460, 'Card'),
(3, 850, 'Cash'),
(4, 900, 'Card'),
(5, 240, 'Cash');
DESCRIBE Orders;
ALTER TABLE Orders ADD COLUMN CustomerName VARCHAR(255);
CREATE TABLE OrderItems (
    OrderItemID INT AUTO_INCREMENT PRIMARY KEY,
    OrderID INT,
    ItemID INT,
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID),
    FOREIGN KEY (ItemID) REFERENCES MenuItems(ItemID)
);



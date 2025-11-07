-- Insert Categories (using INSERT IGNORE to prevent duplicates)
INSERT IGNORE INTO categories (id, name, description) VALUES
(1, 'Beverages', 'Hot and cold beverages'),
(2, 'Snacks', 'Light snacks and appetizers'),
(3, 'Main Course', 'Main course meals'),
(4, 'Desserts', 'Sweet treats and desserts'),
(5, 'Fruits', 'Fresh fruits'),
(6, 'Breads', 'Fresh baked breads');

-- Insert Items (using INSERT IGNORE to prevent duplicates)
INSERT IGNORE INTO items (id, name, description, price, stock, category_id, type, is_available, image_url) VALUES
-- Beverages
(1, 'Coffee', 'Hot freshly brewed coffee', 150.00, 50, 1, 'ALL', true, 'https://images.unsplash.com/photo-1541167760496-1628856ab772?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTF8fGNvZmZlZXxlbnwwfHwwfHx8MA%3D%3D&auto=format&fit=crop&q=60&w=600'),
(2, 'Tea', 'Classic Indian tea', 100.00, 50, 1, 'ALL', true, 'https://images.unsplash.com/photo-1567922045116-2a00fae2ed03?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8dGVhfGVufDB8fDB8fHww&auto=format&fit=crop&q=60&w=600'),
(3, 'Orange Juice', 'Fresh orange juice', 120.00, 30, 1, 'FRUIT', true, 'https://images.unsplash.com/photo-1613478223719-2ab802602423?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8b3JhbmdlJTIwanVpY2V8ZW58MHx8MHx8fDA%3D&auto=format&fit=crop&q=60&w=600'),
(4, 'Cold Coffee', 'Chilled coffee with ice cream', 180.00, 25, 1, 'ALL', true, 'https://images.unsplash.com/photo-1461023058943-07fcbe16d735?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTR8fGNvbGQlMjBjb2ZmZWV8ZW58MHx8MHx8fDA%3D&auto=format&fit=crop&q=60&w=600'),

-- Snacks
(5, 'Samosa', 'Crispy vegetable samosa (2 pcs)', 80.00, 40, 2, 'VEGETABLE', true, 'https://images.unsplash.com/photo-1601050690597-df0568f70950?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c2Ftb3NhfGVufDB8fDB8fHww&auto=format&fit=crop&q=60&w=600'),
(6, 'Chicken Tikka', 'Grilled chicken tikka (4 pcs)', 220.00, 20, 2, 'NON_VEG', true, 'https://images.unsplash.com/photo-1603894584373-5ac82b2ae398?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTF8fGNoaWNrZW4lMjB0aWtrYXxlbnwwfHwwfHx8MA%3D%3D&auto=format&fit=crop&q=60&w=600'),
(7, 'Paneer Pakora', 'Fried paneer fritters (6 pcs)', 150.00, 30, 2, 'VEGETABLE', true, 'https://cdn.pixabay.com/photo/2020/03/27/16/34/pakoda-4974232_1280.jpg'),
(8, 'French Fries', 'Crispy golden french fries', 120.00, 35, 2, 'VEGETABLE', true, 'https://images.unsplash.com/photo-1518013431117-eb1465fa5752?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8ZnJlbmNoJTIwZnJpZXN8ZW58MHx8MHx8fDA%3D&auto=format&fit=crop&q=60&w=600'),

-- Main Course
(9, 'Veg Biryani', 'Aromatic vegetable biryani', 250.00, 25, 3, 'VEGETABLE', true, 'https://images.unsplash.com/photo-1630409346824-4f0e7b080087?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8dmVnJTIwYmlyeWFuaXxlbnwwfHwwfHx8MA%3D%3D&auto=format&fit=crop&q=60&w=600'),
(10, 'Chicken Biryani', 'Delicious chicken biryani', 300.00, 20, 3, 'NON_VEG', true, 'https://ministryofcurry.com/wp-content/uploads/2024/06/chicken-biryani-5.jpg'),
(11, 'Dal Makhani with Rice', 'Creamy dal makhani with steamed rice', 220.00, 30, 3, 'VEGETABLE', true, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTMafgifa42omp8oEitXnj7ajfDDOYC7mGjWA&s'),
(12, 'Butter Chicken with Naan', 'Classic butter chicken with butter naan', 350.00, 15, 3, 'NON_VEG', true, 'https://masalaandchai.com/wp-content/uploads/2022/03/Butter-Chicken.jpg'),
(13, 'Pasta Alfredo', 'Creamy white sauce pasta', 280.00, 20, 3, 'VEGETABLE', true, 'https://www.indianhealthyrecipes.com/wp-content/uploads/2024/04/white-sauce-pasta.jpg'),

-- Desserts
(14, 'Gulab Jamun', 'Sweet gulab jamun (2 pcs)', 80.00, 40, 4, 'ALL', true, 'https://tiimg.tistatic.com/fp/1/007/468/tasty-delicious-sweet-taste-pure-desi-ghee-gulab-jamun-1kg-pack-460.jpg'),
(15, 'Ice Cream', 'Vanilla ice cream cup', 100.00, 30, 4, 'ALL', true, 'https://png.pngtree.com/png-clipart/20250530/original/pngtree-vanilla-ice-cream-cup-isolated-png-image_21097525.png'),
(16, 'Brownie', 'Chocolate brownie with ice cream', 150.00, 25, 4, 'ALL', true, 'https://vegantreatsblogger.com/wp-content/uploads/2025/01/double-fudge-brownies-with-ice-cream-18.jpg'),
(17, 'Rasmalai', 'Traditional rasmalai (2 pcs)', 120.00, 20, 4, 'ALL', true, 'https://palatesdesire.com/wp-content/uploads/2022/09/Rasmalai-recipe@palates-desire.jpg'),

-- Fruits
(18, 'Apple', 'Fresh red apple', 50.00, 50, 5, 'FRUIT', true, 'https://www.bbassets.com/media/uploads/p/xl/40104709_21-fresho-apple-red-delicious-premium.jpg'),
(19, 'Banana', 'Fresh banana (2 pcs)', 30.00, 60, 5, 'FRUIT', true, 'https://media.istockphoto.com/id/1494763483/photo/banana-concept.jpg?s=612x612&w=0&k=20&c=ZeVP-L6ClmyT-i0N-QAbDK7q37uHhrzg7KOzMkaOtg4='),
(20, 'Orange', 'Fresh orange', 40.00, 45, 5, 'FRUIT', true, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9cNjZmEs6wZD9vxqS3HnUwK6Ibe9CBML_Aw&s'),
(21, 'Mixed Fruit Bowl', 'Assorted fresh fruits', 150.00, 20, 5, 'FRUIT', true, 'https://tastesbetterfromscratch.com/wp-content/uploads/2017/06/Fresh-Fruit-Bowl-1.jpg'),

-- Breads
(22, 'Butter Naan', 'Fresh butter naan (2 pcs)', 60.00, 40, 6, 'BREADS', true, 'https://i.ytimg.com/vi/kA_3gY9rX4Y/maxresdefault.jpg'),
(23, 'Garlic Naan', 'Garlic flavored naan (2 pcs)', 80.00, 35, 6, 'BREADS', true, 'https://www.vegrecipesofindia.com/wp-content/uploads/2022/12/garlic-naan-2.jpg'),
(24, 'Tandoori Roti', 'Whole wheat tandoori roti (2 pcs)', 40.00, 50, 6, 'BREADS', true, 'https://cdn.shopify.com/s/files/1/0551/8009/9722/files/4_b1ca596e-51a9-4fae-b067-071a80f26a14_480x480.png?v=1716792199'),
(25, 'Cheese Naan', 'Cheese stuffed naan (2 pcs)', 100.00, 25, 6, 'BREADS', true, 'https://kwokspots.com/wp-content/uploads/2022/09/Cheese-stuffed-garlic-naan.png');

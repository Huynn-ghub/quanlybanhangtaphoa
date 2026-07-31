-- Dữ liệu mẫu thực tế cho Cửa hàng Bách hóa - Tạp hóa (PostgreSQL)

-- Xóa dữ liệu cũ nếu có
TRUNCATE import_receipt_details, import_receipts, order_details, orders, products, categories, suppliers, customers, users RESTART IDENTITY;

-- 1. Nhân viên hệ thống (Mật khẩu mặc định của tất cả là '123456', được hash bằng BCrypt)
-- Hash: $2a$10$lDZ4qErVvUbRo1MXp.hugOtEi21B5wzRkSXtVp8UjQD3XRD.xfwJy
INSERT INTO users (username, password, full_name, email, phone, role, status) VALUES
('nv01', '$2a$10$lDZ4qErVvUbRo1MXp.hugOtEi21B5wzRkSXtVp8UjQD3XRD.xfwJy', 'Trần Thị Thu Ngân', 'ngantran@taphoa.com', '0912345678', 'EMPLOYEE', TRUE),
('nv02', '$2a$10$lDZ4qErVvUbRo1MXp.hugOtEi21B5wzRkSXtVp8UjQD3XRD.xfwJy', 'Lê Văn Bán Hàng', 'banhang@taphoa.com', '0922334455', 'EMPLOYEE', TRUE);

-- 2. Nhóm sản phẩm Tạp hóa
INSERT INTO categories (name, description) VALUES
('Mì tôm & Đồ ăn nhanh', 'Các loại mì ăn liền, phở gói, cháo ăn liền, xúc xích'),
('Nước giải khát & Sữa', 'Nước ngọt, nước tăng lực, sữa tươi, sữa chua, bia, nước khoáng'),
('Bánh kẹo & Đồ ăn vặt', 'Bánh ChocoPie, snack, kẹo các loại, hạt cắn'),
('Gia vị & Đồ khô', 'Dầu ăn, nước mắm, hạt nêm, đường, muối, mì chính'),
('Hóa mỹ phẩm & Gia dụng', 'Nước rửa bát, bột giặt, dầu gội, giấy vệ sinh, bàn chải');

-- 3. Nhà cung cấp Bách hóa
INSERT INTO suppliers (code, name, phone, email, address) VALUES
('NCC001', 'Đại lý Bách hóa Tổng hợp Phú Thái', '0243999888', 'contact@phuthai.com', '123 Đường Giải Phóng, Hà Nội'),
('NCC002', 'Nhà phân phối Bánh kẹo & Nước giải khát Hương Sen', '0283822666', 'huongsen@distributor.com', '45 Nguyễn Văn Linh, TP. HCM'),
('NCC003', 'Hàng tiêu dùng Unilever & P&G Việt Nam', '0283929000', 'orders@unilever.com.vn', 'KCN Tân Bình, TP. HCM');

-- 4. Sản phẩm Bách hóa - Tạp hóa
INSERT INTO products (code, name, category_id, purchase_price, sale_price, stock_quantity, unit, image_path, status) VALUES
('SP001', 'Mì tôm Hảo Hảo tôm chua cay 75g', 1, 3800.00, 4500.00, 150, 'Gói', '/images/haohao.png', TRUE),
('SP002', 'Thùng Mì Hảo Hảo tôm chua cay (30 gói)', 1, 112000.00, 130000.00, 20, 'Thùng', '/images/thunghaohao.png', TRUE),
('SP003', 'Nước tăng lực Sting dâu 330ml', 2, 8000.00, 10000.00, 80, 'Chai', '/images/sting.png', TRUE),
('SP004', 'Lốc Nước Sting dâu 330ml (6 chai)', 2, 46000.00, 58000.00, 15, 'Lốc', '/images/locsting.png', TRUE),
('SP005', 'Sữa tươi Vinamilk có đường 180ml', 2, 7000.00, 8500.00, 100, 'Hộp', '/images/vinamilk.png', TRUE),
('SP006', 'Lốc Sữa Vinamilk có đường 180ml (4 hộp)', 2, 27000.00, 33000.00, 25, 'Lốc', '/images/locvinamilk.png', TRUE),
('SP007', 'Bánh ChocoPie Orion (Hộp 12 cái)', 3, 44000.00, 52000.00, 30, 'Hộp', '/images/chocopie.png', TRUE),
('SP008', 'Kẹo Oishi hương ổi 160g', 3, 9500.00, 12000.00, 40, 'Gói', '/images/oishi.png', TRUE),
('SP009', 'Dầu ăn Tường An Simply 1L', 4, 40000.00, 48000.00, 25, 'Chai', '/images/tuongan.png', TRUE),
('SP010', 'Nước mắm Nam Ngư Đệ Nhị 900ml', 4, 22000.00, 28000.00, 35, 'Chai', '/images/namngu.png', TRUE),
('SP011', 'Nước rửa bát Sunlight Chanh 750g', 5, 26000.00, 32000.00, 40, 'Chai', '/images/sunlight.png', TRUE),
('SP012', 'Bột giặt OMA Matic Cửa trên 3kg', 5, 125000.00, 145000.00, 18, 'Túi', '/images/omo.png', TRUE);

-- 5. Khách hàng xóm / Khách quen tạp hóa
INSERT INTO customers (code, name, phone, email, address, loyalty_points) VALUES
('KH001', 'Khách vãng lai', '0000000000', 'khachhang@taphoa.com', 'Tại quầy', 0),
('KH002', 'Chị Mai (Xóm 3)', '0966778899', 'chimai@gmail.com', 'Số 12 Xóm 3, Thôn Thượng', 120),
('KH003', 'Bác Hùng (Tập thể A2)', '0977889900', 'bachung@yahoo.com', 'Phòng 204 Tập thể A2', 350),
('KH004', 'Cô Lan (Đội 5)', '0988990011', 'colan@hotmail.com', 'Số 88 Đội 5', 50);

-- 6. Hóa đơn bán hàng mẫu
INSERT INTO orders (code, user_id, customer_id, order_date, total_amount, discount, final_amount, payment_method, notes) VALUES
('HD001', 2, 2, '2026-06-01 10:15:00', 188000.00, 8000.00, 180000.00, 'TRANSFER', 'Chị Mai quét mã VietQR'),
('HD002', 2, 3, '2026-06-02 14:30:00', 80000.00, 0.00, 80000.00, 'CASH', 'Bác Hùng đưa 100k tiền mặt'),
('HD003', 1, 1, '2026-06-03 18:45:00', 27000.00, 0.00, 27000.00, 'CASH', 'Mua 6 gói mì Hảo Hảo');

-- Chi tiết hóa đơn
INSERT INTO order_details (order_id, product_id, quantity, price, total_price) VALUES
(1, 2, 1, 130000.00, 130000.00), -- 1 Thùng Mì Hảo Hảo
(1, 4, 1, 58000.00, 58000.00),   -- 1 Lốc Sting dâu
(2, 9, 1, 48000.00, 48000.00),   -- 1 Chai Dầu ăn Simply
(2, 11, 1, 32000.00, 32000.00),  -- 1 Chai Nước rửa bát Sunlight
(3, 1, 6, 4500.00, 27000.00);    -- 6 Gói Mì Hảo Hảo

-- 7. Phiếu nhập kho mẫu
INSERT INTO import_receipts (code, user_id, supplier_id, import_date, total_amount) VALUES
('PN001', 1, 1, '2026-05-25 08:00:00', 2930000.00),
('PN002', 1, 2, '2026-05-26 09:30:00', 2030000.00);

-- Chi tiết phiếu nhập
INSERT INTO import_receipt_details (receipt_id, product_id, quantity, price, total_price) VALUES
(1, 1, 150, 3800.00, 570000.00),
(1, 2, 20, 112000.00, 2240000.00),
(1, 3, 80, 8000.00, 640000.00),
(2, 7, 30, 44000.00, 132000.00);

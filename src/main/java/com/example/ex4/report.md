PHẦN A – PHÂN TÍCH & ĐỀ XUẤT
1. Input / Output
Input
   categoryName (String)
   discountPercentage (Double)
Output
   Số lượng sản phẩm được cập nhật (int)
   Hoặc thông báo lỗi:
   % giảm giá không hợp lệ
   Không tìm thấy sản phẩm
2. Đề xuất 2 giải pháp
Giải pháp 1: Load List + xử lý trong RAM
   Dùng:
   findByCategoryAndStatus(category, "ACTIVE")
   Sau đó: Loop qua list -> Tính giá mới  -> saveAll()
Giải pháp 2: UPDATE trực tiếp bằng JPQL
   Dùng:
   @Modifying
   @Query("UPDATE Product p SET p.price = ...")
   Update trực tiếp trong DB, không load dữ liệu lên RAM

PHẦN B – SO SÁNH
   Tiêu chí	Giải pháp 1	Giải pháp 2
   RAM	Rất cao (50.000 object)	Thấp
   Tốc độ	Chậm (nhiều query)	Rất nhanh (1 query)
   SQL sinh ra	Nhiều UPDATE	1 UPDATE
   Đồng bộ dữ liệu	An toàn (có Entity)	Có thể lệch cache
   Kết luận
Chọn Giải pháp 2 (JPQL UPDATE) vì:
Nhanh hơn nhiều
Tiết kiệm RAM
Phù hợp với dữ liệu lớn (50.000 record)
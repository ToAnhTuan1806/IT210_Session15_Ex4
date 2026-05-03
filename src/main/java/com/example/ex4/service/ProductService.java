package com.example.ex4.service;

import com.example.ex4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public int applyDiscount(String category, Double discount) {
        if (discount == null || discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá không hợp lệ");
        }

        int updatedRows = repository.updatePriceByCategory(category, discount);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return updatedRows;
    }
}


/*
PHẦN C – THIẾT KẾ & CODE
1. Luồng xử lý (Service)
Nhận input từ Controller
Kiểm tra % giảm giá (bẫy 1)
Nếu < 0 hoặc > 100 → throw Exception
Gọi repository update
Kiểm tra số dòng update (bẫy 2)
Nếu = 0 → báo không có sản phẩm
Trả kết quả
 */
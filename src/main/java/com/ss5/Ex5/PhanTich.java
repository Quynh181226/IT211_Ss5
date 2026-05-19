//Bài tập 5: Kiểm thử tự động với Postman và viết tài liệu API
//Yêu cầu:
//Tạo Postman Collection tên ProductAPI_JPA với các request:
//
//GET /products
//GET /products/{id} (thành công và thất bại)
//POST /products (thành công và lỗi validation)
//PUT /products/{id}
//PATCH /products/{id}
//DELETE /products/{id}
//Viết test script cho mỗi request:
//
//Sao chép
//pm.test("Status code is 201", function () {
//    pm.response.to.have.status(201);
//});
//
//        pm.test("Response has id", function () {
//    var jsonData = pm.response.json();
//    pm.expect(jsonData).to.have.property('id');
//});
//Sắp xếp thứ tự chạy hợp lý:
//
//POST tạo sản phẩm → lưu productId vào biến collection.
//Dùng biến đó cho các request GET, PUT, PATCH, DELETE tiếp theo.
//Chạy toàn bộ collection bằng Postman Runner, chụp ảnh kết quả.
//Tài liệu API ngắn theo mẫu:
//Endpoint	Method	Mô tả	Request body mẫu	Response body mẫu (thành công)	Status codes
///products	GET	Lấy tất cả	Không có	json { "id":1,"name":"Bút","price":5000 }	200, 500
//        /products/{id}	GET	Lấy theo id	Không có	json { "id":1,"name":"Bút","price":5000 }	200, 404
//        /products	POST	Tạo mới	json { "name":"Sách","price":30000 }	json { "id":2,"name":"Sách","price":30000 }	201, 400
//        /products/{id}	PUT	Cập nhật	json { "name":"Sách","price":30000 }	json { "id":2,"name":"Sách","price":30000 }	200, 400, 404
//        /products/{id}	PATCH	Cập nhật một phần	json { "price": 12000 }	json { "id":2,"name":"Sách","price":12000 }	200, 404
//        /products/{id}	DELETE	Xóa sản phẩm	Không có	Không có	204, 404
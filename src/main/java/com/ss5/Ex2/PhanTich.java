//Bài tập 2: Thiết kế REST API hệ thống mượn sách
//Chức năng	Method	URL	Query params	Status thành công	Status lỗi (ví dụ)
//Lấy danh sách sách (có phân trang & lọc theo tác giả)	GET	/books	?page=1&limit=10&author=...	200 OK	400 (sai tham số)
//Thêm sách mới	POST	/books		201 Created	400 (dữ liệu không hợp lệ)
//Cập nhật số lượng sách (chỉ 1 trường)	PATCH	/books/{id}		200 OK	404 (sách không tồn tại)
//Xóa sách	DELETE	/books/{id}		204 No Content	404 (sách không tồn tại)
//Lấy danh sách thẻ mượn của một sách (sub-resource)	GET	/books/{id}/loans		200 OK	404 (sách không tồn tại)
//Tạo thẻ mượn mới	POST	/loans		201 Created	400 (dữ liệu không hợp lệ)
//Trả sách (cập nhật ngày trả)	PATCH	/loans/{id}		200 OK	404 (thẻ mượn không tồn tại)
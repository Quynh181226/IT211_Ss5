//Bài tập 1: Nguyên tắc cơ bản của REST
//I. Nguyên tắc đường dẫn (URL)
//Đúng hay sai? Đúng. REST yêu cầu dùng danh từ (số nhiều) cho đường dẫn (URL), không dùng động từ.
//
//Ví dụ:
//Đúng:
//
/// students (danh sách sinh viên)
/// courses (danh sách khóa học)
//Sai:
//
///getStudents (đường dẫn không đúng)
///addStudent (đường dẫn không đúng)
//II. Các phương thức HTTP
//Method	Mục đích chính	Có body không? (thường)
//GET	Lấy dữ liệu	Không
//POST	Tạo mới dữ liệu	Có
//PUT	Cập nhật toàn bộ dữ liệu	Có
//PATCH	Cập nhật một phần dữ liệu	Có
//DELETE	Xóa dữ liệu	Không
//III. Phân biệt PUT và PATCH
//PUT: Cập nhật toàn bộ đối tượng.
//
//Ví dụ:
//Nếu dùng PUT /products/1 với body { "name": "Bút mực", "price": 5000 }, sản phẩm sẽ trở thành:
//Sao chép
//{ "id": 1, "name": "Bút mực", "price": 5000 }
//PATCH: Cập nhật một phần của đối tượng.
//
//Ví dụ:
//Nếu dùng PATCH /products/1 với body { "name": "Bút mực" }, sản phẩm sẽ trở thành:
//Sao chép
//{ "id": 1, "name": "Bút mực", "price": 5000 }
//Giải thích sự khác biệt: PUT yêu cầu tất cả các trường phải được cung cấp, trong khi PATCH chỉ yêu cầu các trường cần cập nhật.
//IV. Mã trạng thái HTTP
//Mã	Ý nghĩa	Tình huống ví dụ
//200	OK	Yêu cầu thành công, trả về dữ liệu.
//201	Created	Tạo mới thành công (ví dụ: POST).
//204	No Content	Xóa thành công (ví dụ: DELETE).
//400	Bad Request	Yêu cầu không hợp lệ (ví dụ: thiếu dữ liệu).
//404	Not Found	Tài nguyên không tìm thấy (ví dụ: ID không tồn tại).
//500	Internal Server Error	Lỗi máy chủ, không xử lý được yêu cầu.
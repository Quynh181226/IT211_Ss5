Bài Tập 1: Tìm Phim Theo Thể Loại — @RequestParam hay @PathVariable?
Phần 1 – Lý thuyết
So sánh @PathVariable và @RequestParam
Tiêu chí	@PathVariable	@RequestParam
Vị trí trên URL	Tham số nằm trong đường dẫn URL (path).	Tham số nằm trong query string (sau dấu ?).
Mục đích sử dụng	Để xác định một tài nguyên cụ thể (ví dụ: ID).	Để lọc hoặc tìm kiếm tài nguyên (ví dụ: tham số tìm kiếm).
Ví dụ thực tế	/api/v1/movies/{movieId}	/api/v1/movies?genre=Sci-Fi
Giải thích
@PathVariable: Được sử dụng khi bạn muốn xác định một tài nguyên cụ thể thông qua ID hoặc tên. Ví dụ, trong tình huống A (GET /api/v1/movies/M001), M001 là một ID duy nhất xác định bộ phim.

@RequestParam: Được sử dụng khi bạn cần truyền các tham số để lọc hoặc tìm kiếm tài nguyên. Ví dụ, trong tình huống B (GET /api/v1/movies?genre=Sci-Fi), genre là một tham số dùng để lọc danh sách phim theo thể loại.
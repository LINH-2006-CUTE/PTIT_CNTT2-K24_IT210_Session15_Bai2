Phần 1: Phân tích logic
Thiếu Annotation @Modifying: @Query được thiết kế cho các câu lệnh SELECT . Để thực thi các câu lệnh
làm thay đổi dữ liệu (INSERT, UPDATE, DELETE), Spring JPA bắt buộc phải có @Modifying để báo cho Hibernate biết đây là
một thao tác thay đổi trạng thái database

Thiếu Annotation @Transactional: Các thao tác thay đổi dữ liệu bắt buộc phải nằm trong một Transaction. Nếu
không có nó, khi câu lệnh gửi xuống database gặp lỗi hoặc không được commit, dữ liệu sẽ không thay đổi. 
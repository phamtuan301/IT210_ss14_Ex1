Diễn biến thực tế 
- openSession() → mở session NHƯNG chưa có transaction
- Lấy Order → sửa status = "PAID"
session.update(order)
→ Hibernate đưa entity vào persistence context (dirty checking)

- Exception xảy ra ngay sau đó

if (true) throw new RuntimeException(...)
- Catch exception → chỉ log, không rollback
- session.close()

Auto-flush của Hibernate
Hibernate có thể flush dữ liệu xuống DB trước khi session đóng
Vì không có transaction, mỗi lệnh SQL có thể chạy kiểu auto-commit (tuỳ config JDBC)

Không có rollback
Khi exception xảy ra:
Không có transaction.rollback()
Không có gì “undo” lại thay đổi
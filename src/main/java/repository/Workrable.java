package repository;

import java.util.List;
import java.util.Optional;

public interface Workrable<T> {
    // Thêm mới 1 đối tượng
    void addNew(T entity);

    // Cập nhật đối tượng
    void update(T entity);

    // Xóa đối tượng theo id
    void delete(int id);

    // Lấy tất cả
    List<T> findAll();

    // Tìm theo id
    Optional<T> findById(int id);
}

package sdacademy.day06product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sdacademy.day06product.entity.Category;


public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

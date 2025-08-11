package org.tronsof.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tronsof.Entity.Category;


@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findByCategoryId(int category);
}

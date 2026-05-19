package com.example.Home.Service.System.Repository;

import com.example.Home.Service.System.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {

    Category findCategoryById(Integer id);

    @Query("select c from Category c where c.name=?1")
    Category getCategoryByName(String name);


}

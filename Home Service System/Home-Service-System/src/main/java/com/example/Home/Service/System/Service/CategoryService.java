package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.Category;
import com.example.Home.Service.System.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategory(){
        return categoryRepository.findAll();
    }


    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id , Category category){

        Category oldCategory = categoryRepository.findCategoryById(id);

        if(oldCategory == null){
            throw new ApiException("No category found for this id: " + id);
        }

        oldCategory.setName(category.getName());
        oldCategory.setDescription(category.getDescription());

        categoryRepository.save(oldCategory);
    }


    public void deleteCategory(Integer id){

        Category category = categoryRepository.findCategoryById(id);

        if(category == null){
            throw new ApiException("No category found for this id: " + id);
        }

        categoryRepository.delete(category);
    }

}

package com.ecommerce.project.service;

import com.ecommerce.project.com.ecommerce.project.repositories.CategoryRepository;
import com.ecommerce.project.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
//@Service is a specialization of @Component.
//Spring performs component scanning, it automatically creates a bean for that class so it knows that
//this is a service layer bean,and spring create and manage its object automatically
//and Allow it to be injected into controllers
public class CategoryServiceImpl implements CategoryService {
 //   private List<Category> categories=new ArrayList<>();
    private Long nextId=1L;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category)
    {   category.setCategoryID(nextId++);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId)
    { List<Category> categories= categoryRepository.findAll();
        Category category=
                categories.stream()
                .filter(c->c.getCategoryId().equals(categoryId))
                .findFirst()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not Found"));
//above I used Java Stream API to search the list
//.stream() Converts the list into a stream of elements so we can process them in a functional style.
//basically .stream= categories → stream of Category objects
//.filter(c -> c.getCategoryId().equals(categoryId))
// This filters the stream. It keeps only categories whose ID matches the given ID.
//.findFirst() returns the first element that matches the filter.
/* earlier I tried without using stream it was as below:
Category category = null;
for(Category c : categories){
    if(c.getCategoryId().equals(categoryId)){
        category = c;
        break;
    }
}
categories.remove(category); but using Streams it just made this shorter and more modern.
 */ if(category==null) return "category not found";
        categoryRepository.delete(category);
        return "category with idL: "+categoryId+" deleted successfully";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        List<Category> categories= categoryRepository.findAll();
        Optional<Category> optionalCategory=categories.stream().
                filter(c->c.getCategoryId().equals(categoryId)).findFirst();

        if(optionalCategory.isPresent()){
        Category existingCategory=optionalCategory.get();
        existingCategory.setCategoryName(category.getCategoryName());
            return categoryRepository.save(existingCategory);
    }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found");

        }
    }


}

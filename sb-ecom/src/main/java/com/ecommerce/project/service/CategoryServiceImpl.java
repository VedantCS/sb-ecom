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
    { Category category=categoryRepository.findById(categoryId)
            .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));

        categoryRepository.delete(category);
        return "category with idL: "+categoryId+" deleted successfully";
    }/* above loc optimized the part below:
        List<Category> categories= categoryRepository.findAll();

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
 */


    @Override
    public Category updateCategory(Category category, Long categoryId) {


        Category savedCategory=  categoryRepository.findById(categoryId).
                orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found"));

        category.setCategoryID(categoryId);
        return categoryRepository.save(category);
    }
/*
 OrElseThrow is a method of Optional class which is primarily intended for use as a
 method return type where there is a clear need to represent "no result," and
 where using null is likely to cause errors.
 A variable whose type is Optional should never itself be null; it should always point to an Optional instance.
*/
}

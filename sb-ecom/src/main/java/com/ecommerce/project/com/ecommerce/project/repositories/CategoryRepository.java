package com.ecommerce.project.com.ecommerce.project.repositories;

import com.ecommerce.project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long>
// in <x,y> x is type of entity(Category) and y is the type of primary key
//At runtime, the Spring Framework dynamically generates the implementation
{



}

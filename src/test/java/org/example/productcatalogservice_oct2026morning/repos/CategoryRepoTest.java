package org.example.productcatalogservice_oct2026morning.repos;

import org.example.productcatalogservice_oct2026morning.models.Category;
import org.example.productcatalogservice_oct2026morning.models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CategoryRepoTest {

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ProductRepo productRepo;

    //@Test
    public void addDataToRds() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Iphone");
        Category category = new Category();
        category.setId(2L);
        category.setName("Phones");
        categoryRepo.save(category);
        product.setCategory(category);
        productRepo.save(product);
    }

   // @Test
   // @Transactional
    public void testFetchTypes() {
        Optional<Category> categoryOptional = categoryRepo.findById(20309L);
        Category category = categoryOptional.get();
        System.out.println(category.getName());
//        for(Product product  : category.getProducts()) {
//            System.out.println(product.getName());
//        }
    }


    //@Test
    //@Transactional
    public void testSomething() {
        for(Category category : categoryRepo.findAll()) {
            System.out.println(category.getName());
            for(Product product : category.getProducts()) {
                System.out.println(product.getName());
            }
        }
    }


    //@Test
    //@Transactional
    public void testCustomQuery() {
        System.out.println(categoryRepo.getCategoryTitleById(2L));
    }
}
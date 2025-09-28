package com.ecomme.catalog.config;


import com.ecomme.catalog.modal.Category;
import com.ecomme.catalog.modal.Product;
import com.ecomme.catalog.repository.CategoryRepository;
import com.ecomme.catalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        Category electronics =new Category();
        electronics.setName("Electronics");

        Category clothing =new Category();
        clothing.setName("clothing");

        Category home =new Category();
        home.setName("Home and kitchen");

        categoryRepository.saveAll(Arrays.asList(electronics,home,clothing));


        Product phone =new Product();
        phone.setName("smartPhone");
        phone.setDescription("smart phone with amazing features");
        phone.setImageUrl("/images/smartPhone.jpeg");
        phone.setPrice(999.99);
        phone.setCategory(electronics);

        Product laptop =new Product();
        laptop.setName("laptop");
        laptop.setDescription("High-performance laptop with amazing features for work");
        laptop.setImageUrl("/images/laptop.jpeg");
        laptop.setPrice(1899.99);
        laptop.setCategory(electronics);

        Product jacket =new Product();
        jacket.setName("jacket");
        jacket.setDescription("jacket with good materials");
        jacket.setImageUrl("/images/jacket.jpeg");
        jacket.setPrice(89.99);
        jacket.setCategory(clothing);

        Product blender =new Product();
        blender.setName("blender");
        blender.setDescription("High-speed blender for smoothies and more");
        blender.setImageUrl("/images/blender.jpeg");
        blender.setPrice(143.99);
        blender.setCategory(home);


        Product chair =new Product();
        chair.setName("chair");
        chair.setDescription("High-quality chair ");
        chair.setImageUrl("/images/chair.jpeg");
        chair.setPrice(43.99);
        chair.setCategory(home);

        Product sofa =new Product();
        sofa.setName("sofa");
        sofa.setDescription("comfortable sofa ");
        sofa.setImageUrl("/images/sofa.jpeg");
        sofa.setPrice(333.99);
        sofa.setCategory(home);

        productRepository.saveAll(Arrays.asList(phone,laptop,jacket,blender,chair,sofa));
    }
}

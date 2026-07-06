package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.category;
import com.ecom.productcatalog.model.product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;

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

        category electronics=new category();
        electronics.setName("Electronics");

        category clothing=new category();
        clothing.setName("Clothing");

        category home=new category();
        home.setName("Home and Chicken");

        categoryRepository.saveAll(Arrays.asList(electronics, home,clothing));

        product phone = new product();
        phone.setName("SmartPhone");
        phone.setDescription("Latest mode of smartphone with amazing features");
        phone.setImageUrl("https://placehold.co/600x400");
        phone.setPrice(699.99);
        phone.setCategory(electronics);


        product laptop = new product();
        laptop.setName("Laptop");
        laptop.setDescription("High performance laptop for work and play");
        laptop.setImageUrl("https://placehold.co/600x400");
        laptop.setPrice(999.99);
        laptop.setCategory(electronics);

        product jacket = new product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm and Cozy jacket for winter");
        jacket.setImageUrl("https://placehold.co/600x400");
        jacket.setPrice(199.99);
        jacket.setCategory(clothing);

        productRepository.saveAll((Arrays.asList(phone, laptop,jacket)));
    }
}

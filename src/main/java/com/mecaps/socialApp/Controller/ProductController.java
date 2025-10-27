package com.mecaps.socialApp.Controller;


import com.mecaps.socialApp.Entity.Product;
import com.mecaps.socialApp.Repository.ProductRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    private final ProductRepository repository;
    private final EntityManager entityManager;

    public ProductController(ProductRepository repository,EntityManager entityManager) {
        this.repository = repository;
        this.entityManager=entityManager;
    }

    public String createProduct(@RequestBody Product product) {
        Product product1 = new Product();
        product1.setProductName(product.getProductName());
        product1.setPrice(product.getPrice());
        product1.setQuantity(product.getQuantity());
        repository.save(product1);
        return "Product Created";
    }
    public List<Product> getAllProducts() {
        List<Product> products = repository.findAll();
        return products;

}

@GetMapping("/filter")
public List<Product> getProductByNameAndPrice(@RequestParam String name,
                                              @RequestParam String price){
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

    CriteriaQuery<Product> criteriaQuery = criteriaBuilder.createQuery(Product.class);

    Root<Product> root = criteriaQuery.from(Product.class);

    List<Predicate> condition = new ArrayList();

    if(name!= null){
        condition.add(criteriaBuilder.equal(root.get("name"),name));
    }
if(name!= null){
    condition.add(criteriaBuilder.equal(root.get("price"),price));
}
criteriaQuery.select(root).where(condition.toArray(new Predicate[0]));

TypedQuery<Product> query = entityManager.createQuery(criteriaQuery);

return query.getResultList();
}}
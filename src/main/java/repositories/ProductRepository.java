package repositories;

import entities.Product;
import lombok.Getter;

import java.util.*;

@Getter
public class ProductRepository {
    private final List<Product> products = Collections.synchronizedList(new ArrayList<>());

    public ProductRepository(){
        products.addAll(List.of(
                new Product(UUID.randomUUID(), "biotin 1000 ug", 52.2f, 3),
                new Product(UUID.randomUUID(), "RTX 3050 6GB", 10000f, 5),
                new Product(UUID.randomUUID(), "Chair with 2 legs", 52.2f, 4),
                new Product(UUID.randomUUID(), "180 square metre department", 980000f, 56)
        ));
    }

    public Product create(String name, float price,int quantity){
        Product product = new Product(UUID.randomUUID(), name, price, quantity);
        products.add(product);
        return product;
    }

    public boolean delete(UUID id){
        Product product = findById(id).orElse(null);

        if(product == null) return false;

        products.remove(product);
        return true;
    }

    public Product update(UUID id,String name, float price,int quantity){
        Product product = findById(id).orElse(null);
        if(product == null) return null;

        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);

        return product;
    }

    public Optional<Product> findById(UUID id){
        return products.stream().
                filter(p -> p.getId().equals(id)).
                findFirst();
    }
}

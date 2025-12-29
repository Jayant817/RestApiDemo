package com.example.test1;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private List<Product> products = new ArrayList<>();

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        products.add(product);
        return product;
    }

    // GET /products
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // PUT /products/{id}
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestBody Product updatedProduct) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(updatedProduct.getName());
                p.setPrice(updatedProduct.getPrice());
                return "Product Updated Successfully";
            }
        }
        return "Product Not Found";
    }

    // DELETE /products/{id}
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        Iterator<Product> itr = products.iterator();
        while (itr.hasNext()) {
            if (itr.next().getId() == id) {
                itr.remove();
                return "Product Deleted Successfully";
            }
        }
        return "Product Not Found";
    }
}



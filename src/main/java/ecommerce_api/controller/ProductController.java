package ecommerce_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ecommerce_api.model.Product;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1, "Pruebaaaaaaaaaaaa", 200.0));
        products.add(new Product(2, "Laptop", 500.0));
    }

    @GetMapping("/{id}")
    public Product getProductsId(@PathVariable int id) {
        for(Product p: products){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    @GetMapping
    public List<Product> getProducts() {
        return products;
    }
    
    @PostMapping
    public Product postProducts(@RequestBody Product product) {
        products.add(product);
        
        return product;
    }

    @PutMapping("/{id}")
    public String putProduct(@PathVariable int id, @RequestBody Product updateProduct) {
        //TODO: process PUT request
        for(Product p: products){
            if(p.getId() == id){
                p.setName(updateProduct.getName());
                p.setPrice(updateProduct.getPrice());
                return "Producto actualizado";
            }
        }

        return "Producto no encontrado";
        
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id){
        boolean remove = products.removeIf(p -> p.getId() == id);
        if(remove){
            return "Producto eliminado";
        }
        return "Producto no existe";
    }
    
}

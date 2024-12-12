package com.example.demo.Controller;
import com.example.demo.dto.ProductDetailDTO;
import com.example.demo.model.product;
import com.example.demo.service.InventoryService;
import com.example.demo.service.ProductDetailFacade;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.service.ProductService;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.math.BigDecimal;
import java.util.*;

@Controller
public class ProductController {
    @Autowired
    private ProductService ProductService;
    @Autowired
    private InventoryService inventoryService;
    @Autowired
    private ProductDetailFacade productDetailFacade;

//    private static final List<product> products = Arrays.asList(
//            new product(1L, "T-Shirt", 19.99, "M", "Red"),
//            new product(2L, "Jeans", 49.99, "L", "Blue"),
//            new product(3L, "Jacket", 89.99, "S", "Black"),
//            new product(4L, "Sneakers", 59.99, "42", "White"),
//            new product(5L, "Hat", 14.99, "One Size", "Green")
//    );
//    private product getProductById(Long id) {
//        Optional<product> product = products.stream()
//                .filter(p -> p.getId().equals(id))
//                .findFirst();
//        return product.orElse(null);
//    }

//    @GetMapping("/products")
//    public List<product> getAllProducts() {
//        return ProductService.getAllProducts();
//    }
@GetMapping("/")
public String showIndex() {
    return "index"; // Ensure this matches `index.html` in the `templates` folder
}

//@GetMapping("/products")
//public String showCatalog(Model model) {
//    List<product> products = ProductService.getAllProducts();
//    model.addAttribute("products", products);
//    return "catalog"; // This should match the catalog.html template
//}
@GetMapping("/products")
public String showCatalog(@RequestParam(required = false) String color,@RequestParam(required = false) String name,@RequestParam(required = false, defaultValue = "false") boolean edit,  Model model) {
    List<product> products;
    if (name != null && !name.isEmpty()) {
        // Fetch products filtered by name
        products = ProductService.getProductsByName(name);}

    else if (color != null && !color.isEmpty()) {
        // Fetch products filtered by color
        products = ProductService.getProductsByColor(color);
    } else {
        // Fetch all products if no filter is applied
        products = ProductService.getAllProducts();
    }

    Map<Long, Integer> stockMap = new HashMap<>();
    for (product p : products) {
        stockMap.put(p.getId(), inventoryService.getStockForProductId(p.getId(), (int) (Math.random() * 10) + 5));
    }

    model.addAttribute("products", products);
    model.addAttribute("stockMap", stockMap);
    model.addAttribute("edit", edit); // Pass edit mode to the view

    return "catalog";
}


//    @GetMapping("/products/{id}")
//    public String showProductDetail(@PathVariable("id") Long id, Model model) {
//    product product = ProductService.getProductById(id);
//    model.addAttribute("product", product);
//    return "product-detail"; // This should match the product-detail.html template
//}
@GetMapping("/products/{id}")
public String showProductDetail(@PathVariable("id") Long id, Model model) {
    // Use the facade to get ProductDetailDTO
    ProductDetailDTO productDetailDTO = productDetailFacade.getProductDetail(id);

    // Add ProductDetailDTO to the model
    model.addAttribute("productDetailDTO", productDetailDTO);

    return "product-detail"; // This matches the product-detail.html template
}


//    @GetMapping("/products/{id}")
//    public product getProductDetails(@PathVariable Long id) {
//         product = ProductService.getProductById(id);
//        if (product == null) {
//            throw new RuntimeException("Product with id " + id + " not found");
//        }
//        return product;
//    }
//@GetMapping("/products/{id}")
//public String getProductDetails(@PathVariable Long id, Model model) {
//    product product = ProductService.getProductById(id);
//    if (product == null) {
//        throw new RuntimeException("Product with id " + id + " not found");
//    }
//    model.addAttribute("product", product); // Add the product to the model
//    return "product-detail"; // Render the product-detail.html template
//}
    // Endpoint to filter products by color
    @GetMapping("/products/filtered")
    public List<product> getFilteredProducts(@RequestParam(required = false) String color,
                                             @RequestParam(required = false) String name) {
        return ProductService.getFilteredProducts(color, name);
    }

    // Endpoint to filter only black products


    @GetMapping("/products/black")
        public List<product> getBlackProducts() {
            return ProductService.getBlackProducts();
        }

        @GetMapping("/products/green")
        public List<product> getGreenProducts() {
            return ProductService.getGreenProducts();
        }

        @GetMapping("/products/tshirts")
        public List<product> getTShirts() {
            return ProductService.getTShirts();
        }

//        @PostMapping("/products/add")
//        public product addProduct(@RequestParam String name, @RequestParam String color,
//        @RequestParam double price,
//        @RequestParam String size) {
//
//        return ProductService.addProduct(name, color, price, size);
//        }

    //@PostMapping("/products/add")
    //@ResponseBody
   // public product addProduct(@RequestBody product newProduct) {
     //   return ProductService.addProduct(newProduct.getName(), newProduct.getColor(), newProduct.getPrice(), newProduct.getSize());
    //}
    @GetMapping("/products/add")
    public String showAddProductForm() {
        return "add-product"; // Matches `add-product.html` in the templates folder
    }

    @PostMapping("/products/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam String color,
                             @RequestParam BigDecimal price,
                             @RequestParam String size,
                             Model model) {
        // Add the new product using the service
        product newProduct = ProductService.addProduct(name, color, price, size);

        // Redirect to the product detail page of the newly created product
        return "redirect:/products/" + newProduct.getId();
    }
    // Controller to handle the catalog page with edit mode
//    @GetMapping("/catalog")
//    public String showCatalogWithMode(@RequestParam(required = false, defaultValue = "false") boolean edit, Model model) {
//        List<product> products = ProductService.getAllProducts(); // Get all products
//        model.addAttribute("products", products);
//        model.addAttribute("edit", edit);
//        return "catalog"; // This should map to the catalog.html template
//    }
    @GetMapping("/product-delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        List<product> remainingProducts = ProductService.deleteProductById(id); // Delete the product
        return "redirect:/catalog?edit=true"; // Redirect back to the catalog with edit mode enabled
    }
//    @GetMapping("/product/search")
//    public String searchProducts(@RequestParam("name") String name, Model model) {
//        List<product> products = ProductService.getProductsByName(name);
//        model.addAttribute("products", products);
//        return "catalog"; // Return the same catalog view
//    }

//    @DeleteMapping("/products/{id}")
//    @ResponseBody
//
//    public List<product> deleteProduct(@PathVariable Long id) {
//        List<product> remainingProducts = ProductService.deleteProductById(id);
//        if (remainingProducts == null) {
//            throw new RuntimeException("Product with id " + id + " not found");
//        }
//        return remainingProducts; // Return the list of remaining products after deletion
//    }

    @GetMapping("/catalog-paginated")
    public String getPaginatedCatalog(
            @PageableDefault(size = 3) Pageable pageable, // Default page size set to 3
            Model model) {
        Page<product> productPage = ProductService.getAllProducts(pageable);

        // Add the product page and pagination details to the model
        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", pageable.getPageNumber());
        model.addAttribute("hasNext", productPage.hasNext());
        model.addAttribute("hasPrevious", productPage.hasPrevious());

        return "catalog-paginated";
    }
    @PutMapping("/products/update")
    @ResponseBody

    public product updateProduct(@RequestBody product updatedProduct) {
        product product = ProductService.updateProduct(updatedProduct);
        if (product == null) {
            throw new RuntimeException("Product with id " + updatedProduct.getId() + " not found");
        }
        return product;
    }


}

package com.sdi;
import java.util.List;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation;
//import org.springframework.web.bind.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("products")
public class ProductController {
	private List<Product> li;
	public ProductController() {
		li=new ArrayList<Product>();
		li.add(new Product(101, "Iphone", 153200, 12));
		li.add(new Product(102, "Samsung", 15320, 8));
		li.add(new Product(103, "Xiaomi", 18200, 14));
		li.add(new Product(104, "Moto", 13200, 10));
		li.add(new Product(105, "Vivo", 15800, 12));
	}
	@GetMapping
	public List<Product> getAllProduct() {
		return li;
	}
	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProductById(@PathVariable int productId) {
		for(Product p:li) {
			if(p.getPid()==productId)
				return new ResponseEntity<Product>(p,HttpStatus.OK);
		}
		return new ResponseEntity("Product Not Found", HttpStatus.NOT_FOUND);
	}
//	@GetMapping("/pname/{name}")
//	public ResponseEntity<List<Product>> getProductByName(@PathVariable String name) {
//
//    List<Product> filteredProduct = new ArrayList<>();

//	    for (Product p : li) {
//        if (p.getName().equalsIgnoreCase(name)) {
//            filteredProduct.add(p);
//        }
//  }
//
//    if (filteredProduct.isEmpty()) {
//      return new ResponseEntity(HttpStatus.NOT_FOUND);
//	}
//
//	    return new ResponseEntity(filteredProduct, HttpStatus.OK);
	//}
	@PostMapping
	public String createProduct(@RequestBody Product p) {
		li.add(p);
		return "Product Created!!";
	}
	@PutMapping
	public String updateProduct(@RequestBody Product update) {
		ResponseEntity<String> response=null;
		for(Product existing:li) {
			if(update.getPid()==existing.getPid()) {
				existing.setName((update.getName());
				existing.setPrice(update.getPrice());
				existing.setQty(update.getQty());
				response=new ResponseEntity<String>("Product updated", HttpStatus.OK);
				break;
			}else {
				response=new ResponseEntity<String>("Product ID is Invalid", HttpStatus.NOT_FOUND);
			}
		}
		return response;
	}
	@DeleteMapping("/{productID}")
	public ResponseEntity<String> deleteProduct(@PathVariable int productId){
		for(Product p:li) {
			if(p.getPid()==productId) {
				li.remove(p);
				return new ResponseEntity<String>(HttpStatus.NO_CONTENT);
			}
		}
		return new ResponseEntity<String>("Product not found", HttpStatus.NOT_FOUND);
	}
	
}

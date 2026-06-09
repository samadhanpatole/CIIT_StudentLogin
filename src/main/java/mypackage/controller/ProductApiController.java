package mypackage.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mypackage.model.ProductModel;
import mypackage.services.ProductService;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET,RequestMethod.POST}, allowedHeaders = "*")
public class ProductApiController {

	@Autowired
	ProductService pserv;
	@PostMapping("api/addproduct")
	public ProductModel AddProduct(@RequestParam("product_name")String pname,@RequestParam("rate")float rate, @RequestParam("photo") MultipartFile file) throws IOException {
         System.out.println(file);
		ProductModel p= pserv.AddProduct(pname,rate, file);
	    return p;
	  }
	
	@GetMapping("api/product")
	public List<ProductModel>GetAllProducts(){
		return pserv.GetProducts();
	}

	@GetMapping("/products/{imgname}")
	public ResponseEntity<UrlResource> getImagefile(@PathVariable("imgname")String imgname) {
        String folderPath = System.getProperty("user.dir") +"/products"; 
		try {
	        java.nio.file.Path filePath = Paths.get(folderPath).resolve(imgname);
	        UrlResource resource = new UrlResource(filePath.toUri());
	        
	        if (resource.exists()) {
	            return ResponseEntity.ok()
	                    .contentType(MediaType.IMAGE_JPEG)
	                    .body(resource);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    } catch (MalformedURLException e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
	}

}

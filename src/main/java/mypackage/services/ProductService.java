package mypackage.services;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import mypackage.model.ProductModel;
import mypackage.repository.IProductRepository;

@Service
public class ProductService {

	@Autowired
	IProductRepository prepo;
	
	public ProductModel AddProduct(String pname,float rate,MultipartFile file) {
		ProductModel p=null;
		ProductModel pr=new ProductModel();
		pr.setPname(pname);
		pr.setRate(rate);
		String imgname= file.getOriginalFilename(); 
		String filePath = System.getProperty("user.dir") + "/products" + File.separator +imgname;
        try { 
            FileOutputStream fout = new FileOutputStream(filePath); 
            fout.write(file.getBytes()); 
            fout.close(); 
            pr.setPhoto(imgname);
            p=prepo.save(pr);
        }  
        
        // Catch block to handle exceptions 
        catch (Exception e) { 
        	System.out.println("Exception=>"+e.getMessage());

        } 

		
		return p;
	}
	
	public List<ProductModel> GetProducts(){
		return prepo.findAll();
	}
}

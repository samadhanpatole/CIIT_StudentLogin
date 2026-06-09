package mypackage.controller;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.validation.Path;

@RestController
@CrossOrigin(origins = "*", methods = {RequestMethod.GET,RequestMethod.POST},allowedHeaders = "*")
public class EmployeeApiController {

	
	@PostMapping("/upload")
	public ResponseEntity<Map<String, String>>  handleFileUploadUsingCurl(  @RequestParam("file") MultipartFile file) throws IOException {

	    Map<String, String> map = new HashMap();

	    // Populate the map with file details
	    map.put("fileName", file.getOriginalFilename());
	    map.put("fileSize", file.getSize()+"");
	    map.put("fileContentType", file.getContentType());

	    // File upload is successful
	    map.put("message", "File upload done");
	    
	    String filePath = System.getProperty("user.dir") + "/uploads" + File.separator + file.getOriginalFilename(); 
        String fileUploadStatus; 
          
        // Try block to check exceptions 
        try { 
              
            // Creating an object of FileOutputStream class   
            FileOutputStream fout = new FileOutputStream(filePath); 
            fout.write(file.getBytes()); 
              
            // Closing the connection  
            fout.close(); 
            fileUploadStatus = "File Uploaded Successfully"; 
              
        }  
        
        // Catch block to handle exceptions 
        catch (Exception e) { 
            e.printStackTrace(); 
            fileUploadStatus =  "Error in uploading file: " + e; 
        } 
        System.out.println(fileUploadStatus);
	    return ResponseEntity.ok(map);
	  }
	 
	
	@RequestMapping(value = "/getFiles", method = RequestMethod.GET) 
	   public String[] getFiles() 
	    { 
	        String folderPath = System.getProperty("user.dir") +"/uploads"; 
	          
	          // Creating a new File instance 
	        File directory= new File(folderPath); 
	          
	        // list() method returns an array of strings  
	          // naming the files and directories  
	          // in the directory denoted by this abstract pathname 
	        String[] filenames = directory.list(); 
	          
	        // returning the list of filenames 
	        return filenames; 
	          
	    } 
	
	@GetMapping("/images/{imgname}")
	public ResponseEntity<UrlResource> getImagefile(@PathVariable("imgname")String imgname) {
        String folderPath = System.getProperty("user.dir") +"/uploads"; 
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
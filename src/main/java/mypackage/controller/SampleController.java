//package mypackage.controller;
//
//import java.io.File;
//
//import java.io.FileOutputStream;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//@RestController
//@CrossOrigin(origins="",methods = {RequestMethod.GET,RequestMethod.POST},allowedHeaders = "")
//public class SampleController {
//	@PostMapping("/upload")
//	public String SaveImage(@RequestParam("Index") MultipartFile file) throws Exception{
//		String filepath=System.getProperty("user.dir")+"/uploads/"+file.getOriginalFilename();
//		FileOutputStream fout = new FileOutputStream(filepath);
//		fout.write(file.getBytes());
//		return "Image Uplaoded Successfully";
//	}
//	
//	@GetMapping("/listfiles")
//	public List<String> GetFiles(){
//		String path=System.clearProperty("user.dir")+"/uploads";
//		File f = new File(path);
//		String[]data = f.list();
//		List<String> lst = new ArrayList<>();
//		for(String d:data) {
//			lst.add(d);
//		}
//		return lst;
//		
//	}
//}
//

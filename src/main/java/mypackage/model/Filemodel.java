package mypackage.model;

public class Filemodel {
	private String file_name;
	private String file_size;
	private String content_type;
	public Filemodel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Filemodel(String file_name, String file_size, String content_type) {
		super();
		this.file_name = file_name;
		this.file_size = file_size;
		this.content_type = content_type;
	}
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	public String getFile_size() {
		return file_size;
	}
	public void setFile_size(String file_size) {
		this.file_size = file_size;
	}
	public String getContent_type() {
		return content_type;
	}
	public void setContent_type(String content_type) {
		this.content_type = content_type;
	}

}

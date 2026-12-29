package in.iaf.medicalBoard.bo;

import org.springframework.core.io.Resource;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class MBFileMetaData {

	private String fileName;
	private String url;
	private String mime;
	private long size;
	private Resource resource;

	public MBFileMetaData() {}

	public MBFileMetaData(String fileName, String url, String mime, long size) {
		this.fileName = fileName;
		this.url = url;
		this.mime = mime;
		this.size = size;
	}
}

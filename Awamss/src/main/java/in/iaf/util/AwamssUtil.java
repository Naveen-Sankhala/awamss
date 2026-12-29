package in.iaf.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.AutoDetectParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import in.iaf.util.imageValidation.ExcelDocumentDetectorImpl;
import in.iaf.util.imageValidation.FileValidationException;
import in.iaf.util.imageValidation.IdocumentDetector;
import in.iaf.util.imageValidation.IdocumentSanitizer;
import in.iaf.util.imageValidation.ImageDocumentSanitizerImpl;
import in.iaf.util.imageValidation.PdfDocumentDetectorImpl;
import in.iaf.util.imageValidation.PowerpointDocumentDetectorImpl;
import in.iaf.util.imageValidation.WordDocumentDetectorImpl;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Component
public class AwamssUtil {
	
	@Autowired
	private MessageSource messageSource; 
	
	private static final List<String> contentTypes = Arrays.asList("image/png","image/jpeg","image/jpg","image/tiff","application/pdf");

	public static String calculateAge(Date birthdate, LocalDate currentDate) {
		//LocalDate birthDate = birthdate.toInstant().atZone(DEFAULT_TIME_ZONE).toLocalDate();
		LocalDate birthDate =LocalDate.parse( new SimpleDateFormat("yyyy-MM-dd").format(birthdate) );
		if ((birthDate != null) && (currentDate != null)) {
			Period p = Period.between(birthDate, currentDate);
			//return  p.getYears() + p.getMonths() + p.getDays();
			String totalAge = p.getYears() + " Yrs ";
			if(p.getMonths() > 0) {
				totalAge +=","+p.getMonths() + " Mon ";
			}
			if(p.getDays() >0) {
				totalAge +=","+p.getDays() + " Days";
			}
			return totalAge;

		} else {
			return "";
		}
	}

	/**
	 * Helper method to get the file meta-data using Apache Tikka corre library.JDK also provide
	 * way to read meta-data information but it's very limited and have lot of issues.
	 * @param resource
	 * @return Metadata
	 */
	public static Metadata getFileMetaDataInfo(Resource resource) {
		AutoDetectParser parser = new AutoDetectParser();
		Detector detector = parser.getDetector();
		Metadata metadata = new Metadata();
		try {
			metadata.set(Metadata.RESOURCE_NAME_KEY, resource.getFile().getName());
			TikaInputStream stream = TikaInputStream.get(resource.getInputStream());
			MediaType mediaType = detector.detect(stream, metadata);
			metadata.set(Metadata.CONTENT_TYPE, mediaType.toString());
		} catch (IOException e) {
			log.error("Error Occured : ", e);

			//fallback to default content type
			metadata.set(Metadata.CONTENT_TYPE, "application/octet-stream");

		}
		return metadata;
	}
	
	public static String getDateFormat(String date,String inFormate,String outFormat) {
		  SimpleDateFormat format1 = new SimpleDateFormat(inFormate);
		   SimpleDateFormat format2 = new SimpleDateFormat(outFormat);
		   Date convDate = null;
		   String finalDate="";
		try {
			convDate = format1.parse(date);
			finalDate=format2.format(convDate);
		} catch (ParseException e) {
			log.error("error occured!!",e);
		}
		return finalDate;
	}
	
	public static String detectDocTypeUsingDetector(MultipartFile file) 
			throws IOException {
		Detector detector = new DefaultDetector();
		Metadata metadata = new Metadata();
		TikaInputStream tikaStream = TikaInputStream.get(file.getInputStream());
		MediaType mediaType = detector.detect(tikaStream, metadata);
		return mediaType.toString();
	}
	
	public boolean validateFile(MultipartFile file) throws Exception{
		
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		/* Step 1: Retrieve upload information (file type + file content) */
		String fileType=detectDocTypeUsingDetector(file);

		// File content
		if((file == null) || file.isEmpty() || fileName.contains("..") || (file.getInputStream() == null))
			throw new FileValidationException(messageSource.getMessage("29", null, LocaleContextHolder.getLocale()));
		if(!contentTypes.contains(file.getContentType()))
			throw new FileValidationException(String.format(messageSource.getMessage("26", null, LocaleContextHolder.getLocale()),contentTypes));
		if(!file.getContentType().equals(fileType)) 
			throw new FileValidationException(messageSource.getMessage("28", null, LocaleContextHolder.getLocale()));
		if(fileName.split("\\.").length>2) 
			throw new FileValidationException(messageSource.getMessage("30", null, LocaleContextHolder.getLocale()));
		/*
		File tmpFile = null;
		Path tmpPath = null;

		// Write a temporary file with uploaded file
		tmpFile = File.createTempFile("uploaded-", null);
		tmpPath = tmpFile.toPath();
		long copiedBytesCount = Files.copy(file.getInputStream(), tmpPath, StandardCopyOption.REPLACE_EXISTING);
		if (copiedBytesCount != file.getSize()) {
			throw new FileValidationException(String.format("Error during stream copy to temporary disk (copied: %s / expected: %s !", copiedBytesCount, file.getSize()));
		}

		/* Step 2: Initialize a detector/sanitizer for the target file type and perform validation */
		boolean isSafe=true;

		// Instantiate the dedicated detector/sanitizer implementation and apply detection/sanitizing
		/*IdocumentDetector documentDetector;
		IdocumentSanitizer documentSanitizer;
		if (fileType.equals("application/pdf")) {
			documentDetector = new PdfDocumentDetectorImpl();
			isSafe = documentDetector.isSafe(tmpFile);
		}
		else if(fileType.equals("image/png") || fileType.equals("image/jpeg") ||
				fileType.equals("image/jpg") || fileType.equals("image/tiff") ) {
			documentSanitizer = new ImageDocumentSanitizerImpl();
			isSafe = documentSanitizer.madeSafe(tmpFile);
		}
		else if(fileType.equals("WORD")) {
		
			documentDetector = new WordDocumentDetectorImpl();
			isSafe = documentDetector.isSafe(tmpFile);
		}
		else if(fileType.equals("EXCEL")) {
			documentDetector = new ExcelDocumentDetectorImpl();
			isSafe = documentDetector.isSafe(tmpFile);
		}
		else if(fileType.equals("POWERPOINT")) {
			documentDetector = new PowerpointDocumentDetectorImpl();
			isSafe = documentDetector.isSafe(tmpFile);
		}
		else {
			throw new FileValidationException(messageSource.getMessage("28", null, LocaleContextHolder.getLocale()));
		}*/

		/* Step 3 : Take decision based on sfa status detected */
		// Take action is the file is not safe
		/*if (!isSafe) {
            log.warn("Detection of a unsafe file upload or cannot sanitize uploaded document !");
            // Remove temporary file
            safelyRemoveFile(tmpPath);
            
        }*/
		return isSafe;
	}
	
	/**
     * Utility methods to safely remove a file
     *
     * @param p file to remove
     */
    private static void safelyRemoveFile(Path p) {
        try {
            if (p != null) {
                // Remove temporary file
                if (!Files.deleteIfExists(p)) {
                    // If remove fail then overwrite content to sanitize it
                    Files.write(p, "-".getBytes("utf8"), StandardOpenOption.CREATE);
                }
            }
        } catch (Exception e) {
            log.warn("Cannot safely remove file !", e);
        }
    }

}

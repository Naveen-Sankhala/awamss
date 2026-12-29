package in.iaf.util;

import java.io.IOException;
import java.sql.Connection;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.HtmlExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleHtmlExporterConfiguration;
import net.sf.jasperreports.export.SimpleHtmlExporterOutput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsReportConfiguration;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

/**
 * @author Shubham Gupta
 *
 */

public class ReportUtil {
	
	private final static Logger logger = LoggerFactory.getLogger(ReportUtil.class);

	public static void generateReportInPDF(String jasper_filename, Map<String, Object> parameters,Connection conn,
			HttpServletResponse response) {
		try {
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();
			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);

			JasperExportManager.exportReportToPdfStream(jasperPrint, response.getOutputStream());
			response.setContentType("application/pdf");
			response.addHeader("Content-Disposition", "inline; filename="+jasper_filename+".pdf;");
		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}
	}
	
	public static void generateReportInXlsX(String jasper_filename, Map<String, Object> parameters, Connection conn,
			HttpServletResponse response) {
		try {
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();

			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);

			JRXlsxExporter exporter = new JRXlsxExporter();

			SimpleXlsxReportConfiguration reportConfigXLSX = new SimpleXlsxReportConfiguration();
			reportConfigXLSX.setOnePagePerSheet(true);
			reportConfigXLSX.setDetectCellType(true);
			reportConfigXLSX.setWhitePageBackground(false);
			reportConfigXLSX.setRemoveEmptySpaceBetweenRows(true);
			reportConfigXLSX.setRemoveEmptySpaceBetweenColumns(true);
			reportConfigXLSX.setSheetNames(new String[] { "sheet1","sheet2","sheet3" });

			exporter.setConfiguration(reportConfigXLSX);
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(response.getOutputStream()));
			response.setHeader("Content-Disposition", "attachment;filename="+ jasper_filename + ".xlsx");
			response.setContentType("application/octet-stream");
			exporter.exportReport();
			
		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}

	}
	
	public static void generateReportInXls(String jasper_filename, Map<String, Object> parameters,Connection conn,
			HttpServletResponse response) {
		try {
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();
			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);
			
			JRXlsExporter exporter = new JRXlsExporter();
			
			SimpleXlsReportConfiguration reportConfigXLS = new SimpleXlsxReportConfiguration();
			reportConfigXLS.setOnePagePerSheet(true);
			reportConfigXLS.setDetectCellType(true);
			reportConfigXLS.setWhitePageBackground(false);
			reportConfigXLS.setRemoveEmptySpaceBetweenRows(true);
			reportConfigXLS.setRemoveEmptySpaceBetweenColumns(true);
			reportConfigXLS.setSheetNames(new String[] { "sheet1","sheet2","sheet3" });
			
			exporter.setConfiguration(reportConfigXLS);
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(response.getOutputStream()));
			response.setHeader("Content-Disposition", "attachment;filename="+ jasper_filename + ".xls");
			response.setContentType("application/octet-stream");
			exporter.exportReport();
			
		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}

	}	
	
	public static void generateReportInWord(String jasper_filename, Map<String, Object> parameters,Connection conn,
			HttpServletResponse response){
		try{
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();

			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);

			JRDocxExporter exporter = new JRDocxExporter();
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(response.getOutputStream()));
			response.setHeader("Content-Disposition", "attachment;filename="+jasper_filename+".docx");
			response.setContentType("application/octet-stream");
			exporter.exportReport();

		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}

	}
	
	public static void generateReportInHtml(String jasper_filename, Map<String, Object> parameters,Connection conn,
			HttpServletResponse response){
		try{
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();

			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);

			HtmlExporter exporter = new HtmlExporter ();

			SimpleHtmlExporterConfiguration reportConfigHTML = new SimpleHtmlExporterConfiguration();
			reportConfigHTML.setHtmlHeader("IAF HTML Report Header");
			reportConfigHTML.setHtmlFooter("IAF HTML Report Footer");

			exporter.setConfiguration(reportConfigHTML);
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
			exporter.setExporterOutput(new SimpleHtmlExporterOutput(response.getOutputStream()));
			response.setHeader("Content-Disposition", "attachment;filename="+ jasper_filename + ".html");
			response.setContentType("application/octet-stream");
			exporter.exportReport();

		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}
	}
	
	public static void generateReportInXml(String jasper_filename, Map<String, Object> parameters,Connection conn,
			HttpServletResponse response){
		try {
			Resource resource = new ClassPathResource("/reports/"+ jasper_filename+ ".jasper");
			String sourceFileName=resource.getFile().getPath();

			JasperPrint jasperPrint = JasperFillManager.fillReport(sourceFileName, parameters, conn);
			
			JasperExportManager.exportReportToXmlStream(jasperPrint, response.getOutputStream());
			response.setContentType("application/xml");
			response.addHeader("Content-Disposition", "inline; filename="+jasper_filename+".xml;");
			
		}catch (IOException io) {
			logger.error(io.getMessage());
		}catch (JRException jr) {
			logger.error(jr.getMessage());
		}		
	}
	

}

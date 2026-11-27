package com.pccw.insight.is.util;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class InvSettlementUtil {
	
	

	public static String getISId(int num) {

		String numStr = String.format("%08d", num);
		String isId = "IS" + numStr;
		return isId;
	}
	
	public static String getCIId(int num) {

		String numStr = String.format("%08d", num);
		String isId = "CI" + numStr;
		return isId;
	}
	
	public static String getPRId(int num) {

		String numStr = String.format("%08d", num);
		String isId = "PR" + numStr;
		return isId;
	}

	public static String getTRId(int num) {

		String numStr = String.format("%08d", num);
		String isId = "CT" + numStr;
		return isId;
	}
	public static boolean emailCheck(String emailStr) {
		boolean isMatched =false;
		if(emailStr != null) {
			String check = "^([a-z0-9A-Z]+[-|\\.]?)+[a-z0-9A-Z]@([a-z0-9A-Z]+(-[a-z0-9A-Z]+)?\\.)+[a-zA-Z]{2,}$";  
			Pattern regex = Pattern.compile(check);  
			Matcher matcher = regex.matcher(emailStr);  
			isMatched = matcher.matches();  
		}
		 return isMatched; 		
	}
	
	public static void copyFiles(File source, File dest) throws IOException {
		Files.copy(source.toPath(), dest.toPath());
	}

	public static boolean createDir(String destDirName) {
		File dir = new File(destDirName);
		if (dir.exists()) {
			return false;
		}
		if (!destDirName.endsWith(File.separator)) {
			destDirName = destDirName + File.separator;
		}

		if (dir.mkdirs()) {
			return true;
		} else {
			return false;
		}
	}

	// encode file to String
	public static String getFileByteString(File file) throws Exception {
		InputStream in = new FileInputStream(file);
		long length = file.length();
		byte[] bytes = new byte[(int) length];
		int offset = 0;
		int numRead = 0;
		while (offset < bytes.length && (numRead = in.read(bytes, offset, bytes.length - offset)) >= 0) {
			offset += numRead;
		}

		in.close();
				
		String encodedFileString = Base64.getEncoder().encodeToString(bytes);
		return encodedFileString;
	}

	// decode string to file
	public static String saveFile(String uploadedFileString, String path, String fileName) throws Exception {
		java.util.Date date= new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		int month = cal.get(Calendar.MONTH)+1;
		int year = cal.get(Calendar.YEAR);
		Path fullPath = Paths.get(path + File.separator + year + File.separator + month);
		if (!Files.exists(fullPath)) {
			try {
                Files.createDirectories(fullPath);
            } catch (IOException e) {
                //fail to create directory
            }
		}
	
		String extension = FilenameUtils.getExtension(fileName);
		//String newFileName = DigestUtils.md5Hex(Long.toString(System.currentTimeMillis())) + FilenameUtils.EXTENSION_SEPARATOR + extension;
		String newFileName = Long.toString(System.currentTimeMillis()) + FilenameUtils.EXTENSION_SEPARATOR + extension;
		
		/*
		File file = new File(path + File.separator + year + File.separator + month + File.separator + fileName);
		
		    int count = 0;
			String name = fileName;
				while(file.exists()) {
					String[] filenameArray = fileName.split("\\.");
					count++;
					name = filenameArray[0] +"("+ count +")." + filenameArray[1];
					file = new File(path + File.separator + year + File.separator + month + File.separator + name);
				}
			fileName = name;
        */

		byte[] bytes = Base64.getEncoder().encode(uploadedFileString.getBytes());
		//FileOutputStream out = new FileOutputStream(path + File.separator + year + File.separator + month + File.separator + fileName);
		FileOutputStream out = new FileOutputStream(path + File.separator + year + File.separator + month + File.separator + newFileName);
		out.write(bytes);
		out.flush();
		out.close();
		
		//return year + File.separator + month + File.separator + fileName;
		return year + File.separator + month + File.separator + newFileName;
	}
/*
	public static String saveAttachment(String uploadedFileString, String path, String fileName) {
		System.out.println("save attachment, filename=" + fileName);
		
		if (StringUtils.isNotEmpty(uploadedFileString) && StringUtils.isNotEmpty(fileName)) {
			 String extension = FilenameUtils.getExtension(fileName);
			 String newFileName = DigestUtils.md5Hex(Long.toString(System.currentTimeMillis())) + FilenameUtils.EXTENSION_SEPARATOR + extension;
			 System.out.println("newFileName=" + newFileName);
			 Calendar cal = Calendar.getInstance();
			 String year = Integer.toString(cal.get(Calendar.YEAR));
			 String month = StringUtils.leftPad(Integer.toString(cal.get(Calendar.MONDAY) + 1), 2, "0");
			 String newFilePath = getAttachmentUploadFolderPrefix() + IOUtils.DIR_SEPARATOR + year + IOUtils.DIR_SEPARATOR + month;
			 File targetFolder = new File(getAttachmentUploadFolderPath() + IOUtils.DIR_SEPARATOR + newFilePath);
			 System.out.println("target folder=" + targetFolder.getAbsolutePath() + ", exists=" + targetFolder.exists());
			 if (!targetFolder.exists()) {
				 if (!targetFolder.mkdirs()) {
					 System.out.println("failed to create folder");
					 //throw new InsightException();
					// e.printStackTrace();
				 }
			 }
			 
			 File targetFile = new File(targetFolder, newFileName);
			 OutputStream output = null;
			 
			 try {
				 output = new FileOutputStream(targetFile);
				 String base64 = uploadedFileString;
				 if (base64 != null) {
					 //base64 = base64.replaceFirst("^data:","");
					 //base64 = base64.replaceFirst("^[^;]*;base64,?","");
					 byte[] decoded = Base64.decode(base64);
					 IOUtils.write(decoded, output);
					 
					 //eventLogVo.setAttachment(newFilePath + IOUtils.DIR_SEPARATOR + newFileName);
				 } else {
					 System.out.println("base64 is null");
					// throw new InsightException();
				 }
			 } catch (IOException e) {
				// System.out.println("failed to create file", e);
				 e.printStackTrace();
			 } finally {
				 IOUtils.closeQuietly(output);
			 }
		}		
		return "";
	}
	*/
	// input ID range, break down to array
	public static List<Integer> idArray(String invoiceID) {
		List<Integer> idArray = new ArrayList<Integer>();

		String[] invoiceIdQueryComponents = StringUtils.split(invoiceID, ",");
		
		for (String invoiceIdQueryComponent : invoiceIdQueryComponents) {
			
			if (invoiceIdQueryComponent.contains("-")) {
				String[] invoiceIdRangeComponents = StringUtils.split(invoiceIdQueryComponent, "-");
				if (invoiceIdRangeComponents.length == 2) {
					
					if (StringUtils.startsWith(invoiceIdRangeComponents[0].trim(), "IS")) {
						invoiceIdRangeComponents[0] = StringUtils.replace(invoiceIdRangeComponents[0].trim(), "IS", "");
					}
					
					if (StringUtils.startsWith(invoiceIdRangeComponents[1].trim(), "IS")) {
						invoiceIdRangeComponents[1] = StringUtils.replace(invoiceIdRangeComponents[1].trim(), "IS", "");
					}
					
					if (StringUtils.isNumeric(invoiceIdRangeComponents[0].trim()) && StringUtils.isNumeric(invoiceIdRangeComponents[1].trim())) {
						
						Integer number1 = Integer.parseInt(invoiceIdRangeComponents[0].trim());
						Integer number2 = Integer.parseInt(invoiceIdRangeComponents[1].trim());
						
						for(int i = number1; i <= number2 ; i++)
						{
							idArray.add(i);
						}
					}
					
				}
			} else {
				
				invoiceIdQueryComponent = invoiceIdQueryComponent.trim();
				
				if (StringUtils.startsWith(invoiceIdQueryComponent, "IS")) {
					invoiceIdQueryComponent = StringUtils.replace(invoiceIdQueryComponent, "IS", "");
				}
				
				if (StringUtils.isNumeric(invoiceIdQueryComponent)) {
					Integer invoiceIdNumber = Integer.parseInt(invoiceIdQueryComponent);
					idArray.add(invoiceIdNumber);
				}
				
			}
		}
		return idArray;
		
	}
	
	public static BigDecimal bigdecimalNullToZero(BigDecimal num) {
		if(num == null){
			return BigDecimal.ZERO;
		}else{
			return num;
		}
	}
	
	public static Double doubleNullToZero(Double num) {
		if(num == null){
			return new Double(0);
		}else{
			return num;
		}
	}
	
	public static String costItemId(String costItemId) {
		String transformedCostItemId = null;
		
		if (StringUtils.startsWith(costItemId, "CI")) {
			costItemId = StringUtils.replace(costItemId, "CI", "");
		}
		
		if (StringUtils.isNumeric(costItemId)) {
			transformedCostItemId = Integer.toString(Integer.parseInt(costItemId));
		}
		return transformedCostItemId;
		
		
	}
	
	public static String getDatabaseName(String code) {

		String codeStr = String.format("%03d", Integer.parseInt(code));
		String database = "BTN" + codeStr;
		return database;
	}
	
	 public static Date nextMonthFirstDate() {
	        Calendar calendar = Calendar.getInstance();
	        calendar.set(Calendar.DAY_OF_MONTH, 1);
	        calendar.add(Calendar.MONTH, 1);
	        return calendar.getTime();
	    }	
	    
	 public static String getDateString(Date date) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			return dateFormat.format(date);
	    }

}

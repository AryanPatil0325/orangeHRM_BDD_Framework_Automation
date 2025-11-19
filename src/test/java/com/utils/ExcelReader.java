package com.utils;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

//	public static String getCellData(String filename,String sheetname,int rowNum,int colNum) {
//		try {
//			FileInputStream file = new FileInputStream(filename);
//			Workbook workbook = new XSSFWorkbook(file);
//			Sheet sheet = workbook.getSheet(sheetname);
//			Row row = sheet.getRow(rowNum);
//			Cell cell = row.getCell(colNum);
//			
//			String cellData = cell.getStringCellValue();
//			workbook.close();
//			file.close();
//			return cellData;
//		}
//		catch(Exception e) {
//			throw new RuntimeException("Error in excel sheet "+e.getMessage());
//		}
//		
//	}
	
	
	public static Map<String,String> getcellData(String filename,String sheetname ,int rowIndex){
		Map<String,String> rowData = new HashMap<>();
		try {
			FileInputStream file = new FileInputStream(filename);
			Workbook workbook = new XSSFWorkbook(file);
			Sheet sheet = workbook.getSheet(sheetname);
			Row rowheader = sheet.getRow(0);
			Row dataRow = sheet.getRow(rowIndex);
			
			for(int i=0 ; i<rowheader.getLastCellNum();i++) {
				String key = rowheader.getCell(i).getStringCellValue();
				Cell cell = dataRow.getCell(i);
				String value = (cell==null)? "":cell.toString();
				rowData.put(key, value);
			}
		}
		catch(Exception e) {
			throw new RuntimeException("Error reading Excel file: " + e.getMessage());
		}
		return rowData;
	}
}

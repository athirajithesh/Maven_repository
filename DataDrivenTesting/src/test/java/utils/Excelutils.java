package utils;

import java.io.FileInputStream;
//import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {
	
	// ExcelFile----> WorkBook---->Sheet--->Row---> Cell
	private static Workbook workbook;
	private static Sheet sheet;
	private static String path = "src/test/resources/LoginData.xlsx";
	
	//Open excelsheet
	public static void openExcel(String sheetName) throws Exception {
		//FileInputStream --- reads bytes from the Excel file on disk.
		FileInputStream fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheetName);
	}
		 //Get last row number dynamically
		public static int getRowCount() {
		    	//getLastRowNum() is a method of the Sheet interface
		    	//Returns index of the last row with data
		        return sheet.getLastRowNum();
		    }
		     // get cell data as string
		   
		    public static String getCellData(int rowNum, int colNum) {
		        if (sheet == null) {
		            return " ";
		        }
	           //Fetches a specific row
		        Row row = sheet.getRow(rowNum);
		        if (row == null) {
		            return " ";
		        }
	           //Fetches a specific cell
		        Cell cell = row.getCell(colNum);
		        if (cell == null) {
		            return " ";
		        }
	          //Reads cell content as String
		        return cell.getStringCellValue();
		    }

		  //—-----------------------------Set Cell Data—-----------------------------
			 // Updates the Workbook object in JVM memory 
			 //This does not Save anything to .xlsx file
			    public static void setCellData(int row, int col, String value) {
			        Row r = sheet.getRow(row);
			        if (r.getCell(col) == null) {
			            r.createCell(col);
			        }
			        r.getCell(col).setCellValue(value);
			    }


			    //—------------------- Save and close Excel—--------------------------
			    public static void saveAndClose() throws Exception {
			    	//  FileOutputStream ---> Java Class for writing into a file
			        FileOutputStream fos = new FileOutputStream(path);
			        //commits those changes to the Excel file.
			        workbook.write(fos);
			        workbook.close();
			        fos.close();
			    }
	}






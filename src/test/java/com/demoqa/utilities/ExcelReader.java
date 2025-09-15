package com.demoqa.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;

public class ExcelReader {

	
	FileInputStream fi;
	Workbook workbook;
	Sheet sheet;
	
	public ExcelReader(String s,String name) throws EncryptedDocumentException, IOException {
		fi=new FileInputStream(s);
		workbook=WorkbookFactory.create(fi);
		sheet=workbook.getSheet(name);
		
	}
	
	
	public int getLastRow() {
		return sheet.getPhysicalNumberOfRows();
		
	}
	public int getLastCol() {
		Row row= sheet.getRow(0);
		return row.getLastCellNum();
	}
	public String getCellData(int r, int c) {
		Row row=sheet.getRow(r);
		Cell cell=row.getCell(c);
		
		DataFormatter df=new DataFormatter();
		return df.formatCellValue(cell);
	}
	
}

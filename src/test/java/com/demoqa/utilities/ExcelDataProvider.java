package com.demoqa.utilities;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

	@DataProvider(name="mydata")
	Object[][] readData() throws EncryptedDocumentException, IOException {
		ExcelReader read=new ExcelReader(".\\testData\\webTableData.xlsx","Sheet1");
		int row=read.getLastRow();
		int col=read.getLastCol();
		Object[][] data=new Object[row-1][col];
		
		for(int i=1;i<row;i++) {
			for(int j=0;j<col;j++) {
				data[i-1][j]=read.getCellData(i, j);
				
			}
		}
		return data;
		
	
	
	}
}

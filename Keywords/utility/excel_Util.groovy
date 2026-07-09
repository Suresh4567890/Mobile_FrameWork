package utility

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration

import generic_Functions.Excel_Utils


public class excel_Util {

	String projectDir = RunConfiguration.getProjectDir()+'/'


	@Keyword
	public int getRowCount(String ExcelFileName,String sheetName) {
		Excel_Utils obj=new Excel_Utils((projectDir )+ExcelFileName)

		obj.getRowCount(sheetName)
	}

	@Keyword
	public String getCellData_Using_colName_and_rowNum(String ExcelFileName,String sheetName, String colName, int rowNum) {
		Excel_Utils obj=new Excel_Utils((projectDir )+ExcelFileName)
		rowNum=rowNum+1;
		obj.getCellData(sheetName,colName,rowNum);
	}

	@Keyword
	public String getCellData_Using_Row_And_Cell_Value(String ExcelFileName, String sheetName, String colName, String rowName, String rowValue) {

		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)

		obj.getCellData(sheetName,colName,rowName,rowValue)
	}

	@Keyword
	public String getCellData_Using_colNum_and_rowNum(String ExcelFileName,String sheetName, int colNum, int rowNum) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		rowNum=rowNum+1
		obj.getCellData(sheetName,colNum,rowNum)
	}

	@Keyword
	public long getNumericCellData_Using_colName_And_rowNum(String ExcelFileName,String sheetName, String colName, int rowNum) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		rowNum=rowNum+1
		obj.getNumericCellData(sheetName,colName,rowNum)
	}

	@Keyword
	public long getNumericCellData_Using_Row_And_Cell_Value(String ExcelFileName,String sheetName, String colName, String rowName, String rowValue) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		obj.getNumericCellData(sheetName,colName,rowName,rowValue)
	}

	@Keyword
	public boolean setCellData_Using_colName_and_rowNum(String ExcelFileName,String sheetName, String colName, int rowNum, String data) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		rowNum=rowNum+1
		obj.setCellData(sheetName,colName,rowNum,data)
	}

	@Keyword
	public boolean setCellData_Using_Row_And_Cell_Value(String ExcelFileName,String sheetName,String rowName, String rowValue,String colName, String Writedata) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		obj.setCellData(sheetName,rowName,rowValue,colName,Writedata)
	}

	@Keyword
	public long getCellRowNum(String ExcelFileName,String sheetName, String colName, String cellValue) {
		Excel_Utils obj=new Excel_Utils((projectDir)+ExcelFileName)
		obj.getCellRowNum( sheetName,colName,cellValue)
	}
}




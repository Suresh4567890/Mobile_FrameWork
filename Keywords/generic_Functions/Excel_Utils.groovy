package generic_Functions

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import utility.excel_Util

import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFRow
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.ss.usermodel.Row
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.ss.usermodel.Sheet

//import org.apache.poi.hssf.usermodel.HSSFDateUtil
import java.util.Calendar



public class Excel_Utils {

	String path
	FileInputStream fis = null
	FileOutputStream fileOut = null
	XSSFWorkbook workbook = null
	XSSFSheet sheet = null
	XSSFRow row = null
	XSSFCell cell = null

	Excel_Utils(String path) {
		this.path = path
		try {
			fis = new FileInputStream(path)
			workbook = new XSSFWorkbook(fis)
			fis.close()
		} catch (Exception e) {
			e.printStackTrace()
		}
	}


	public int getRowCount(String sheetName) {
		int index = workbook.getSheetIndex(sheetName)
		if (index == -1) {
			return 0
		} else {
			sheet = workbook.getSheetAt(index)
			return sheet.getLastRowNum()
		}
	}


	public String getCellData(String sheetName, String colName, int rowNum) {
		try {
			if (rowNum <= 0) {
				return ""
			}

			def index = workbook.getSheetIndex(sheetName)
			def col_Num = -1
			if (index == -1) {
				return ""
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(0)
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i
				}
			}
			if (col_Num == -1) {
				return ""
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(rowNum - 1)
			if (row == null) {
				return ""
			}
			cell = row.getCell(col_Num)

			if (cell == null) {
				return ""
			}

			if (cell.getCellTypeEnum() == CellType.STRING) {
				return cell.getStringCellValue()
			} else if (cell.getCellTypeEnum() == CellType.NUMERIC || cell.getCellTypeEnum() == CellType.FORMULA)  {
				def cellText = String.valueOf(cell.getNumericCellValue())
				if (HSSFDateUtil.isCellDateFormatted(cell)) {
					double d = cell.getNumericCellValue()
					Calendar cal = Calendar.getInstance()
					cal.setTime(HSSFDateUtil.getJavaDate(d))
					cellText = (String.valueOf(cal.get(Calendar.YEAR))).substring(2)
					cellText = cal.get(Calendar.DAY_OF_MONTH) + "/" + cal.get(Calendar.MONTH) + 1 + "/" + cellText
				}

				return cellText
			} else if (cell.getCellTypeEnum().BLANK != null) {
				return ""
			} else {
				return String.valueOf(cell.getBooleanCellValue())
			}
		} catch (Exception e) {
			e.printStackTrace()
			return "row " + rowNum + " or column " + colName + " does not exist in xls"
		}
	}
	///////////////////////////////////////////




	public String getCellData(String sheetName, String colName, String rowName, String rowValue) {
		int rowNum=getCellRowNum(sheetName, rowName, rowValue)
		try {



			if (rowNum <= 0) {
				return ""
			}

			def index = workbook.getSheetIndex(sheetName)
			def col_Num = -1
			if (index == -1) {
				return ""
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(0)
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i
				}
			}
			if (col_Num == -1) {
				return ""
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(rowNum - 1)
			if (row == null) {
				return ""
			}
			cell = row.getCell(col_Num)

			if (cell == null) {
				return ""
			}

			if (cell.getCellTypeEnum() == CellType.STRING) {
				return cell.getStringCellValue()
			} else if (cell.getCellTypeEnum() == CellType.NUMERIC || cell.getCellTypeEnum() == CellType.FORMULA)  {
				def cellText = String.valueOf(cell.getNumericCellValue())
				if (HSSFDateUtil.isCellDateFormatted(cell)) {
					double d = cell.getNumericCellValue()
					Calendar cal = Calendar.getInstance()
					cal.setTime(HSSFDateUtil.getJavaDate(d))
					cellText = (String.valueOf(cal.get(Calendar.YEAR))).substring(2)
					cellText = cal.get(Calendar.DAY_OF_MONTH) + "/" + cal.get(Calendar.MONTH) + 1 + "/" + cellText
				}

				return cellText
			} else if (cell.getCellTypeEnum().BLANK != null) {
				return ""
			} else {
				return String.valueOf(cell.getBooleanCellValue())
			}
		} catch (Exception e) {
			e.printStackTrace()
			return "row " + rowNum + " or column " + colName + " does not exist in xls"
		}
	}

	//////////////////////////////////////////////
	// returns the data from a cell

	public String getCellData(String sheetName, int colNum, int rowNum) {
		try {
			if (rowNum <= 0) {
				return ""
			}

			def index = workbook.getSheetIndex(sheetName)
			if (index == -1) {
				return ""
			}

			def sheet = workbook.getSheetAt(index)
			def row = sheet.getRow(rowNum - 1)
			if (row == null) {
				return ""
			}

			def cell = row.getCell(colNum)
			if (cell == null) {
				return ""
			}

			if (cell.getCellTypeEnum() == CellType.STRING) {
				return cell.getStringCellValue()
			} else if ((cell.getCellTypeEnum() == CellType.NUMERIC) || (cell.getCellTypeEnum() == CellType.FORMULA)) {
				String cellText = String.valueOf(cell.getNumericCellValue())

				if (HSSFDateUtil.isCellDateFormatted(cell)) {
					double d = cell.getNumericCellValue()
					Calendar cal = Calendar.getInstance()
					cal.setTime(HSSFDateUtil.getJavaDate(d))
					cellText = (String.valueOf(cal.get(Calendar.YEAR))).substring(2)
					cellText = cal.get(Calendar.MONTH) + 1 + "/" + cal.get(Calendar.DAY_OF_MONTH) + "/" + cellText
				}

				return cellText
			} else if (cell.getCellTypeEnum().BLANK != null) {
				return ""
			} else {
				return String.valueOf(cell.getBooleanCellValue())
			}
		} catch (Exception e) {
			e.printStackTrace()
			return "row " + rowNum + " or column " + colNum + " does not exist in xls"
		}
	}



	//////////////////////////////////////

	public long getNumericCellData(String sheetName, String colName, int rowNum) {
		try {
			if (rowNum <= 0) {
				return 0
			}

			int index = workbook.getSheetIndex(sheetName)
			int col_Num = -1
			if (index == -1) {
				return 0
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(0)
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i
				}
			}
			if (col_Num == -1) {
				return 0
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(rowNum - 1)
			if (row == null) {
				return 0
			}
			cell = row.getCell(col_Num)

			if (cell == null) {
				return 0
			}

			if (cell.getCellTypeEnum() == CellType.NUMERIC || cell.getCellTypeEnum() == CellType.FORMULA)  {
				if (HSSFDateUtil.isCellDateFormatted(cell)) {
					double d = cell.getNumericCellValue()
					Calendar cal = Calendar.getInstance()
					cal.setTime(HSSFDateUtil.getJavaDate(d))
					return cal.getTimeInMillis()
				} else {
					return cell.getNumericCellValue().toLong()
				}
			} else if (cell.getCellTypeEnum().BLANK != null) {
				return 0
			} else {
				return cell.getBooleanCellValue() ? 1 : 0
			}
		} catch (Exception e) {
			e.printStackTrace()
			return 0
		}
	}
	//second
	///////////////////////////////////////////

	public long getNumericCellData(String sheetName, String colName, String rowName, String rowValue) {

		int rowNum=getCellRowNum(sheetName, rowName, rowValue)

		try {

			if (rowNum <= 0) {
				return 0
			}

			int index = workbook.getSheetIndex(sheetName)
			int col_Num = -1
			if (index == -1) {
				return 0
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(0)
			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equals(colName.trim())) {
					col_Num = i
				}
			}
			if (col_Num == -1) {
				return 0
			}

			sheet = workbook.getSheetAt(index)
			row = sheet.getRow(rowNum - 1)
			if (row == null) {
				return 0
			}
			cell = row.getCell(col_Num)

			if (cell == null) {
				return 0
			}

			if (cell.getCellTypeEnum() == CellType.NUMERIC || cell.getCellTypeEnum() == CellType.FORMULA)  {
				if (HSSFDateUtil.isCellDateFormatted(cell)) {
					double d = cell.getNumericCellValue()
					Calendar cal = Calendar.getInstance()
					cal.setTime(HSSFDateUtil.getJavaDate(d))
					return cal.getTimeInMillis()
				} else {
					return cell.getNumericCellValue().toLong()
				}
			} else if (cell.getCellTypeEnum().BLANK != null) {
				return 0
			} else {
				return cell.getBooleanCellValue() ? 1 : 0
			}
		} catch (Exception e) {
			e.printStackTrace()
			return 0
		}
	}
	///////////////////////////////////////

	// returns true if data is set successfully else false

	public boolean setCellData(String sheetName, String colName, int rowNum, String data) {
		try {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);

			if (rowNum <= 0)
				return false;

			int index = workbook.getSheetIndex(sheetName);
			int colNum = -1;
			if (index == -1)
				return false;

			sheet = workbook.getSheetAt(index);

			row = sheet.getRow(0);
			for (int i = 0; i < row.getLastCellNum(); i++) {
				// System.out.println(row.getCell(i).getStringCellValue().trim());
				if (row.getCell(i).getStringCellValue().trim().equals(colName))
					colNum = i;
			}
			if (colNum == -1)
				return false;

			sheet.autoSizeColumn(colNum);
			row = sheet.getRow(rowNum - 1);
			if (row == null)
				row = sheet.createRow(rowNum - 1);

			cell = row.getCell(colNum);
			if (cell == null)
				cell = row.createCell(colNum);

			cell.setCellValue(data);

			fileOut = new FileOutputStream(path);

			workbook.write(fileOut);

			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	///////////////

	/**
	 * Sheet Name
	 * RowName
	 * RowValue
	 * ColName
	 * Writedata
	 * 
	 */

	public boolean setCellData(String sheetName,String rowName, String rowValue,String colName, String Writedata) {

		int rowNum=getCellRowNum(sheetName, rowName, rowValue)

		try {

			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);

			if (rowNum <= 0)
				return false;

			int index = workbook.getSheetIndex(sheetName);
			int colNum = -1;
			if (index == -1)
				return false;

			sheet = workbook.getSheetAt(index);

			row = sheet.getRow(0);
			for (int i = 0; i < row.getLastCellNum(); i++) {

				if (row.getCell(i).getStringCellValue().trim().equals(colName))
					colNum = i;
			}
			if (colNum == -1)
				return false;

			sheet.autoSizeColumn(colNum);
			row = sheet.getRow(rowNum - 1);
			if (row == null)
				row = sheet.createRow(rowNum - 1);

			cell = row.getCell(colNum);
			if (cell == null)
				cell = row.createCell(colNum);

			cell.setCellValue(Writedata);

			fileOut = new FileOutputStream(path);

			workbook.write(fileOut);

			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public long getCellRowNum(String sheetName, String colName, String cellValue) {
		try {
			long rowCount = getRowCount(sheetName);
			for (int i = 2; i <= rowCount; i++) {
				String cellData = getCellData(sheetName, colName, i);
				if (cellData.equalsIgnoreCase(cellValue)) {
					return i;
				}
			}
			return -1;
		} catch (Exception e) {
			e.printStackTrace();
			return -1;
		}
	}
}

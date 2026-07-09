package data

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

import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.*

import internal.GlobalVariable

public class WriteData {

	@Keyword
	public void writeStringToExcel(String filePath, String sheetName, int rowNum, int cellNum, String value) {

		try {
			FileInputStream fis = new FileInputStream(new File(filePath))
			XSSFWorkbook workbook = new XSSFWorkbook(fis)
			XSSFSheet sheet = workbook.getSheet(sheetName)

			if (sheet == null) {
				sheet = workbook.createSheet(sheetName)
			}

			XSSFRow row = sheet.getRow(rowNum)
			if (row == null) {
				row = sheet.createRow(rowNum)
			}

			XSSFCell cell = row.getCell(cellNum, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
			cell.setCellValue(value)

			FileOutputStream fos = new FileOutputStream(new File(filePath))
			workbook.write(fos)

			fos.close()
			workbook.close()
		} catch (Exception e) {
			e.printStackTrace()
		}
	}
}

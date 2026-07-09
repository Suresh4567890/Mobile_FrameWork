package utility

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

import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook


class WriteExcel_ClmnName {

	/**
	 * Read a cell value by column name and row number
	 */
	@Keyword
	def getCellValue(String filePath, String sheetName, String columnName, int rowNumber) {

		FileInputStream fis = new FileInputStream(filePath)
		Workbook workbook = new XSSFWorkbook(fis)

		Sheet sheet = workbook.getSheet(sheetName.trim())

		if (sheet == null) {
			workbook.close()
			throw new Exception("Sheet '${sheetName}' not found")
		}

		// Header row
		Row headerRow = sheet.getRow(0)

		int columnNumber = -1

		for (Cell cell : headerRow) {
			if (cell.toString().trim().equalsIgnoreCase(columnName.trim())) {
				columnNumber = cell.getColumnIndex()
				break
			}
		}

		if (columnNumber == -1) {
			workbook.close()
			throw new Exception("Column '${columnName}' not found in sheet '${sheetName}'")
		}

		Row row = sheet.getRow(rowNumber - 1)

		if (row == null) {
			workbook.close()
			return null
		}

		Cell cell = row.getCell(columnNumber)

		def value = cell ? cell.toString() : null

		workbook.close()
		fis.close()

		return value
	}

	/**
	 * Write a value to a cell by column name and row number
	 */
	@Keyword
	def setCellValue(String filePath,
			String sheetName,
			String columnName,
			int rowNumber,
			String value) {

		FileInputStream fis = new FileInputStream(filePath)
		Workbook workbook = new XSSFWorkbook(fis)

		Sheet sheet = workbook.getSheet(sheetName.trim())

		if (sheet == null) {
			workbook.close()
			throw new Exception("Sheet '${sheetName}' not found")
		}

		// Header row
		Row headerRow = sheet.getRow(0)

		int columnNumber = -1

		for (Cell cell : headerRow) {
			if (cell.toString().trim().equalsIgnoreCase(columnName.trim())) {
				columnNumber = cell.getColumnIndex()
				break
			}
		}

		if (columnNumber == -1) {
			workbook.close()
			throw new Exception("Column '${columnName}' not found in sheet '${sheetName}'")
		}

		Row row = sheet.getRow(rowNumber - 1)

		if (row == null) {
			row = sheet.createRow(rowNumber - 1)
		}

		Cell cell = row.getCell(columnNumber)

		if (cell == null) {
			cell = row.createCell(columnNumber)
		}

		cell.setCellValue(value)

		fis.close()

		FileOutputStream fos = new FileOutputStream(filePath)
		workbook.write(fos)

		fos.close()
		workbook.close()
	}
}

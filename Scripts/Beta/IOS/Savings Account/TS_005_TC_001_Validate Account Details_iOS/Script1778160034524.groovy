import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

WebUI.callTestCase(findTestCase('Beta/Finacle/Maker_Login'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String ibanNumberfromExcel = findTestData('SA E2E_TestData').getValue('IBAN Number', 1)

WebUI.delay(2)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/select_solution'), 30, 
    FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByLabel(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/select_solution'), findTestData(
        'SA E2E_TestData').getValue('Finacle Solution', 5), true)

WebUI.waitForAlert(30)

WebUI.acceptAlert()

WebUI.delay(3)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), 30)

WebUI.setText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), findTestData('SA E2E_TestData').getValue(
        'Finacle Search Menu', 5))

WebUI.delay(2)

WebUI.sendKeys(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), Keys.chord(Keys.ENTER))

WebUI.delay(3)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_input Account NUmber'), 
    30)

WebUI.setText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_input Account NUmber'), findTestData(
        'SA E2E_TestData').getValue('Account Number', 1))

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'), 0)

WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'))

WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_get IBAN Number'), 
    30)

def ibanNumber = WebUI.getText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_get IBAN Number'))

println('iban nummber from ui : ' + ibanNumber)

String cleanIban = ibanNumber.trim().replaceAll('[^A-Z0-9]', '')

println('Clean IBAN: ' + cleanIban)

CustomKeywords.'data.Validation.validate'(cleanIban, ibanNumberfromExcel)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 5, 5, cleanIban)

WebUI.takeScreenshot()

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Logout icon'), 30)

WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Logout icon'))

WebUI.waitForAlert(30)

WebUI.acceptAlert()


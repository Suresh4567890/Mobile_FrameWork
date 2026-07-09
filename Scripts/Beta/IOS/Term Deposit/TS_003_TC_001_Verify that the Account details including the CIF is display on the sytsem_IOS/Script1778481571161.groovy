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

def IBAN_AccFull = findTestData('TermDeposit').getValue('IBAN', 1)

println('iban nummber from ui : ' + IBAN_AccFull)

String IBAN_Acc = IBAN_AccFull.trim().replaceAll('[^A-Z0-9]', '')

println('IBAN_Acc: ' + IBAN_Acc)

// ================= DERIVE ACCOUNT NUMBER FROM IBAN =================
String cleanIban = IBAN_Acc.trim().replaceAll('[^A-Za-z0-9]', '').toUpperCase()

println('Clean IBAN after removing whitespace: ' + cleanIban)

println('Clean IBAN length: ' + cleanIban.length())

String accountNumber = cleanIban.substring(7)

println('Account Number: ' + accountNumber)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 5, 1, accountNumber)

WebUI.delay(2)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/select_solution'), 30, 
    FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByLabel(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/select_solution'), findTestData(
        'TermDeposit').getValue('Finacle Solution', 5), true)

WebUI.waitForAlert(30)

WebUI.acceptAlert()

WebUI.delay(3)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), 30)

WebUI.setText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), findTestData('TermDeposit').getValue(
        'Finacle Search Menu', 5))

WebUI.delay(2)

WebUI.sendKeys(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_search Menu'), Keys.chord(Keys.ENTER))

WebUI.delay(3)

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_input Account NUmber'), 
    30)

//WebUI.setText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_input Account NUmber'), findTestData(
//        'SA E2E_TestData').getValue('Account Number', 1))
WebUI.setText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_input Account NUmber'), findTestData(
        'TermDeposit').getValue('IBAN', 5))

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'), 30)

WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'))

not_run: WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Go'))

WebUI.sendKeys(null, Keys.chord(Keys.ESCAPE))

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_get IBAN Number'), 
    30)

def ibanNumber = WebUI.getText(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/txt_get IBAN Number'))

println('iban nummber from ui : ' + ibanNumber)

String cleanIban_UI = ibanNumber.trim().replaceAll('[^A-Z0-9]', '')

println('Clean IBAN: ' + cleanIban_UI)

CustomKeywords.'data.Validation.validate1'(cleanIban, IBAN_Acc)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 5, 5, cleanIban_UI)

WebUI.takeScreenshot()

WebUI.waitForElementPresent(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Logout icon'), 30)

WebUI.click(findTestObject('Object Repository/Beta/Finacle/Pages/Inquire Account/btn_Logout icon'))

WebUI.waitForAlert(30)

WebUI.acceptAlert()


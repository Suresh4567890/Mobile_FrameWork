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
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.chrome.ChromeDriver as ChromeDriver


WebUI.openBrowser('')

WebUI.maximizeWindow()

ChromeOptions options = new ChromeOptions()

options.addArguments(GlobalVariable.link)

options.addArguments('--start-maximized')

// Start Chrome with APP mode (NO address bar)
WebDriver driver = new ChromeDriver(options)

// Attach driver to Katalon
DriverFactory.changeWebDriver(driver)

WebUI.delay(3)

//WebUI.navigateToUrl(GlobalVariable.url 1od_url)
WebUI.waitForElementPresent(findTestObject('Beta/Finacle/Home/txt_username'), 30)

WebUI.setText(findTestObject('Beta/Finacle/Home/txt_username'), GlobalVariable.finacle_username)

WebUI.waitForElementPresent(findTestObject('Beta/Finacle/Home/txt_password'), 30)

WebUI.setEncryptedText(findTestObject('Beta/Finacle/Home/txt_password'), GlobalVariable.finacle_password)

WebUI.takeScreenshot()

WebUI.waitForElementPresent(findTestObject('Beta/Finacle/Home/btn_Login'), 30)

WebUI.click(findTestObject('Beta/Finacle/Home/btn_Login'))

WebUI.delay(3)

def validation = WebUI.getText(findTestObject('Object Repository/Beta/Finacle/Menu/txt_validate success login'))

println('user details : ' + validation)

CustomKeywords.'data.Validation.validate1'(validation, GlobalVariable.finacle_username)


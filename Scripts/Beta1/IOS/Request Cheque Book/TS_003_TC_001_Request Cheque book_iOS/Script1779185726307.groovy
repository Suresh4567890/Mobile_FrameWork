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
import io.appium.java_client.ios.IOSDriver as IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import org.openqa.selenium.interactions.PointerInput as PointerInput
import org.openqa.selenium.interactions.Sequence as Sequence
import org.openqa.selenium.interactions.Pause as Pause
import java.time.Duration as Duration

not_run: Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String username = GlobalVariable.username

String password = GlobalVariable.password

String Account = findTestData('Beta1_Request Cheque book').getValue('Account Type', 1)

String DeliveryMethod = findTestData('Beta1_Request Cheque book').getValue('Delivery Method', 1)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

String ValidateRqCheque = Mobile.getText(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

CustomKeywords.'data.Validation.validate1'(ValidateRqCheque, 'Request cheque book')

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request New ChequeBook'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request New ChequeBook'), 30)

String Validate_CurrentAccnt = Mobile.getText(findTestObject('Beta1/IOS/Request Cheque Book/Validate_CurrentAccount'), 30)

CustomKeywords.'data.Validation.validate1'(Validate_CurrentAccnt, 'Current account')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Arrow to select Account'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Arrow to select Account'), 30)

not_run: Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_SelectAccount'), 30)

WebUI.delay(3)

not_run: Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_SelectAccount'), 10)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_SelectAccount1'), 10)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/select_DeliveryMethod'), 30)

WebUI.delay(3)

not_run: Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/select_DeliveryMethod', [('DeliveryMethod') : DeliveryMethod]), 
    10)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Confirm'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/txt_input_first password'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/txt_input_first password'), 30)

Mobile.delay(1)

// Type password using sendKeys
for (char c : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.delay(2)

String FinalValidation = Mobile.getText(findTestObject('Beta1/IOS/Request Cheque Book/Validat_ChequeBookCreation'), 30)

CustomKeywords.'data.Validation.validate1'(FinalValidation, 'Cheque book request has been processed')




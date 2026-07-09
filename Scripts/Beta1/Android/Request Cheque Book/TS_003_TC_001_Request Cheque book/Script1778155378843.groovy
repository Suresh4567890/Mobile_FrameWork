import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

not_run: Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String username = GlobalVariable.username

String password = GlobalVariable.password

String Account = findTestData('Beta1_Request Cheque book').getValue('Account Type', 1)

String DeliveryMethod = findTestData('Beta1_Request Cheque book').getValue('Delivery Method', 1)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

String ValidateRqCheque = Mobile.getText(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

CustomKeywords.'data.Validation.validate1'(ValidateRqCheque, 'Request cheque book')

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Request New ChequeBook'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Request New ChequeBook'), 30)

String Validate_CurrentAccnt = Mobile.getText(findTestObject('Beta1/Android/Request Cheque Book/Validate_CurrentAccount'), 
    30)

CustomKeywords.'data.Validation.validate1'(Validate_CurrentAccnt, 'Current account')

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Arrow to select Account'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Arrow to select Account'), 30)

not_run: Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_SelectAccount'), 30)

WebUI.delay(3)

//Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_SelectAccount'), 30)
Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_SelectAccount', [('Account') : Account]), 10)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/select_DeliveryMethod'), 30)

WebUI.delay(3)

not_run: Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/select_DeliveryMethod', [('DeliveryMethod') : DeliveryMethod]), 
    10)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/txt_input_first password'), 30)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.delay(3)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String FinalValidation = Mobile.getText(findTestObject('Beta1/Android/Request Cheque Book/Validat_ChequeBookCreation'), 
    30)

CustomKeywords.'data.Validation.validate1'(FinalValidation, 'Cheque book request has been processed')




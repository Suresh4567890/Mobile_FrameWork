import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

not_run: Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ================= WAIT =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)

// ================= TEST DATA =================
String password = GlobalVariable.password

String currency = findTestData('SA E2E_TestData').getValue('Currency', 2)

// ================= NICKNAME =================
String originalNickname = findTestData('SA E2E_TestData').getValue('Nickname', 2)

String baseNickname = originalNickname.replaceAll('\\d', '')

String randomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + randomDigits

println('Generated Nickname: ' + inputNickname)

// ================= NAVIGATION =================
Mobile.tap(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 30)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.scrollToText('Open now')

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_open New Savings Account'), 30)

// ================= CURRENCY =================
String currencyCode = currency.replaceAll('.*\\((.*)\\)', '$1')

TestObject currencyObj = findTestObject('Beta/Android/Pages/Savings Account Open/txt_currency_dynamic', [('currency') : currencyCode])

boolean found = false

for (int i = 0; i < 5; i++) {
    if (Mobile.waitForElementPresent(currencyObj, 3, FailureHandling.OPTIONAL)) {
        found = true

        break
    }
    
    Mobile.swipe(500, 1500, 500, 500)
}

if (found) {
    Mobile.tap(currencyObj, 10)

    Mobile.comment('Selected currency: ' + currency)
} else {
    KeywordUtil.markFailed('Currency not found: ' + currency)
}

// ================= ENTER NICKNAME =================
TestObject nicknameField = findTestObject('Beta/Android/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(nicknameField, 10)

Mobile.delay(2)

for (int j = 0; j < inputNickname.length(); j++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(inputNickname.charAt(j))])

    Thread.sleep(300)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard hidden: ' + e.getMessage())
} 

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 2, 3, inputNickname)

// ================= SUBMIT =================
Mobile.delay(2)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/link_terms and condition'), 
    30)

not_run: Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.delay(3)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/link_Key Facts Statement'), 
    30)

not_run: Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 30)

Mobile.takeScreenshot()

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

// ================= REVIEW SCREEN =================
if (!(Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_verify_Review Details'), 
    15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Not navigated to Review Screen')
}

// Validate nickname on review screen
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Nick Name'), 30)

String validateNickname = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Nick Name'), 
    30)

println('Nickname from review: ' + validateNickname)

CustomKeywords.'data.Validation.validate'(validateNickname, inputNickname)

// Validate amount on review screen — should be 0.00 for zero balance
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate input Amount'), 30)

String validateinputAmount = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate input Amount'), 
    30)

Mobile.takeScreenshot()

println('Amount from review: ' + validateinputAmount)

String cleanAmount = validateinputAmount.replaceAll('[^0-9.]', '')

double uiAmount = (cleanAmount == null) || cleanAmount.isEmpty() ? 0.0 : Double.parseDouble(cleanAmount)

println(('UI Amount: ' + uiAmount) + ' | Expected: 0.0')

if (uiAmount == 0.0) {
    println('Amount confirmed as zero balance')
} else {
    KeywordUtil.markFailed('Expected zero balance but got: ' + uiAmount)
}

Mobile.takeScreenshot()

// ================= CONFIRM =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.delay(3)

// ================= PASSCODE =================
if (!(Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_verify passcode screen'), 
    15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Passcode popup not appeared')
}

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_first passcode digit Textbox'), 30)

Mobile.delay(3)

for (int p = 0; p < password.length(); p++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(p))])

    Thread.sleep(500)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard hidden: ' + e.getMessage())
} 

Mobile.delay(3)

// ================= SUCCESS MESSAGE =================
if (!(Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate_success msg'), 15, 
    FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Success message not appeared')
}

String successMsg = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate_success msg'), 30)

CustomKeywords.'data.Validation.validate1'(successMsg, 'has been created successfully')

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 30)




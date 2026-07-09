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
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// ================= LOGIN =================
not_run: Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ================= WAIT =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 60)

// ================= TEST DATA =================
String password = GlobalVariable.password

String currency = findTestData('SA E2E_TestData').getValue('Currency', 2)

// ================= DYNAMIC NICKNAME =================
String originalNickname = findTestData('SA E2E_TestData').getValue('Nickname', 2)

String baseNickname = originalNickname.replaceAll('\\d', '')

String randomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + randomDigits

println('Generated Nickname: ' + inputNickname)

String scrollText = 'Open now'

// ================= NAVIGATION =================
Mobile.tap(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 30)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.scrollToText(scrollText)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_open New Savings Account'), 30)

// ================= CURRENCY =================
Map<String, String> currencyMap = [('AED') : 'UAE Dirham (AED)', ('USD') : 'US Dollar (USD)', ('EUR') : 'Euro (EUR)', ('GBP') : 'British Pound (GBP)']

String currencyCode = currencyMap.containsKey(currency.trim()) ? currencyMap[currency.trim()] : currency.trim()

println('Currency label to search: ' + currencyCode)

TestObject currencyObj = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_currency_dynamic', [('currency') : currencyCode])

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
TestObject nicknameField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(nicknameField, 10)

Mobile.delay(2)

for (char j : inputNickname.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(j))

    Thread.sleep(200)
}

Mobile.delay(1)

// ================= DISMISS KEYBOARD =================
TestObject doneBtn = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done')

if (Mobile.waitForElementPresent(doneBtn, 3, FailureHandling.OPTIONAL)) {
    // Done button visible - tap it
    Mobile.tap(doneBtn, 5)

    println('Keyboard dismissed via Done button') // Done button not found - fallback tap outside
} else {
    try {
        driver.executeScript('mobile: tap', [('x') : 200, ('y') : 100])

        println('Keyboard dismissed via tap outside')
    }
    catch (Exception e) {
        println('Keyboard dismiss fallback failed: ' + e.getMessage())
    } 
}

Mobile.delay(1)

//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_random click'), 30)
//Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_random click'), 30)
Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 2, 3, inputNickname)

// ================= FINAL ACTIONS =================
Mobile.delay(2)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.delay(3)

not_run: Mobile.delay(3)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 
    30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 30)

Mobile.delay(2)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

// ================= REVIEW SCREEN VALIDATION =================
TestObject verifyReviewDetailsScreenExist = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_verify_Review Details')

if (!(Mobile.waitForElementPresent(verifyReviewDetailsScreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('The screen is not navigated to the Review Screen')
}

// Validate Nickname
TestObject nickNameObj = new TestObject('txt_validate Nick Name')

nickNameObj.addProperty('name', ConditionType.EQUALS, 'send_money_transactions_empty_state_opening_saving_confirm_body_text_024')

Mobile.waitForElementPresent(nickNameObj, 30)

String validateNickname = Mobile.getText(nickNameObj, 30)

println('Captured nickname from review screen: ' + validateNickname)

CustomKeywords.'data.Validation.validate'(validateNickname, inputNickname)

// Validate amount on review screen — should be 0.00 for zero balance
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 30)

String validateinputAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 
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
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.delay(3)

// ================= PASSCODE =================
TestObject verifypasscodescreenExist = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_verify passcode screen')

if (!(Mobile.waitForElementPresent(verifypasscodescreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('passcode entering popup is not appeared')
}

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_first passcode digit Textbox'), 30)

Mobile.delay(3)

for (char p : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(p))

    Thread.sleep(200)
}

Mobile.delay(1)

// ================= DISMISS KEYBOARD =================
TestObject passworddoneBtn = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done')

if (Mobile.waitForElementPresent(passworddoneBtn, 3, FailureHandling.OPTIONAL)) {
    // Done button visible - tap it
    Mobile.tap(passworddoneBtn, 5)

    println('Keyboard dismissed via Done button') // Done button not found - fallback tap outside
} else {
    try {
        driver.executeScript('mobile: tap', [('x') : 200, ('y') : 100])

        println('Keyboard dismissed via tap outside')
    }
    catch (Exception e) {
        println('Keyboard dismiss fallback failed: ' + e.getMessage())
    } 
}

Mobile.delay(3)

// ================= SUCCESS VALIDATION =================
TestObject verifySuccessMsg = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg')

if (!(Mobile.waitForElementPresent(verifySuccessMsg, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Savings Account has been created successfully message is not appeared')
}

String successMsg = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg'), 30)

CustomKeywords.'data.Validation.validate1'(successMsg, 'has been created successfully')

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_cheques book request'), 30)


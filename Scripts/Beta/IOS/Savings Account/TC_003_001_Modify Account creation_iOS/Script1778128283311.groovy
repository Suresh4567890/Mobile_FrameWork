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
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.testobject.ObjectRepository as ObjectRepository

// ================= LOGIN =================
//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
not_run: Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ================= WAIT =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 60)

// ================= TEST DATA =================
String password = GlobalVariable.password

String currency = findTestData('SA E2E_TestData').getValue('Currency', 3)

// ================= DYNAMIC AMOUNT =================
String amountFromExcel = findTestData('SA E2E_TestData').getValue('Amount', 3)

double amount = Double.parseDouble(amountFromExcel)

// FIX 1: Java-style cast instead of Groovy 'as' inside String.valueOf()
String inputAmount = String.valueOf(((amount) as int))

println('Generated Amount: ' + inputAmount)

double updatedAmount = amount + 3

// ================= DYNAMIC NICKNAME =================
String originalNickname = findTestData('SA E2E_TestData').getValue('Nickname', 3)

// Remove digits if already present
String baseNickname = originalNickname.replaceAll('\\d', '')

// Generate random nickname for every account opening, random 4-digit number
String randomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + randomDigits

println('Generated Nickname: ' + inputNickname)

String scrollText = 'Open now'

// ================= DYNAMIC MODIFY NICKNAME =================
// Generate random nickname for modification — different from original nickname
String modifyBaseNickname = 'Hari'

String modifyRandomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String modifyNewNickName = modifyBaseNickname + modifyRandomDigits

println('Generated Modify Nickname: ' + modifyNewNickName)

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

// ================= ACCOUNT VALIDATION + MAX TRACK =================
TestObject popupBtn = findTestObject('Beta/IOS/Pages/Savings Account Open/btn_default account change')

double maxBalance = -1

int bestIndex = -1

int i = 0

int maxAccounts = 50

while (i < maxAccounts) {
    println(('------ Checking Account Index: ' + i) + ' ------')

    if (Mobile.waitForElementPresent(popupBtn, 5, FailureHandling.OPTIONAL)) {
        Mobile.tap(popupBtn, 10)
    } else {
        KeywordUtil.markFailed('Popup button not found')
    }
    
    Mobile.delay(1)

    String resId = 'send_money_transactions_empty_state_select_principal_overlay_view_015_' + i

    TestObject account = new TestObject()

    account.addProperty('name', ConditionType.EQUALS, resId)

    boolean isPresent = Mobile.waitForElementPresent(account, 5, FailureHandling.OPTIONAL)

    if (!(isPresent)) {
        println('No more accounts found. Total checked: ' + i)

        driver.executeScript('mobile: tap', [('x') : 500, ('y') : 300])

        break
    }
    
    Mobile.tap(account, 10)

    Mobile.delay(1)

    TestObject balanceObj = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_balance')

    Mobile.waitForElementPresent(balanceObj, 10)

    String balanceText = Mobile.getText(balanceObj, 10)

    println('Balance Text: ' + balanceText)

    String cleanBalance = balanceText.replaceAll('[^0-9.]', '')

    if ((cleanBalance == null) || cleanBalance.trim().isEmpty()) {
        KeywordUtil.markFailed('Invalid balance at index: ' + i)
    }
    
    double balance = Double.parseDouble(cleanBalance)

    println('Parsed Balance: ' + balance)

    if (balance > maxBalance) {
        maxBalance = balance

        bestIndex = i
    }
    
    i++
}

// ================= FINAL SELECTION =================
println((('Highest Balance: ' + maxBalance) + ' at index: ') + bestIndex)

if (bestIndex == -1) {
    KeywordUtil.markFailed('No valid accounts found')
}

Mobile.tap(popupBtn, 10)

Mobile.delay(1)

String bestResId = 'send_money_transactions_empty_state_select_principal_overlay_view_015_' + bestIndex

TestObject bestAccount = new TestObject()

bestAccount.addProperty('name', ConditionType.EQUALS, bestResId)

Mobile.waitForElementPresent(bestAccount, 10)

Mobile.tap(bestAccount, 10)

println('Selected highest balance account')

// ================= FINAL VALIDATION =================
if (maxBalance >= amount) {
    KeywordUtil.markPassed('Balance is sufficient')
} else {
    KeywordUtil.markFailed('Balance is insufficient')
}

// ================= ENTER AMOUNT =================
TestObject amountField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input Amount')

Mobile.tap(amountField, 10)

Mobile.delay(2)

for (char k : inputAmount.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(k))

    Thread.sleep(200)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported on this device: ' + e.getMessage())
} 

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 3, 2, String.valueOf(((updatedAmount) as int)))

// ================= ENTER NICKNAME =================
TestObject nicknameField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(nicknameField, 10)

Mobile.delay(2)

for (char j : inputNickname.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(j))

    Thread.sleep(200)
}

Mobile.delay(1)

//replaces entire dismiss keyboard block
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 3, 3, inputNickname)

//================= FINAL ACTIONS =================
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

Mobile.takeScreenshot()

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

// ================= REVIEW SCREEN VALIDATION =================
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

// Validate Amount
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 30)

String validateinputAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 
    30)

println('Captured amount from review screen: ' + validateinputAmount)

String cleanAmount = validateinputAmount.replaceAll('[^0-9.]', '')

double uiAmount = Double.parseDouble(cleanAmount)

CustomKeywords.'data.Validation.validate'(String.valueOf(uiAmount), String.valueOf(amount))

Mobile.takeScreenshot()

// ================= GO BACK TO MODIFY NICKNAME =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Modify Savings Account/btn_previous icon_Review Screen'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Modify Savings Account/btn_previous icon_Review Screen'), 30)

Mobile.delay(3)

// ================= MODIFY NICKNAME =================
TestObject modifyNicknameField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(modifyNicknameField, 10)

Mobile.delay(2)

//clear the existing nickname before typing new one
Mobile.clearText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input_Nickname'), 30)

Mobile.delay(1)

Mobile.tap(modifyNicknameField, 10)

Mobile.delay(2)

for (char a : modifyNewNickName.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(a))

    Thread.sleep(200)
}

Mobile.delay(1)

//replaces entire dismiss keyboard block
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

Mobile.delay(1)

// Save modified nickname to excel
CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 1, 3, modifyNewNickName)

Mobile.takeScreenshot()

// ================= SUBMIT AFTER MODIFY =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

if (!(Mobile.waitForElementPresent(verifyReviewDetailsScreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('The screen is not navigated to the Review Screen')
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate Nick Name'), 30)

String modifyvalidateNickname = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate Nick Name'), 
    30)

println('Captured nickname from review screen: ' + modifyvalidateNickname)

CustomKeywords.'data.Validation.validate'(modifyvalidateNickname, modifyNewNickName)

Mobile.delay(3)

Mobile.takeScreenshot()

// ================= CONFIRM =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.delay(3)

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

//replaces entire dismiss keyboard block
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

Mobile.delay(3)

TestObject verifySuccessMsg = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg')

if (!(Mobile.waitForElementPresent(verifySuccessMsg, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Savings Account has been created successfully message is not appeared')
}

String successMsg = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg'), 30)

CustomKeywords.'data.Validation.validate1'(successMsg, 'has been created successfully')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.delay(2)




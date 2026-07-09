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
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import org.openqa.selenium.interactions.Actions as Actions
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import java.util.Random as Random
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Nickname_XL = findTestData('TermDeposit').getValue('Nickname', 1)

not_run: WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

//Mobile.verifyElementVisible(
//    findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'),
//    10
//)
not_run: String Download_Eadvice = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'), 10)

not_run: assert Download_Eadvice.contains('Download E-advice')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_nav Open new TD'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_nav Open new TD'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt DepositAmount'), 30)

String amount = Mobile.getAttribute(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt DepositAmount'), 'value', 10)

println('Deposit Amount: ' + amount)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt DepositAmount'), amount)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_DepositCurrency'), 30)

String currency = Mobile.getAttribute(findTestObject('Beta/IOS/Pages/TermDeposit/get_DepositCurrency'), 'value', 10)

println('Deposit currency: ' + currency)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_DepositCurrency'), 'AED')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/txt_Nickname (Optional)'), 30)

// Object
TestObject nicknameField = findTestObject(
    'Beta/IOS/Pages/TermDeposit/txt_Nickname (Optional)'
)

// Random nickname
def randomNum = new Random().nextInt(10)

def editedNickName = Nickname_XL + randomNum

println('editedNickName : ' + editedNickName)

// Wait for field
Mobile.waitForElementPresent(nicknameField, 30)

// Focus field
Mobile.tap(nicknameField, 10)

Mobile.delay(2)

// Try clearing existing text
try {

    Mobile.clearText(nicknameField, 5)

} catch (Exception e) {

    println("Clear text failed")
}

// Enter character by character
String currentText = ""

for (int i = 0; i < editedNickName.length(); i++) {

    currentText = currentText + editedNickName.charAt(i)

    Mobile.tap(nicknameField, 2)

    Mobile.setText(nicknameField, currentText, 2)

    Thread.sleep(300)
}

// Extra wait
Mobile.delay(2)

// Hide Kayboard
CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/tap_Expected Interest and Maturity dropdown'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/tap_Expected Interest and Maturity dropdown'), 30)

// radio btn validation
String isEnabled = Mobile.getAttribute(findTestObject('Beta/IOS/Pages/TermDeposit/radio_AutoRenewal'), 'enabled', 10)

println('Radio checked status: ' + isEnabled)

// Assertion
assert isEnabled == 'true' // or 'false' depending on expected

String PrincileInterest = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Princile and Interest'), 10)

assert PrincileInterest.contains('Principal + Interest')

String PrincipleOnly = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt PrincipleOnly'), 10)

assert PrincipleOnly.contains('Principal only')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 30)

String InterestAmo_12months = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_12months ' + InterestAmo_12months)

if (InterestAmo_12months.equals('430.90')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_12months)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.delay(5)

String InterestAmo_1Week = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Week: ' + InterestAmo_1Week)

if (InterestAmo_1Week.equals('5.83')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_1Week)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Month'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Month'), 30)

Mobile.delay(5)

String InterestAmo_1Month = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Month: ' + InterestAmo_1Month)

if (InterestAmo_1Month.equals('25.83')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_1Month)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 6Month'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 6Month'), 30)

Mobile.delay(5)

String InterestAmo_6Month = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_6Month: ' + InterestAmo_6Month)

if (InterestAmo_6Month.equals('204.44')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_6Month)
}

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.delay(3)

String InterestAmo_1Week2 = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Week2: ' + InterestAmo_1Week2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue2'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue2'), 30)

//Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)
//
//Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt PrincipleAmount'), 30)

String PrincipleAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt PrincipleAmount'), 5)

println('PrincipleAmount: ' + PrincipleAmount)

if (PrincipleAmount.equals('10,000.00')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + PrincipleAmount)
}

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Tenure'), 30)

String Tenure = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Tenure'), 5)

println('Tenure: ' + Tenure)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Tenure'), '1 week')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), 30)

String ExpectedMaturityAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), 
    5)

println('ExpectedMaturityAmount: ' + ExpectedMaturityAmount)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), '10,005.83')

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/checkBox_Acknowledge'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/checkBox_Acknowledge'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue3'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Continue3'), 30)



// Enter Password
String password = GlobalVariable.password

AppiumDriver driver = MobileDriverFactory.getDriver()

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/txt_input first password digit_TD'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/txt_input first password digit_TD'), 10)

Mobile.delay(2)

// ✅ Type password using sendKeys

//IOSDriver driver = (IOSDriver) MobileDriverFactory.getDriver()


TestObject passwordField = findTestObject('Beta/IOS/Pages/TermDeposit/txt_input first password digit_TD')

Mobile.tap(passwordField, 10)

for (char c : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput
//hideIOSKeyboard(driver)
Mobile.delay(2)

// ✅ iOS Hide Keyboard - Method 1
try {
    Mobile.hideKeyboard()

    Mobile.delay(2)

    println('iOS Keyboard hidden using Mobile.hideKeyboard()')
}
catch (Exception e) {
    println('Method 1 failed: ' + e.getMessage())
} 

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

// Extra buffer for BrowserStack emulator keyboard animation
Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt TD SuccessMsg'), 30)

String SuccessMsg = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt TD SuccessMsg'), 5)

println('SuccessMsg: ' + SuccessMsg)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Go to Dashboard'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Go to Dashboard'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)
//
//// Get TD Card Validation
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_principleAmountCard'), 30)
//
//String PrincipleAmount_Card = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_principleAmountCard'), 5)
//
//println('principleAmount_Card ' + PrincipleAmount_Card)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_principleAmountCard'), PrincipleAmount)
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_maturityAmountCard'), 30)
//
//String MaturityAmount_Card = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_maturityAmountCard'), 5)
//
//println('maturityAmount_Card ' + MaturityAmount_Card)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/get_maturityAmountCard'), ExpectedMaturityAmount)
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_MaturityDateCard'), 30)
//
//String MaturityDate_Card = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_MaturityDateCard'), 5)
//
//println('maturityAmount_Card ' + MaturityDate_Card)
//
//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_InterestRateCard'), 30)
//
//String InterestRate_Card = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_InterestRateCard'), 5)
//
//println('maturityAmount_Card ' + InterestRate_Card)
//
//Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 10)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 'Edit nickname')
//
//Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 10)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 'TD details')
//
//Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'), 10)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'), 'Download E-advice')
//
//Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Close TD'), 10)
//
//Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Close TD'), 'Close TD')
//

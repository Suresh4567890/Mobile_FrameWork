import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Nickname_XL = findTestData('TermDeposit').getValue('Nickname', 1)

println('Nickname_XL: ' + Nickname_XL)

//import io.appium.java_client.MobileElement
// ✅ Only this import needed for BrowserStack session naming
WebUI.callTestCase(findTestCase('Beta/Android/Term Deposit/Login/signIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

// validation
//Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/tab_Download_E advice'), 10)
//
//String Download_Eadvice = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/tab_Download_E advice'), 10)
//
//assert Download_Eadvice.contains('Download E-advice')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_nav Open new TD'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/btn_nav Open new TD'), 'Open new TD')

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_nav Open new TD'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt DepositAmount'), 30)

String amount = Mobile.getAttribute(findTestObject('Beta/Android/Pages/TermDeposit/get_txt DepositAmount'), 'text', 10)

println('Deposit Amount: ' + amount)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt DepositAmount'), '10,000.00')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_DepositCurrency'), 30)

String currency = Mobile.getAttribute(findTestObject('Beta/Android/Pages/TermDeposit/get_DepositCurrency'), 'text', 10)

println('Deposit currency: ' + currency)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_DepositCurrency'), 'AED')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/txt_Nickname (Optional)'), 30)

TestObject nicknameField = findTestObject('Beta/Android/Pages/TermDeposit/txt_Nickname (Optional)')

def randomNum = new Random().nextInt(10000)

def editedNickName = Nickname_XL + randomNum

println('editedNickName ' + editedNickName)

Mobile.tap(nicknameField, 10)

// Enter new text
// Get driver
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/txt_Nickname (Optional)'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/txt_Nickname (Optional)'), 10)

Mobile.delay(2)

// Type username character by character (BrowserStack compatible)
for (int i = 0; i < editedNickName.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(editedNickName.charAt(i))])

    Thread.sleep(300)
}

// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)

// ✅ Robust keyboard dismissal after username - Method 1: hideKeyboard()
try {
    Mobile.hideKeyboard()

    Mobile.delay(2)

    println('Username keyboard - Method 1 success: hideKeyboard()')
}
catch (Exception e) {
    println('Username keyboard - Method 1 failed: ' + e.getMessage())
} 

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/tap_Expected Interest and Maturity dropdown'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/tap_Expected Interest and Maturity dropdown'), 30)

// radio btn validation
String isEnabled = Mobile.getAttribute(findTestObject('Beta/Android/Pages/TermDeposit/radio_AutoRenewal'), 'enabled', 10)

println('Radio checked status: ' + isEnabled)

// Assertion
assert isEnabled == 'true' // or 'false' depending on expected

String PrincileInterest = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Princile and Interest'), 
    10)

assert PrincileInterest.contains('Principal + Interest')

String PrincipleOnly = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt PrincipleOnly'), 10)

assert PrincipleOnly.contains('Principal only')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 30)

String InterestAmo_12months = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_12months ' + InterestAmo_12months)

if (InterestAmo_12months.equals('430.90')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_12months)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.delay(5)

String InterestAmo_1Week = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Week: ' + InterestAmo_1Week)

if (InterestAmo_1Week.equals('5.83')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_1Week)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Month'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Month'), 30)

Mobile.delay(5)

String InterestAmo_1Month = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Month: ' + InterestAmo_1Month)

if (InterestAmo_1Month.equals('25.83')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_1Month)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 6Month'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 6Month'), 30)

Mobile.delay(5)

String InterestAmo_6Month = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_6Month: ' + InterestAmo_6Month)

if (InterestAmo_6Month.equals('204.44')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + InterestAmo_6Month)
}

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/radio_btn 1Week'), 30)

Mobile.delay(3)

String InterestAmo_1Week2 = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt InterestAmount'), 5)

println('InterestAmo_1Week2: ' + InterestAmo_1Week2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue2'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue2'), 30)

//Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)
//
//Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue'), 30)
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt PrincipleAmount'), 30)

String PrincipleAmount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt PrincipleAmount'), 5)

println('PrincipleAmount: ' + PrincipleAmount)

if (PrincipleAmount.equals('10,000.00')) {
    KeywordUtil.markPassed('Validation Passed')
} else {
    KeywordUtil.markFailed('Validation Failed. Expected: ' + PrincipleAmount)
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Tenure'), 30)

String Tenure = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Tenure'), 5)

println('Tenure: ' + Tenure)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Tenure'), '1 week')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), 30)

String ExpectedMaturityAmount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), 
    5)

println('ExpectedMaturityAmount: ' + ExpectedMaturityAmount)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt ExpectedMaturityAmount'), '10,005.83')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/checkBox_Acknowledge'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/checkBox_Acknowledge'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue3'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Continue3'), 30)

// Enter Password
String password = GlobalVariable.password

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

// Get driver
// AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/txt_input first password digit_TD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/txt_input first password digit_TD'), 10)

Mobile.delay(2)

// Type password character by character (BrowserStack compatible)
for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(300)
}

Mobile.delay(1)

// ✅ Robust keyboard dismissal after password - Method 1: hideKeyboard()
try {
    Mobile.hideKeyboard()

    Mobile.delay(1)

    println('Keyboard hidden via hideKeyboard()')
}
catch (Exception e) {
    println('hideKeyboard() failed: ' + e.getMessage())
} 

// ✅ Robust keyboard dismissal after password - Method 2: BACK key press
try {
    driver.pressKey(new KeyEvent(AndroidKey.BACK))

    Mobile.delay(1)

    println('Keyboard dismissed via BACK key')
}
catch (Exception e) {
    println('BACK key fallback failed: ' + e.getMessage())
} 

// ✅ Robust keyboard dismissal after password - Method 3: Tap blank area using Actions
try {
    new Actions(driver).moveToLocation(200, 200).click().perform()

    Mobile.delay(1)

    println('Tapped outside to dismiss keyboard')
}
catch (Exception e) {
    println('Tap outside fallback failed: ' + e.getMessage())
} 

// Extra buffer for BrowserStack emulator keyboard animation
Mobile.delay(4)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()


Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt TD SuccessMsg'), 30)

String SuccessMsg = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt TD SuccessMsg'), 5)

println('SuccessMsg: ' + SuccessMsg)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_Go to Dashboard'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/btn_Go to Dashboard'), 30)

//Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/swipe_DepositCard'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Nickname Card'), 30)

/* // Maximum swipe attempts
int maxSwipes = 10

boolean cardFound = false

for (int i = 0; i < maxSwipes; i++) {

	// Wait for card section
	Mobile.waitForElementPresent(
		findTestObject('Beta/Android/Pages/TermDeposit/swipe_DepositCard'),
		30
	)

	// Dynamic object for nickname text
	TestObject dynamicNicknameObj = new TestObject()

	dynamicNicknameObj.addProperty(
		"xpath",
		ConditionType.EQUALS,
		"//*[contains(@text,'" + editedNickName + "')]"
	)

	// Check if nickname exists
	boolean isPresent = Mobile.waitForElementPresent(dynamicNicknameObj, 5, FailureHandling.OPTIONAL)

	if (isPresent) {

		println("Matching TD Card Found: " + editedNickName)

		// Tap matched card
		Mobile.tap(dynamicNicknameObj, 10)

		cardFound = true

		break
	}

	println("Card not matched. Swiping right...")

	// Swipe right to left (next card)
	Mobile.swipe(900, 500, 200, 500)

	Mobile.delay(2)
}

// Final validation
if (!cardFound) {

	Mobile.takeScreenshot()

	assert false : "TD Card not found for nickname: " + editedNickName
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.delay(4)

// Get TD Card Validation

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_principleAmountCard'), 30)

String PrincipleAmount_Card = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_principleAmountCard'), 5)

println('principleAmount_Card ' + PrincipleAmount_Card)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_principleAmountCard'), PrincipleAmount)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_maturityAmountCard'), 30)

String MaturityAmount_Card = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_maturityAmountCard'), 5)

println('maturityAmount_Card ' + MaturityAmount_Card)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_maturityAmountCard'), ExpectedMaturityAmount)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_MaturityDateCard'), 30)

String MaturityDate_Card = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_MaturityDateCard'), 5)

println('maturityAmount_Card ' + MaturityDate_Card)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/get_InterestRateCard'), 30)

String InterestRate_Card = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/get_InterestRateCard'), 5)

println('maturityAmount_Card ' + InterestRate_Card)

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/tab_EditNickname'), 10)
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/tab_EditNickname'), 'Edit nickname')

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/tab_TD_Details'), 10)
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/tab_TD_Details'), 'TD details')

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/tab_Download_E advice'), 10)
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/tab_Download_E advice'), 'Download E-advice')

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/tab_Close TD'), 10)
Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/tab_Close TD'), 'Close TD')  */




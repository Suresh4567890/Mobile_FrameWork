import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver
import internal.GlobalVariable
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.configuration.RunConfiguration

WebUI.callTestCase(findTestCase('Test Cases/Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)


String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'
String sheetName = 'Profile Setting E2E'
int rowNumber = 16

String domestic =
CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(
	excelFilePath,
	sheetName,
	'Domestic',
	rowNumber
)

int currentDomestic = Double.parseDouble(domestic).intValue()

println("✅ Current Domestic Value : " + currentDomestic)


String international =
CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(
	excelFilePath,
	sheetName,
	'International',
	rowNumber
)

int currentInternational = Double.parseDouble(international).intValue()

println("✅ Current International Value : " + currentInternational)

String username = GlobalVariable.username
String password = GlobalVariable.password
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	5
)

if (!isNavigated1) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	30
)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Prefered_Currency/txt_current_currency'),
	30
)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'),
	5
)

if (!isNavigated3) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'),
	30
)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'), 'Daily transaction limit')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_limit_you_set'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_limit_you_set'), 'Limit you set will be applicable for all accounts.')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Domestic_transfer'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Domestic_transfer'), 'Domestic transfer')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_International_transfer'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_International_transfer'), 'International transfer')

Mobile.tap(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_tooltip_domestic'),
	10)
	
Mobile.delay(1)

// ✅ Verify Domestic tooltip - iOS uses label attribute
try {
    TestObject tooltipObj = new TestObject("domestic_tooltip_ios")
    tooltipObj.addProperty("xpath", ConditionType.EQUALS,
        "//*[@label='Max limit: 500,000.00']"
    )
    boolean isTooltipPresent = Mobile.waitForElementPresent(tooltipObj, 3)
    if (isTooltipPresent) {
        println "✅ PASS: Domestic tooltip displayed"
    } else {
        println "⚠️ Domestic tooltip not caught - may have disappeared"
    }
} catch (Exception e) {
    println "⚠️ Domestic tooltip: " + e.getMessage()
}


String domesticText = Mobile.getText(
    findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_current_limit_domestic'),
    10
)

assert domesticText.contains('Current limit:')

String internationalText = Mobile.getText(
    findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_current_limit_international'),
    10
)

assert internationalText.contains('Current limit:')

try {
	
	// Tap field to focus
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/set_txt_domestic_transfer'),
		10
	)
	
	Mobile.delay(1)

	IOSDriver driver2 = ((MobileDriverFactory.getDriver()) as IOSDriver)

def element = driver2.findElement(
    org.openqa.selenium.By.xpath(
        "//XCUIElementTypeOther[@name='send_money_transactions_empty_state_transaction_limit_body_view_002']//XCUIElementTypeTextField"
    )
)
	// Clear field
	element.clear()

	Mobile.delay(1)

	println "✅ iOS field cleared successfully"

} catch (Exception e) {

	println "⚠️ Clear failed: " + e.getMessage()
}

Mobile.tap(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/set_txt_domestic_transfer'),
	10
)

Mobile.delay(3)

String domesticToEnter = currentDomestic.toString()

for (char c : domesticToEnter.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(c.toString())
	Mobile.delay(0.2)
}

Mobile.delay(2)

currentDomestic += 1000
String newDomestic = currentDomestic.toString()

CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(
	excelFilePath,
	sheetName,
	'Domestic',
	rowNumber,
	newDomestic.toString()
)

println("✅ Next Domestic Saved : " + newDomestic)

try {
	// Tap field to focus
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/set_text_internationaltransfer'),
		10
	)
	Mobile.delay(1)
	
	IOSDriver driver3 = ((MobileDriverFactory.getDriver()) as IOSDriver)
	
def element = driver3.findElement(
    org.openqa.selenium.By.xpath(
        "//XCUIElementTypeOther[@name='send_money_transactions_empty_state_transaction_limit_body_view_016']//XCUIElementTypeTextField"
    )
)
	
		// Clear field
		element.clear()
	
		Mobile.delay(1)
	
		println "✅ iOS field cleared successfully"
	
	} catch (Exception e) {
	
		println "⚠️ Clear failed: " + e.getMessage()
	}

	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/set_text_internationaltransfer'),
		10
	)
	
	Mobile.delay(3)
	
	String internationalToEnter = currentInternational.toString()
	
	for (char c : internationalToEnter.toCharArray()) {
		driver.switchTo().activeElement().sendKeys(c.toString())
		Mobile.delay(0.2)
	}
	
	Mobile.delay(2)
	
	// INCREMENT INTERNATIONAL
	currentInternational += 1000
	String newInternational = currentInternational.toString()
	
	CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(
		excelFilePath,
		sheetName,
		'International',
		rowNumber,
		newInternational.toString()
	)
	
	println("✅ Next International Saved : " + newInternational)
	
	CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()

	Mobile.delay(2)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_continue'), 30)
	
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_continue'), 30)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_enterpasscode_continue'), 30)
	
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/set_password_firstdigit'), 30)
	
	Mobile.delay(3)
	
	for (char c : password.toCharArray()) {
		driver.switchTo().activeElement().sendKeys(String.valueOf(c))
		Thread.sleep(200)
	}
	
	// ✅ Dismiss keyboard using PointerInput
	//hideIOSKeyboard(driver)
	Mobile.delay(2)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_transactionlimit_updated'), 30)
	
	Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_transactionlimit_updated'), 'Transaction limit updated')
	
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_goto_profile'), 30)
	
	
	
	Mobile.delay(2)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)
	
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'), 30)
	
	Mobile.delay(3)
	
	// ✅ Verify navigation happened - check for Daily transaction limit screen
	boolean isNavigated4 = Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'),
		5
	)
	
	if (!isNavigated4) {
		println "⚠️ First tap didn't navigate - trying again"
		Mobile.tap(
			findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/bnt_preference'),
			30
		)
		Mobile.delay(3)
	}
	
	// ✅ Now verify
	Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'),
		30
	)
	
	
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'), 30)
	
	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'), 30)
	
	Mobile.delay(3)
	
	// ✅ Verify navigation happened - check for Daily transaction limit screen
	boolean isNavigated5 = Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'),
		5
	)
	
	if (!isNavigated5) {
		println "⚠️ First tap didn't navigate - trying again"
		Mobile.tap(
			findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/btn_edit_transaction_btn'),
			30
		)
		Mobile.delay(3)
	}
	
	// ✅ Now verify
	Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_Daily_Transaction_limit_'),
		30
	)
	
	Mobile.delay(3)
	
	// ✅ Format domestic amount to match display format
	// 15000 → 15,000.00
	String domesticFormatted = String.format("%,.2f", Double.parseDouble(domestic))
	println "Expected domestic limit: AED ${domesticFormatted}"
	
	// ✅ Build dynamic xpath for domestic current limit - iOS
	com.kms.katalon.core.testobject.TestObject domesticLimitObj = new com.kms.katalon.core.testobject.TestObject("domestic_current_limit_ios")
	domesticLimitObj.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
		"//*[@label='Current limit: AED ${domesticFormatted}' and @name='send_money_transactions_empty_state_transaction_limit_body_text_014']"
	)
	
	// ✅ Verify domestic current limit matches typed value
	boolean isDomesticLimitCorrect = Mobile.waitForElementPresent(domesticLimitObj, 10)
	assert isDomesticLimitCorrect : "❌ FAIL: Domestic current limit 'AED ${domesticFormatted}' not found"
	println "✅ PASS: Domestic current limit verified as AED ${domesticFormatted}"
	
	// ✅ Format international amount to match display format
	// 20000 → 20,000.00
	String internationalFormatted = String.format("%,.2f", Double.parseDouble(international))
	println "Expected international limit: AED ${internationalFormatted}"
	
	// ✅ Build dynamic xpath for international current limit - iOS
	com.kms.katalon.core.testobject.TestObject internationalLimitObj = new com.kms.katalon.core.testobject.TestObject("international_current_limit_ios")
	internationalLimitObj.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
		"//*[@label='Current limit: AED ${internationalFormatted}' and @name='send_money_transactions_empty_state_transaction_limit_body_text_028']"
	)
	
	// ✅ Verify international current limit matches typed value
	boolean isInternationalLimitCorrect = Mobile.waitForElementPresent(internationalLimitObj, 10)
	assert isInternationalLimitCorrect : "❌ FAIL: International current limit 'AED ${internationalFormatted}' not found"
	println "✅ PASS: International current limit verified as AED ${internationalFormatted}"
	
	println "✅ PASS: Both transaction limits verified successfully"
	println "   Domestic: AED ${domesticFormatted}"
	println "   International: AED ${internationalFormatted}"
	
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/set_txt_domestic_transfer'),
		10
	)
	
	Mobile.delay(2)
	
	String Invalid =
	CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(
		excelFilePath,
		sheetName,
		'Invalid',
		rowNumber
	)
	int currentInvalid = Double.parseDouble(Invalid).intValue()
	
	println("✅ Current Inavlid : " + currentInvalid)
	
	String invalid = currentInvalid.toString()
	
	for (char c : invalid.toCharArray()) {
		driver.switchTo().activeElement().sendKeys(String.valueOf(c))
		Thread.sleep(200)
	}
	Mobile.delay(2)
	
	CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
	
	Mobile.verifyElementText(
    findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Transaction_limit/txt_maximum_limit'),
    "Limit can't exceed maximum limit AED 500,000.00"
)

Mobile.closeApplication()


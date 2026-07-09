import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

String password = GlobalVariable.password

// Variable to store selected currency code
String selectedCurrencyCode = ''

// Variable to store currently selected currency
String currentCurrencyCode = ''

// ✅ Step 1: Login
not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

// ✅ Step 2: Navigate to Preferences
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    5)

if (!(isNavigated1)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    5)

if (!(isNavigated2)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

// ✅ Step 3: Get currently selected currency BEFORE opening currency screen
currentCurrencyCode = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_current_currency_value'), 
    10)

println("Current Currency Before Change: $currentCurrencyCode")

// ✅ Step 4: Navigate to Preferred Currency screen
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/btn_prefered_currency'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/btn_prefered_currency'), 
    30)

Mobile.delay(3)

// ✅ Step 5: Verify navigation
boolean isNavigated3 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_Preferred_Currency'), 
    5)

if (!(isNavigated3)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/btn_prefered_currency'), 
        30)

    Mobile.delay(3)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_Preferred_Currency'), 
    30)

// ✅ Step 6: Verify screen elements
Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_Preferred_Currency'), 
    'Preferred Currency')

println('✅ PASS: Preferred Currency header verified')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_consolidated_balance'), 
    'The consolidated balance on home dashboard will be shown in the currency you choose')

println('✅ PASS: Subtitle text verified')

// ✅ Step 7: Currency list
List<String> currencies = ['UAE Dirham (AED)', 'Australian Dollar (AUD)', 'Canadian Dollar (CAD)', 'Swiss Franc (CHF)', 'Danish Krone (DKK)'
    , 'Euro (EUR)', 'British Pound (GBP)', 'Hong Kong Dollar (HKD)', 'Jordanian Dinar (JOD)', 'Japanese Yen (JPY)', 'Norwegian Krone (NOK)'
    , 'Saudi Riyal (SAR)', 'Swedish Krona (SEK)', 'Singapore Dollar (SGD)', 'Turkish Lira (TRY)', 'US Dollar (USD)', 'South African Rand (ZAR)']

// ✅ Step 8: Verify currencies displayed
for (String currency : currencies) {
    try {
        Mobile.scrollToText(currency)

        Mobile.delay(1)

        String dynamicXpath = "//android.widget.TextView[@text='$currency']"

        TestObject currencyObj = new TestObject(currency)

        currencyObj.addProperty('xpath', ConditionType.EQUALS, dynamicXpath)

        Mobile.verifyElementText(currencyObj, currency)

        println("✅ PASS: $currency is displayed")
    }
    catch (Exception e) {
        println("⚠️ Could not verify $currency: " + e.getMessage())
    } 
}

Mobile.delay(2)

// ✅ Step 9: Select DIFFERENT currency
boolean currencySelected = false

for (String currency : currencies) {
    // Extract code from list item
    String currencyCode = currency.replaceAll('.*\\((.*?)\\).*', '$1')

    // Skip already selected currency
    if (currencyCode.equalsIgnoreCase(currentCurrencyCode)) {
        println("ℹ️ Skipping already selected currency: $currency")

        continue
    }
    
    try {
        Mobile.scrollToText(currency)

        Mobile.delay(1)

        TestObject currencyRowObj = new TestObject()

        currencyRowObj.addProperty('xpath', ConditionType.EQUALS, "//android.view.ViewGroup[@content-desc='$currency'][@clickable='true']")

        boolean rowExists = Mobile.waitForElementPresent(currencyRowObj, 5)

        if (!(rowExists)) {
            println("⚠️ Currency row not found: $currency")

            continue
        }
        
        // Tap currency
        Mobile.tap(currencyRowObj, 5)

        Mobile.delay(2)

        println("✅ Selected Currency: $currency")

        // Store selected currency code
        selectedCurrencyCode = currencyCode

        println("✅ Stored Currency Code: $selectedCurrencyCode")

        currencySelected = true

        break
    }
    catch (Exception e) {
        println('⚠️ Error selecting currency: ' + e.getMessage())

        continue
    } 
}

assert currencySelected : '❌ FAIL: Could not select a different currency'

// ✅ Step 10: Tap Continue AFTER selection
TestObject continueBtn = new TestObject()

continueBtn.addProperty('xpath', ConditionType.EQUALS, '//android.view.ViewGroup[@content-desc=\'Continue\'][@clickable=\'true\']')

Mobile.waitForElementPresent(continueBtn, 10)

Mobile.tap(continueBtn, 5)

println('✅ Continue button tapped')

// ✅ Step 11: Enter passcode
Mobile.delay(3)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_enterpassword_continue'), 
    'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'), 
    30)

Mobile.delay(3)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(500)
}

//for (int i = 0; i < password2.length(); i++) {
//	
//		Mobile.tap(
//			findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'),
//			5)
//	
//		driver.executeScript(
//			'mobile: type',
//			[('text') : String.valueOf(password2.charAt(i))]
//		)
//	
//		Mobile.delay(1)
//	}
try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(1)

// ✅ Step 12: Verify success popup
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_currency_updated'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/txt_currency_updated'), 
    'Currency updated')

println('✅ PASS: Currency updated popup verified')

// ✅ Step 13: Go back to Preferences screen
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/preference_currencies/btn_goto_profile'), 
    30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated4 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    5)

if (!(isNavigated4)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.delay(2)

// ✅ Step 14: Validate updated preferred currency
/*TestObject updatedCurrencyObj = new TestObject()

updatedCurrencyObj.addProperty(
    'xpath',
    ConditionType.EQUALS,
    "//android.widget.TextView[@resource-id='send_money_transactions_empty_state_preferences_body_text_028' and @text='${selectedCurrencyCode}']"
)

String actualCurrencyDisplayed = Mobile.getText(updatedCurrencyObj, 10)

println("Actual Currency Displayed: $actualCurrencyDisplayed")

Mobile.verifyEqual(
	actualCurrencyDisplayed,
	selectedCurrencyCode)

println("✅ PASS: Preferred currency validated successfully")

*/
TestObject updatedCurrencyObj = new TestObject()

updatedCurrencyObj.addProperty('xpath', ConditionType.EQUALS, "//android.widget.TextView[@text='$selectedCurrencyCode']")

Mobile.waitForElementPresent(updatedCurrencyObj, 10)

String actualCurrencyDisplayed = Mobile.getText(updatedCurrencyObj, 10)

println("Actual Currency: $actualCurrencyDisplayed")

Mobile.verifyEqual(actualCurrencyDisplayed, selectedCurrencyCode)


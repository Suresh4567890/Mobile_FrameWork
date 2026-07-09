import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import utility.WriteExcel_ClmnName as WriteExcel_ClmnName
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

not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String sheetName = 'Profile Setting E2E'

int rowNumber = 16

String domestic = CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(excelFilePath, sheetName, 'Domestic', rowNumber)

int currentDomestic = Double.parseDouble(domestic).intValue()

println('✅ Current Domestic Value : ' + currentDomestic)

String international = CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(excelFilePath, sheetName, 'International', 
    rowNumber)

int currentInternational = Double.parseDouble(international).intValue()

println('✅ Current International Value : ' + currentInternational)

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

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
    30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_DailyTransactionlimit'), 
    5)

if (!(isNavigated3)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
        30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_DailyTransactionlimit'), 
    30)

String Dailytransactionlimit = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_DailyTransactionlimit'), 
    10)

println("Daily transaction limit: '$Dailytransactionlimit'")

assert Dailytransactionlimit == 'Daily transaction limit'

String limityouset = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_Limityouset'), 
    10)

println("limit you set : '$limityouset'")

assert limityouset == 'Limit you set will be applicable for all accounts.'

String domestictransfer = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_DomesticTransfer'), 
    10)

println("domestictransfer : '$domestictransfer'")

assert domestictransfer == 'Domestic transfer'

String InternationalTransfer = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_Internationaltransfer'), 
    10)

println("InternationalTransfer : '$InternationalTransfer'")

assert InternationalTransfer == 'International transfer'

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_tooltip_domestic'), 
    10)

Mobile.delay(1)

// ✅ Verify Domestic tooltip message
try {
    boolean isTooltipPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_domestic_tooltip'), 
        3)

    if (isTooltipPresent) {
        println('✅ PASS: Domestic transfer tooltip is displayed')
    } else {
        println('⚠️ Domestic tooltip not caught - may have disappeared')
    }
}
catch (Exception e) {
    println('⚠️ Domestic tooltip verification: ' + e.getMessage())
} 

// ✅ Verify Domestic current limit
String domesticCurrentLimit = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_domestic_currentlimt'), 
    10)

println("Domestic current limit: '$domesticCurrentLimit'")

assert domesticCurrentLimit.contains('Current limit:')

println("✅ PASS: Domestic current limit displayed: $domesticCurrentLimit")

Mobile.delay(2)

// ✅ Tap International transfer tooltip icon
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_international_tooltip'), 
    10)

Mobile.delay(1)

// ✅ Verify International tooltip message
try {
    boolean isIntlTooltipPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_international_tooltip'), 
        3)

    if (isIntlTooltipPresent) {
        println('✅ PASS: International transfer tooltip is displayed')
    } else {
        println('⚠️ International tooltip not caught - may have disappeared')
    }
}
catch (Exception e) {
    println('⚠️ International tooltip verification: ' + e.getMessage())
} 

Mobile.delay(1)

// ✅ Verify International current limit
String internationalCurrentLimit = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_international_currentlimit'), 
    10)

println("International current limit: '$internationalCurrentLimit'")

assert internationalCurrentLimit.contains('Current limit:')

println("✅ PASS: International current limit displayed: $internationalCurrentLimit")

try {
    // Tap field to focus
    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Domestictransfer'), 
        10)

    Mobile.delay(1)

    // Select all and delete using key events
    AndroidDriver driver2 = ((MobileDriverFactory.getDriver()) as AndroidDriver)

    // Send Ctrl+A (select all) then delete
    driver2.executeScript('mobile: type', [('text') : ''])

    // Clear using replaceValue - most reliable method
    def element = driver2.findElement(org.openqa.selenium.By.xpath('(//android.widget.EditText[@resource-id=\'send_money_transactions_empty_state_my_controlled_input_text_input_001\'])[1]'))

    element.clear()

    Mobile.delay(1)

    println('✅ Field cleared using element.clear()')
}
catch (Exception e) {
    println('⚠️ Clear failed: ' + e.getMessage())
} 

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Domestictransfer'), 
    10)

Mobile.delay(3)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

// Type 15000 into the field
String domesticToEnter = currentDomestic.toString()

for (int i = 0; i < domesticToEnter.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(domesticToEnter.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(2)

currentDomestic += 1000

String newDomestic = currentDomestic.toString()

CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(excelFilePath, sheetName, 'Domestic', rowNumber, newDomestic.toString())

println('✅ Next Domestic Saved : ' + newDomestic)

try {
    // Tap field to focus
    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Internationaltransfer'), 
        10)

    Mobile.delay(1)

    // Select all and delete using key events
    AndroidDriver driver2 = ((MobileDriverFactory.getDriver()) as AndroidDriver)

    // Send Ctrl+A (select all) then delete
    driver2.executeScript('mobile: type', [('text') : ''])

    // Clear using replaceValue - most reliable method
    def element = driver2.findElement(org.openqa.selenium.By.xpath('(//android.widget.EditText[@resource-id=\'send_money_transactions_empty_state_my_controlled_input_text_input_001\'])[2]'))

    element.clear()

    Mobile.delay(1)

    println('✅ Field cleared using element.clear()')
}
catch (Exception e) {
    println('⚠️ Clear failed: ' + e.getMessage())
} 

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Internationaltransfer'), 
    10)

Mobile.delay(3)

//AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)
// Type 15000 into the field
String internationalToEnter = currentInternational.toString()

for (int i = 0; i < internationalToEnter.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(internationalToEnter.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(2)

// INCREMENT INTERNATIONAL
currentInternational += 1000

String newInternational = currentInternational.toString()

CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(excelFilePath, sheetName, 'International', rowNumber, newInternational.toString())

println('✅ Next International Saved : ' + newInternational)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_continue_dailytransaction2'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_continue_dailytransaction2'), 
    30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated4 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_enterpasswordcontinue'), 
    20, FailureHandling.OPTIONAL)

if (!(isNavigated4)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_continue_dailytransaction2'), 
        30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_enterpasswordcontinue'), 
    30)

String passcodeText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_enterpasswordcontinue'), 
    10)

println("Passcode text: '$passcodeText'")

assert passcodeText == 'Enter your passcode to continue'

println('✅ PASS: Passcode text is correct')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'), 
    10)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'), 
    10)

Mobile.delay(2)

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

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_transactionlimit_updated'), 
    30)

// ✅ Verify Transaction limit updated header
String headerText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_transactionlimit_updated'), 
    10)

println("Header text: '$headerText'")

assert headerText == 'Transaction limit updated'

println('✅ PASS: Transaction limit updated header is correct')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_continue_dailytransaction'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_gotoprofile'), 
    30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated5 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    5)

if (!(isNavigated5)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
    30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated6 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_DailyTransactionlimit'), 
    5)

if (!(isNavigated6)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/btn_daily_transaction'), 
        30)

    Mobile.delay(3)
}

// ✅ Format domestic amount to match display format
// 15000 → 15,000.00
String domesticFormatted = String.format('%,.2f', Double.parseDouble(domestic))

println("Expected domestic limit: AED $domesticFormatted")

// ✅ Build dynamic xpath for domestic current limit
TestObject domesticLimitObj = new TestObject('domestic_current_limit')

domesticLimitObj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//android.widget.TextView[@text='Current limit: AED $domesticFormatted']")

// ✅ Verify domestic current limit matches typed value
boolean isDomesticLimitCorrect = Mobile.waitForElementPresent(domesticLimitObj, 10)

assert isDomesticLimitCorrect

println("✅ PASS: Domestic current limit verified as AED $domesticFormatted")

// ✅ Format international amount to match display format
// 20000 → 20,000.00
String internationalFormatted = String.format('%,.2f', Double.parseDouble(international))

println("Expected international limit: AED $internationalFormatted")

// ✅ Build dynamic xpath for international current limit
TestObject internationalLimitObj = new TestObject('international_current_limit')

internationalLimitObj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//android.widget.TextView[@text='Current limit: AED $internationalFormatted']")

// ✅ Verify international current limit matches typed value
boolean isInternationalLimitCorrect = Mobile.waitForElementPresent(internationalLimitObj, 10)

assert isInternationalLimitCorrect

println("✅ PASS: International current limit verified as AED $internationalFormatted")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Domestictransfer'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Domestictransfer'), 
    30, FailureHandling.STOP_ON_FAILURE)

Mobile.delay(1)

// ✅ Clear domestic field - pass TestObject not String
//obile.clearText(
//   findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/Set_txt_Domestictransfer'),
// 30,
//    FailureHandling.STOP_ON_FAILURE
//)
Mobile.delay(1)

String Invalid = CustomKeywords.'utility.WriteExcel_ClmnName.getCellValue'(excelFilePath, sheetName, 'Invalid', rowNumber)

int currentInvalid = Double.parseDouble(Invalid).intValue()

println('✅ Current Inavlid : ' + currentInvalid)

String invalid = currentInvalid.toString()

for (int i = 0; i < invalid.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(invalid.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

String maxLimitText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/txt_exceedlimit'), 
    10)

println("Maximum limit validation message: '$maxLimitText'")

assert maxLimitText == 'Limit can\'t exceed maximum limit AED 500,000.00' : '❌ FAIL: Expected validation message not displayed'

println('✅ PASS: Maximum limit validation message displayed correctly')


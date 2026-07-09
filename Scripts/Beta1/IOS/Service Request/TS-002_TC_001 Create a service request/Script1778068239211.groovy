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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import io.appium.java_client.AppiumDriver as AppiumDriver
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.By as By
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Profile Icon'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Profile Icon'), 30)

// Scroll down
scrollAndTapADB(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'))

// Mobile.scrollToText('Customer support', FailureHandling.STOP_ON_FAILURE)
String CustomerSupport = Mobile.getText(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'), 30)

CustomKeywords.'data.Validation.validate1'(CustomerSupport, 'Customer support')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_FAQS'), 30)

String FAQsOption = Mobile.getText(findTestObject('Beta1/IOS/Service Request/btn_FAQS'), 30)

CustomKeywords.'data.Validation.validate1'(FAQsOption, 'FAQs')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Contact us'), 30)

String ContactOption = Mobile.getText(findTestObject('Beta1/IOS/Service Request/btn_Contact us'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Contact us'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Get customer support'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Get customer support'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Customer support'), 30)

def get_CustomerSupport = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Customer support'), 30)

CustomKeywords.'data.Validation.validate1'(get_CustomerSupport, 'Customer support')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Active tap'), 30)

def Active = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Active tap'), 30)

CustomKeywords.'data.Validation.validate1'(Active, 'Active')

// Get driver
AppiumDriver driver = MobileDriverFactory.getDriver()

// Capture all support request cards
List<WebElement> oldCards = driver.findElements(By.xpath('//XCUIElementTypeOther[starts-with(@name,"send_money_transactions_empty_state_customer_request_body_view_016_")]'))

// Total cards count
int totalCards = oldCards.size()

println('Total Support Request Cards : ' + totalCards)

// Convert int to String
String totalCardsStr = totalCards.toString()

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Service request', 1, 3, totalCardsStr)

List<String> oldRequestIDs = []

for (WebElement card : oldCards) {
    List<WebElement> texts = card.findElements(By.className('XCUIElementTypeStaticText'))

    for (WebElement txt : texts) {
        String value = txt.getText().trim()

        // Capture only numeric IDs
        if (value.matches('\\d+')) {
            oldRequestIDs.add(value)
        }
    }
}

println('Old Request IDs : ' + oldRequestIDs)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Raise new request'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Raise new request'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Write your query below'), 30)

def Write_your_query_below = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Write your query below'), 30)

CustomKeywords.'data.Validation.validate1'(Write_your_query_below, 'Write your query below')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Select issue category dropdown'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Select issue category dropdown'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/select_ issue Category'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/select_ issue Category'), 30)

Mobile.delay(2)

String text = 'Automation'

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/input_txt Write to us'), 30)

TestObject input_Write = findTestObject('Beta1/IOS/Service Request/input_txt Write to us')

def randomNum = new Random().nextInt(10)

def editedText = text + randomNum

println('editedText ' + editedText)

Mobile.tap(input_Write, 10)

// Type text character by character (BrowserStack compatible)
for (char c : editedText.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

try {
    Mobile.tapAtPosition(50, 50)   // Tap a safe area outside input
    Mobile.delay(1)
    println("Keyboard dismissed by tapping outside")
}
catch (Exception e) {
    println("Tap outside failed: " + e.getMessage())
}


// Random click
try {
	Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/tap_11 of 50 max character'), 30)
	Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/tap_11 of 50 max character'), 30)
} catch(Exception e) {
	
}


// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Send'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Send'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Request submitted successfully'), 30)

def SuccessText = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Request submitted successfully'), 30)

CustomKeywords.'data.Validation.validate1'(SuccessText, 'Request submitted successfully')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Go to profile'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Go to profile'), 30)

Mobile.delay(5)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_CustomerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Contact us'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Contact us'), 30)

// Second Validation
Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/btn_Get customer support'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Service Request/btn_Get customer support'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Customer support'), 30)

def get_CustomerSupport2 = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Customer support'), 30)

CustomKeywords.'data.Validation.validate1'(get_CustomerSupport2, 'Customer support')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Service Request/get_Active tap'), 30)

def Active2 = Mobile.getText(findTestObject('Beta1/IOS/Service Request/get_Active tap'), 30)

CustomKeywords.'data.Validation.validate1'(Active2, 'Active')

// Recent ID Validation
List<WebElement> newCards = driver.findElements(By.xpath('//XCUIElementTypeOther[starts-with(@name,"send_money_transactions_empty_state_customer_request_body_view_016_")]'))

List<String> newRequestIDs = []

for (WebElement card : newCards) {
    List<WebElement> texts = card.findElements(By.className('XCUIElementTypeStaticText'))

    for (WebElement txt : texts) {
        String value = txt.getText().trim()

        if (value.matches('\\d+')) {
            newRequestIDs.add(value)
        }
    }
}

println('New Request IDs : ' + newRequestIDs)

// ====================================
// FIND RECENT GENERATED REQUEST ID
// ====================================
String latestRequestID = ''

for (String id : newRequestIDs) {
    if (!(oldRequestIDs.contains(id))) {
        latestRequestID = id

        break
    }
}

println('Latest Generated Request ID : ' + latestRequestID)

// Convert int to String
String RequestID_Str = latestRequestID.toString()

// ====================================
// WRITE TO EXCEL
// ====================================
CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Service request', 1, 4, RequestID_Str // Scroll down method
    )

def scrollAndTapADB(TestObject object) {
    boolean elementFound = false

    int maxScrolls = 8

    for (int i = 0; i < maxScrolls; i++) {
        if (Mobile.verifyElementVisible(object, 3, FailureHandling.OPTIONAL)) {
            elementFound = true

            println('Element found')

            Mobile.tap(object, 10)

            break
        }
        
        println('Scrolling down... Attempt: ' + (i + 1))

        Mobile.swipe(500, 1600, 500, 500)

        Mobile.delay(2)
    }
    
    if (!(elementFound)) {
        assert false : 'Element not found after scrolling'
    }
}


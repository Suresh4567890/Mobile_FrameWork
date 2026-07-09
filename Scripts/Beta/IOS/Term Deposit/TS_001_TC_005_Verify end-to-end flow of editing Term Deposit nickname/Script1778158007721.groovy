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
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import java.util.Random as Random
import io.appium.java_client.AppiumDriver as AppiumDriver
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement

//import io.appium.java_client.MobileElement
// ✅ Only this import needed for BrowserStack session naming
not_run: WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/input_txt Edit Nickname'), 30)

TestObject nicknameField = findTestObject('Beta/IOS/Pages/TermDeposit/input_txt Edit Nickname')

def randomNum = new Random().nextInt(10000)

def editedNickName = 'Sky' + randomNum

println('editedNickName ' + editedNickName)

// Common driver for Android + iOS
AppiumDriver driver = MobileDriverFactory.getDriver()

Mobile.tap(nicknameField, 10)

// Get existing text length
//String existingText = Mobile.getAttribute(nicknameField, 'name', 10)
//
//for (int i = 0; i < existingText.length(); i++) {
//    Mobile.sendKeys(nicknameField, Keys.chord(Keys.BACK_SPACE))
//}
// Locate nickname field
WebElement nicknameField_DeleteText = driver.findElement(By.xpath('//XCUIElementTypeTextField[@name="edit_nickname_td_change_nickname_text_input_003"]'))

// Click field
nicknameField_DeleteText.click()

Thread.sleep(2000)

// Get existing value
String existingText = nicknameField_DeleteText.getAttribute('value')

println('Existing Text : ' + existingText)

// Clear existing text using backspace
if ((existingText != null) && (existingText.length() > 0)) {
    for (int i = 0; i < existingText.length(); i++) {
        nicknameField_DeleteText.sendKeys('\b')

        Thread.sleep(150)
    }
}

// Enter new text
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/input_txt Edit Nickname'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/input_txt Edit Nickname'), 10)

Mobile.delay(2)

// Type username character by character (BrowserStack compatible)
for (char c : editedNickName.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput
//hideIOSKeyboard(driver)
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

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Confirm (Nickname)'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Confirm (Nickname)'), 30)

Mobile.delay(2)

// Get existing value
String Nickname_Card = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Nickname Card'), 30)

// Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/get_txt Nickname Card'), Nickname_Card)
println('Before Edit: ' + Nickname_Card)

// Validate pre-condition
assert Nickname_Card == editedNickName

println(('Validate Nickname: ' + Nickname_Card) + 'Successfully')


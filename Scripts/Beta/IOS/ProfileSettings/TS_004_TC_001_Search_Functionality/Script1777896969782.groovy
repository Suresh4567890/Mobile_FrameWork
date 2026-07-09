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
// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.ios.IOSDriver as IOSDriver

//import io.appium.java_client.MobileElement
WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

//Execution done by login credential automation 1
IOSDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 30)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 20)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 20)
//
//def searchKeyword1 = 'help'
//
//def searchKeyword2 = 'example'

def searchKeyword1=findTestData('Profile Setting E2E').getValue('Search Keyword1',6)

def searchKeyword2 =findTestData('Profile Setting E2E').getValue('Search Keyword2',6)

//Mobile.setText(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), searchKeyword1, 10)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 10)

//for (int i = 0; i < searchKeyword1.length(); i++) {
//	driver.executeScript('mobile: type', [('text') : String.valueOf(searchKeyword1.charAt(i))])
//	Thread.sleep(500)
//}
for (char c : searchKeyword1.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/key_done'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/key_done'), 30)

Mobile.delay(1)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_section'), 30)
String section = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_section'), 20)

println(section)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_subsection'), 30)
String Subsection = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_subsection'), 20)

println(Subsection)

if (searchKeyword1.equalsIgnoreCase(section)) {
    println('PASS: Keyword matches SECTION → ' + section)
} else if (searchKeyword1.equalsIgnoreCase(Subsection)) {
    println('PASS: Keyword matches SUBSECTION → ' + Subsection)
} else {
    assert false
}

//Mobile.delay(2)
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_subsection'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_subsection'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_customerSupport'), 30)

String customerSupportTxt = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_customerSupport'), 
    20)

println(customerSupportTxt)

Mobile.verifyEqual(customerSupportTxt, 'Customer support')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/btn_back'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/btn_back'), 30)

Mobile.delay(2)

// Hide keyboard if visible before interacting with txtbx_search2
try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard not visible, continuing...')
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 20)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 30)
// Step 3: Clear existing text
Mobile.clearText(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 20)

// Step 4: Enter new keyword
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txtbx_search'), 20)

for (char c : searchKeyword2.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_NoResultsFound'), 30)
String NoResultsFound = Mobile.getText(findTestObject('Object Repository/Beta/IOS/Pages/profile_search/txt_NoResultsFound'), 
    20)

println(NoResultsFound)

Mobile.verifyEqual(NoResultsFound, 'No result found')


Mobile.closeApplication()

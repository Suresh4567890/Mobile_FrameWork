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
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.android.AndroidDriver
import com.kms.katalon.core.testdata.TestDataFactory


//Execution done by login credential automation 1


WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/lnk_PersonalDetails'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/lnk_PersonalDetails'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_PersonalDetails'), 30)

String textPersonalDetails = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_PersonalDetails'), 20)
println(textPersonalDetails)
Mobile.verifyEqual(textPersonalDetails, "Personal details")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/btnBackPersonalDetails'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/btnBackPersonalDetails'), 30)






Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 30)

Mobile.verifyElementExist(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 20)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 20)
//def searchKeyword1 = 'help'


// THIS NEEDS TO BE FETCHED FROM EXCEL
//def searchKeyword1='help'
def searchKeyword1=findTestData('Profile Setting E2E').getValue('Search Keyword1',6)
//def searchKeyword2 = 'example'
def searchKeyword2 =findTestData('Profile Setting E2E').getValue('Search Keyword2',6)

//findTestData('Profile Setting E2E').getValue('Current_Password',11)

//Mobile.setText(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), searchKeyword1, 10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 20)
for (int i = 0; i < searchKeyword1.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(searchKeyword1.charAt(i))])
    Thread.sleep(500)
}
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_section'), 30)
String section = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_section'), 20)
println(section)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_section'), 30)
String Subsection = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_subsection'), 20)
println(Subsection)


if (searchKeyword1.equalsIgnoreCase(section)) {
	println("PASS: Keyword matches SECTION → " + section)

} else if (searchKeyword1.equalsIgnoreCase(Subsection)) {
	println("PASS: Keyword matches SUBSECTION → " + Subsection)

}else {
    assert false : "FAIL: Keyword '${searchKeyword1}' does not match Section '${section}' or Subsection '${Subsection}'"
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_subsection'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_subsection'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_customerSupport'), 30)
String customerSupportTxt = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_customerSupport'), 20)
println(customerSupportTxt)

Mobile.verifyEqual(customerSupportTxt, "Customer support")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/btn_back'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/btn_back'), 30)
Mobile.delay(2)

// Hide keyboard if visible before interacting with txtbx_search2
try {
	Mobile.hideKeyboard()
} catch (Exception e) {
	println("Keyboard not visible, continuing...")
}
Mobile.delay(1)
Mobile.takeScreenshot()
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 10)
Mobile.delay(1)
Mobile.takeScreenshot()

// Step 3: Clear existing text
Mobile.clearText(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 10)

// Step 4: Enter new keyword
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txtbx_search'), 10)
for (int i = 0; i < searchKeyword2.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(searchKeyword2.charAt(i))])
	Thread.sleep(500)
}



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_NoResultsFound'), 30)
String NoResultsFound = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_search/txt_NoResultsFound'), 20)
println(NoResultsFound)
Mobile.verifyEqual(NoResultsFound, "No result found")
Mobile.delay(1)
Mobile.takeScreenshot()


//Mobile.closeApplication()
// At the end of each test case
//CustomKeywords.'sessionClose.BrowserStackHelper.closeAndStopSession'("passed")
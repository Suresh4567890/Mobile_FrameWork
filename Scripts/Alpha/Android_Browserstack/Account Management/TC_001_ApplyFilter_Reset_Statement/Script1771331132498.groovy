import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

//WebUI.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmountFrom = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String inputAmountTO = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 2)

String FromAmount = '1'

WebUI.delay(10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account Management/HomePage/Btn_Home PageCurrent account'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account Management/HomePage/Btn_Home PageCurrent account'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/Btn_CopyIBAN1'), 30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/Btn_CopyIBAN1'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_View all'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_SelectCredit'), 30)

enterTextViaMobileType(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/txt_Enter_To amount'), inputAmountTO, 
    200)

Thread.sleep(800)

Mobile.scrollToText('From amount')

enterTextViaMobileType(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_Enter_From amount'), inputAmountFrom, 
    30)

Thread.sleep(800)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Apply Filter button'), 30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Apply Filter button'), 30)

WebUI.delay(3)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Reset'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Reset'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ApplyFilterAfterReset'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ApplyFilterAfterReset'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_box_Last 7 Days'), 30)

boolean ownTransferVisible = Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Select_Own transfer'), 
    30)

if (ownTransferVisible) {
    Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Select_Own transfer'), 30)
} else {
    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/Btn_box_This month'), 30)

    Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/Btn_box_This month'), 30)

    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Select_Own transfer'), 
        30)

    Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/btn_Select_Own transfer'), 30)
}

Mobile.delay(5)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Cross_Closebutton'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Cross_Closebutton'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Download statement'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Download statement'), 30)

Mobile.delay(1)

//Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.executeScript('mobile: type', [('text') : String.valueOf(text.charAt(i))])

        Thread.sleep(delayMs)
    }
}


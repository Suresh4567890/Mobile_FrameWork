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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import io.appium.java_client.ios.IOSDriver as IOSDriver
//import io.appium.java_client.MobileElement as MobileElement
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import org.openqa.selenium.interactions.PointerInput as PointerInput
import org.openqa.selenium.interactions.Sequence as Sequence
import java.time.Duration as Duration

//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmountFrom = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String inputAmountTO = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 2)

String FromAmount = '1'

WebUI.delay(15)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

WebUI.delay(4)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_HomePage CurrentAccountClick'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_HomePage CurrentAccountClick'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_CopyIBAN'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_CopyIBAN'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/Btn_viewAll'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Filter(view)'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Filter(view)'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_SelectCredit'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Account Management/Reset/Txt_To Amount'), 
    inputAmountTO, 20)

Thread.sleep(800)
try {
	Mobile.scrollToText('From amount')
} catch (e) {
	e.printStackTrace()
}


enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Account Management/Reset/Txt_From Amount'), 
    inputAmountFrom, 30)

Thread.sleep(800)

try {
    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_keyboard_DoneButton'), 30)
}
catch (Exception e) {
    Mobile.hideKeyboard()

    e.printStackTrace()
} 

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Applyfilter2'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Applyfilter2'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Filter(view)'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Filter(view)'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/Btn_Reset'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/Btn_Reset'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_ApplyfilterAfterReset'), 
    0)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_ApplyfilterAfterReset'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Last 7days'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_Last 7days'), 30)

boolean ownTransferVisible = Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_SelectOwnTransfer'), 
    30)

if (ownTransferVisible) {
    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_SelectOwnTransfer'), 30)
} else {
    Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_This Month'), 30)

    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/btn_This Month'), 30)

    Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_SelectOwnTransfer'), 
        30)

    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_SelectOwnTransfer'), 30)
}

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_CrossButton'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_CrossButton'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Download Statement'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Download Statement'), 30)

//Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_keyboard_DoneButton'), 30)
Mobile.delay(3)

//Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.switchTo().activeElement().sendKeys(String.valueOf(text.charAt(i)))

        Thread.sleep(delayMs)
    }
}


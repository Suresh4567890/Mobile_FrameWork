import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys

//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def typeText = { String text ->
    for (char c : text.toCharArray()) {
        driver.switchTo().activeElement().sendKeys(String.valueOf(c))

        Thread.sleep(200)
    }
}

def hideKeyboard = { 
    try {
        Mobile.delay(1)

        CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
    }
    catch (Exception e) {
        println('Keyboard already hidden or dismiss failed: ' + e.getMessage())
    } 
}

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

//Mobile.verifyElementNotExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_InboxVerification'), 30)
//Mobile.verifyElementNotExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_EmailVerificationIcon'), 30)
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Bellicon'), 30)

Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Bellicon'), 30)

Mobile.verifyElementText(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_VerificationTab'), 'Notification')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_MessageTab'), 30)

Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_MessageTab'), 30)

boolean noMessagePresent = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/verify_No MessageText'), 
    5, FailureHandling.OPTIONAL)

if (noMessagePresent) {
    Mobile.takeScreenshot()

    println('There is a Message')
} else {
    boolean todayPresent = Mobile.verifyElementText(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/TXT_Today'), 
        'Today', FailureHandling.OPTIONAL)

    if (todayPresent) {
        println('Today section present')
    } else {
        println('Dynamic date section present')
    }
    
    boolean eibMessage = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_EIBank Team'), 
        5, FailureHandling.OPTIONAL)

    boolean relationMessage = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_Relationship Manager'), 
        5, FailureHandling.OPTIONAL)

    if (eibMessage || relationMessage) {
        println('Message list is present')

        if (eibMessage) {
            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_EIBank Team'), 30)
        } else {
            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_Relationship Manager'), 
                30)
        }
        
        Mobile.takeScreenshot()
    } else {
        println('No message cards available')

        Mobile.takeScreenshot()
    }
}

//Mobile.closeApplication()


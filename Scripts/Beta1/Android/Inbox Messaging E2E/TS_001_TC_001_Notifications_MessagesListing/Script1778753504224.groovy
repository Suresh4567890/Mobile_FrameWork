import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

//Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

//Mobile.verifyElementNotExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Inbox'), 30)
//Mobile.verifyElementNotExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Mailicon'), 30)
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_Notification'), 
    'Notification')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 30)

boolean noMessagePresent = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_No MessageText'), 
    5, FailureHandling.OPTIONAL)

if (noMessagePresent) {
    Mobile.takeScreenshot()

    println('There is a message')
} else {
    boolean todayPresent = Mobile.verifyElementText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_Todaytext'), 
        'Today', FailureHandling.OPTIONAL)

    boolean yesterdayPresent = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Verify_YesterdayText'), 
        5, FailureHandling.OPTIONAL)

    if (todayPresent) {
        println('Today section present')
    } else if (yesterdayPresent) {
        println('Yesterday section present')
    } else {
        println('Dynamic date section present')
    }
    
    boolean eibMessage = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectMessageEIBBank'), 
        5, FailureHandling.OPTIONAL)

    boolean relationMessage = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectRelationManagerMessage'), 
        5, FailureHandling.OPTIONAL)

    if (eibMessage || relationMessage) {
        println('Message list is present')

        if (eibMessage) {
            Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectMessageEIBBank'), 
                30)
        } else {
            Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectRelationManagerMessage'), 
                30)
        }
        
        Mobile.takeScreenshot()

        Mobile.pressBack()
    } else {
        println('No message cards available')

        Mobile.takeScreenshot()
    }
}

//Mobile.closeApplication()


import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

//Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)


JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

String validetext = 'Relation'

String Random = 'soon'


def typeText = { String text ->
    for (int i = 0; i < text.length(); i++) {
        js.executeScript('mobile: type', [('text') : String.valueOf(text.charAt(i))])

        Thread.sleep(300)
    }
}


def hideKeyboard = { 
    try {
        Mobile.hideKeyboard()
    }
    catch (Exception e) {
        println('Keyboard already hidden')
    } 
}


Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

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

    println('No Message found') 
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
    
    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_SearchText'), 30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_SearchText'), 30)

    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SearchEnterName'), 
        30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SearchEnterName'), 30)

    typeText(Random)

    Mobile.delay(1)

    hideKeyboard()

    Mobile.delay(1)

    Mobile.verifyElementText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Verify_No search results found'), 
        'No search results found')

    try {
        Mobile.clearText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SearchEnterName'), 30)
    }
    catch (Exception e) {
        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_ClearXbutton'), 30)
    } 
    
    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SearchEnterName'), 30)

    typeText(validetext)

    Mobile.delay(1)

    hideKeyboard()

    Mobile.delay(1)

    boolean firstMsg = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectMessageEIBBank'), 
        5, FailureHandling.OPTIONAL)

    boolean relationMessage = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_SelectRelation'), 
        5, FailureHandling.OPTIONAL)

    if (firstMsg || relationMessage) {
        println('Message search result present')

        if (firstMsg) {
            Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_SelectMessageEIBBank'), 
                30)
        } else {
            Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_SelectRelation'), 30)
        }
        
        Mobile.takeScreenshot()

        Mobile.pressBack()
    } else {
        println('No valid search result found')

        Mobile.takeScreenshot()
    }
}


//Mobile.closeApplication()
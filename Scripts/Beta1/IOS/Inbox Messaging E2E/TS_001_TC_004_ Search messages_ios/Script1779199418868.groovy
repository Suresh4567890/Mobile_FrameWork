import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable

//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String validetext = 'Relation'

String Random = 'soon'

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
        println('Keyboard already hidden')
    } 
}

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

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

    println('No Message Found') 
} else {
    boolean todayPresent = Mobile.verifyElementText(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/TXT_Today'), 
        'Today', FailureHandling.OPTIONAL)

    if (todayPresent) {
        println('Today section present')
    } else {
        println('Dynamic date section present')
    }
    
    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/Btn_SearchBox'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/Btn_SearchBox'), 30)

    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/btn_SearchEnterTxt'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/btn_SearchEnterTxt'), 30)

    typeText(Random)

    Mobile.delay(1)

    hideKeyboard()

    Mobile.delay(1)

    Mobile.verifyElementText(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/verify_No search results foundMessage'), 
        'No search results found')

    try {
        Mobile.clearText(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/btn_SearchEnterTxt'), 30)
    }
    catch (Exception e) {
        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/btn_ClearXbutton'), 30)
    } 
    
    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/2Delete_flow/btn_SearchEnterTxt'), 30)

    typeText(validetext)

    Mobile.delay(1)

    hideKeyboard()

    Mobile.delay(1)

    boolean firstMsg = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_EIBank Team'), 
        5, FailureHandling.OPTIONAL)

    boolean relationMessage = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_Relationship Manager'), 
        5, FailureHandling.OPTIONAL)

    if (firstMsg || relationMessage) {
        println('Search result message present')

        if (firstMsg) {
            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_EIBank Team'), 30)
        } else {
            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Message_Relationship Manager'), 
                30)
        }
        
        Mobile.takeScreenshot()

    } else {
        println('No valid search result found')

        Mobile.takeScreenshot()
    }
}

//Mobile.closeApplication()
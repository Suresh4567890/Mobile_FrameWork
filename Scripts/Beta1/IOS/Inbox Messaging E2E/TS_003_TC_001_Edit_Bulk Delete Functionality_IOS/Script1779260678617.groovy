import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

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
    boolean editpresent = Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Edit'), 
        5, FailureHandling.OPTIONAL)

    if (editpresent) {
        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Edit'), 30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_1st MsgSelect_delete'), 30)

        Mobile.delay(2)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_1st MsgSelect_delete'), 30)

        Mobile.delay(2)

        try {
            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_2nd MsgSelect_delete'), 30)

            Mobile.delay(2)

            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_2nd MsgSelect_delete'), 30)
        }
        catch (def e) {
            e.printStackTrace()
        } 
        
        String howManySelectDelete = Mobile.getText(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/Gettxt_Howmay_SelectedForDeleted'), 
            30)

        println('Selected items count : ' + howManySelectDelete)

        Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_selectall_checkbox'), 
            30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_selectall_checkbox'), 30)

        String updatedCount = Mobile.getText(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/Gettxt_Howmay_SelectedForDeleted'), 
            30)

        println('Updated selected count : ' + updatedCount)

        String countOnly = updatedCount.replaceAll('[^0-9]', '')

        int selectedCount = countOnly ? countOnly.toInteger() : 0

        if (selectedCount == 0) {
            println('No messages selected, tapping Select All again')

            Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_selectall_checkbox'), 30)
        } else {
            println('Messages already selected : ' + selectedCount)
        }
        
        Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

        Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Not now'), 30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Not now'), 30)

        Mobile.delay(3)

        Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

        Mobile.delay(2)

        Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Confirm_Delete'), 30)

        Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Confirm_Delete'), 30)
		
		Mobile.delay(4)

        boolean noMsg = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/verify_NoMessage'), 
            5, FailureHandling.OPTIONAL)

        if (noMsg) {
            println('No Message displayed')
        } else {
            println('Messages still available')
        }
        
        Mobile.takeScreenshot()
    }
}
Mobile.delay(2)
//Mobile.closeApplication()
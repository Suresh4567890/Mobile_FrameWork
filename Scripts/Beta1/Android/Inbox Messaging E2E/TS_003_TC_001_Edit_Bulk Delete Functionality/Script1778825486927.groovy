import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

//Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)
JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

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

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_Notification'), 'Notification')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 30)

boolean noMessagePresent = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_No MessageText'), 
    5, FailureHandling.OPTIONAL)

if (noMessagePresent) {
    Mobile.takeScreenshot()

    println('No Message found')
    
} else {
    boolean editpresent = Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_Edit'), 
        5, FailureHandling.OPTIONAL)

    if (editpresent) {
        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Btn_Edit'), 30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/Btn_Sel_Msg_Delete1'), 30)
		Mobile.delay(2)
		Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/Btn_Sel_Msg_Delete1'), 30)
		Mobile.delay(2)
		try {
			Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/Btn_Sel_Msg_Delete2'), 30)
			Mobile.delay(2)
			Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/Btn_Sel_Msg_Delete2'), 30)
		} catch (e) {
			e.printStackTrace()
		}
       
        String howManySelectDelete = Mobile.getText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Gettxt_HowMany_SelectForDeleted'), 
            30)

        println('Selected items count : ' + howManySelectDelete)

        Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SelectAll_ForDelete(or)deselect'), 
            30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/btn_SelectAll_ForDelete(or)deselect'), 
            30)

        String updatedCount = Mobile.getText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/3Delete_Flow/Gettxt_HowMany_SelectForDeleted'), 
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
        
        Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

        Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Not now'), 
            30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Not now'), 30)

        Mobile.delay(3)

        Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

        Mobile.delay(2)

        Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_ConfirmDelete'), 
            30)

        Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_ConfirmDelete'), 30)
		Mobile.delay(4)
        boolean noMsg = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_No MessageText'), 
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
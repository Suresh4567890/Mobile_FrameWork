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

WebUI.callTestCase(findTestCase('Alpha/Android Emulator/Login/TC_002_User Login_Emulator'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String accounttype1 = 'Current'

String accounttype2 = 'Saving'

String Status = 'Transaction Submitted successfully'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_Own account transfer'), 
    30)

Mobile.takeScreenshot()

// The below comment script is for search the type of Account (Current) 004 case contain all refer over there
/*Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_SearchBox'), 
    0, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/btn_CURRENT AC'), 30)

Mobile.delay(1)

for (char c : accounttype1.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.delay(1)

Mobile.hideKeyboard()

// The below comment script is for search the type of Account (Saving)004 case contain all refer over there
 * Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_SearchBox'), 
    0, FailureHandling.STOP_ON_FAILURE)
Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_SAVING BANK AC'),
	0, FailureHandling.STOP_ON_FAILURE)

Mobile.delay(1)

for (char c : accounttype2.toCharArray()) {
	String command = 'adb shell input text ' + c

	Runtime.getRuntime().exec(command).waitFor()

	Thread.sleep(300)
}

Mobile.delay(1)

Mobile.hideKeyboard()
*/
//Here i given Xpath as manual begins with 14 may be the amount is changed means need to chnage xpath
TestObject account = new TestObject()

account.addProperty('xpath', ConditionType.EQUALS, '//android.view.ViewGroup[contains(@content-desc,\'CURRENT A/C\') and contains(@content-desc,\', 19\')]')

Mobile.tap(account, 10)

enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    inputAmount, 200)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Purpose Of Payment/Btn_Educational Support'), 
    30)

Mobile.takeScreenshot()

enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Purpose Of Payment/Txt_Write a note to the recipient'), 
    optionalMessage, 200)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Btn_Transfer now'), 
    30)

Mobile.takeScreenshot()

TestObject objGetting = findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Gettxt_Transaction successful')

TestObject objGetting1 = findTestObject('Alpha/Android_Emulator/Account to Account/Changing From_To_Accounts/Gettxt_Transaction Submitted')

TestObject objGetting2 = findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Gettx_transaction Submitted successfully')

String message = null

if (Mobile.waitForElementPresent(objGetting, 5)) {
    message = Mobile.getText(objGetting, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, transactStatus)
} else if (Mobile.waitForElementPresent(objGetting1, 5)) {
    message = Mobile.getText(objGetting1, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, TransactStatus)
} else if (Mobile.waitForElementPresent(objGetting2, 5)) {
    message = Mobile.getText(objGetting2, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, Status)
} else {
    KeywordUtil.markFailedAndStop('No transaction status message found on screen')
}

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/Btn_Go to dashboard'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_clickprofileTD'), 
    30)

Mobile.takeScreenshot()

Mobile.delay(2)

scrollAndTapADB(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'))

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_confirm logout'), 
    30)

Mobile.delay(2)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_confirm logout'), 30)

Mobile.takeScreenshot()

def enterTextViaADB(TestObject object, String text, int delayMs = 200) {
    Mobile.tap(object, 5)

    Mobile.delay(2)

    for (char c : text.toCharArray()) {
        String command = 'adb shell input text ' + c

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(delayMs)
    }
    
    Mobile.delay(1)

    Mobile.hideKeyboard()
}

def scrollAndTapADB(TestObject object) {
    if (Mobile.verifyElementVisible(object, 2, FailureHandling.OPTIONAL)) {
        println('Element already visible, no scroll needed')

        Mobile.tap(object, 5)

        return null
    }
    
    println('Scrolling down once using ADB...')

    try {
        String command = 'adb shell input swipe 540 1500 540 500 500'

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(1500)

        Mobile.waitForElementPresent(object, 10)

        Mobile.delay(1)

        if (Mobile.verifyElementVisible(object, 5, FailureHandling.OPTIONAL)) {
            println('Element now visible after scroll, tapping...')

            Mobile.tap(object, 5)

            println('Scroll and tap completed successfully')
        } else {
            println('WARNING: Element still not visible after scroll, attempting tap anyway')

            Mobile.tap(object, 5)
        }
    }
    catch (Exception e) {
        println('Scroll process encountered error: ' + e.getMessage())

        println('Attempting direct tap...')

        try {
            Mobile.tap(object, 5)
        }
        catch (Exception e2) {
            println('Direct tap also failed: ' + e2.getMessage())
        } 
    } 
}
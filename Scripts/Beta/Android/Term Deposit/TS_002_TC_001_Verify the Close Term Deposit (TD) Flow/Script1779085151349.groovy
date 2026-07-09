import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Nickname_XL = findTestData('TermDeposit').getValue('Nickname', 1)

println('Nickname_XL: ' + Nickname_XL)

//import io.appium.java_client.MobileElement
// ✅ Only this import needed for BrowserStack session naming
WebUI.callTestCase(findTestCase('Beta/Android/Term Deposit/Login/signIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.delay(3)

// Validate 'Close TD' is enable
Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/tab_Close TD'), 10)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/tab_Close TD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/tab_Close TD'), 30)

// Get/Validate Close term deposit details
Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Close term deposit'), 30)

String get_Closetermdeposit = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Close term deposit'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Closetermdeposit, 'Close term deposit')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Payout details'), 30)

String get_txt_Payoutdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Payout details'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_txt_Payoutdetails, 'Payout details')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Principal amount'), 30)

String get_Principalamount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Principal amount'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Original tenure'), 30)

String get_Originaltenure = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Original tenure'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Contracted interest rate'), 
    30)

String get_Contractedinterestrate = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Contracted interest rate'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Early termination interest rate'), 
    30)

String get_Earlyterminationinterestrate = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Early termination interest rate'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Interest earned'), 30)

String get_Interestearned = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Interest earned'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Final payout amount'), 30)

String get_Finalpayoutamount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Final payout amount'), 
    5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Payout account'), 30)

String get_Payoutaccount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Payout account'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Payoutaccount, 'Payout account')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Current account'), 30)

String get_Currentaccount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Current account'), 
    5)

println('get_Currentaccount: ' + get_Currentaccount)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Balance'), 30)

String get_Balance = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Balance'), 5)

println('get_Balance: ' + get_Balance)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt AccountNo'), 30)

String get_AccountNo = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt AccountNo'), 5)

println('get_AccountNo: ' + get_AccountNo)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 6, 1, get_AccountNo)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_Current acc navigation'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_Current acc navigation'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_Close icon Select payout account popup'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_Close icon Select payout account popup'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/check_acknowledge CheckBox'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/check_acknowledge CheckBox'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Submit CloseTD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Submit CloseTD'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Review details'), 30)

String get_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Review details'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Reviewdetails, 'Review details')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Premature closure summary'), 
    30)

String get_Prematureclosuresummary = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Premature closure summary'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Prematureclosuresummary, 'Premature closure summary')

Mobile.delay(3)

// Review deatils validation
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Principal amount(Review details)'), 
    30)

String get_Principalamount_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Principal amount(Review details)'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Principalamount_Reviewdetails, get_Principalamount)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Original tenure(Review details)'), 
    30)

String get_Originaltenure_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Original tenure(Review details)'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Originaltenure_Reviewdetails, get_Originaltenure)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Contracted interest rate(Review details)'), 
    30)

String get_Contractedinterestrate_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Contracted interest rate(Review details)'), 
    5)

println('get_Contractedinterestrate_Reviewdetails: ' + get_Contractedinterestrate_Reviewdetails)

//CustomKeywords.'data.Validation.validate'(get_Contractedinterestrate_Reviewdetails, get_Contractedinterestrate)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Early termination interest rate(Review details)'), 
    30)

String get_Earlyterminationinterestrate_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Early termination interest rate(Review details)'), 
    5)

println('get_Earlyterminationinterestrate_Reviewdetails: ' + get_Earlyterminationinterestrate_Reviewdetails)

//CustomKeywords.'data.Validation.validate'(get_Earlyterminationinterestrate_Reviewdetails, get_Earlyterminationinterestrate)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Interest earned(Review details)'), 
    30)

String get_Interestearned_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Interest earned(Review details)'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Interestearned_Reviewdetails, get_Interestearned)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Final payout amount(Review details)'), 
    30)

String get_Finalpayoutamount_Reviewdetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Final payout amount(Review details)'), 
    5)

CustomKeywords.'data.Validation.validate1'(get_Finalpayoutamount_Reviewdetails, get_Finalpayoutamount)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Confirm(Review details)'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Confirm(Review details)'), 30)

// Enter password
String password = GlobalVariable.password

// Get driver
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_password(first) Close TD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/tap_password(first) Close TD'), 30)

Mobile.delay(2)

// Type password character by character (BrowserStack compatible)
for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(300)
}

// Extra wait after typing to ensure all characters are entered
Mobile.delay(2)

// ✅ Robust keyboard dismissal after password - Method 1: hideKeyboard()
try {
    Mobile.hideKeyboard()

    Mobile.delay(2)

    println('Password keyboard - Method 1 success: hideKeyboard()')
}
catch (Exception e) {
    println('Password keyboard - Method 1 failed: ' + e.getMessage())
} 

// ✅ Robust keyboard dismissal after password - Method 2: executeScript keycode
try {
    driver.executeScript('mobile: pressKey', [('keycode') : 4])

    Mobile.delay(2)

    println('Password keyboard - Method 2 success: keycode 4')
}
catch (Exception e) {
    println('Password keyboard - Method 2 failed: ' + e.getMessage())
} 

// ✅ Robust keyboard dismissal after password - Method 3: Tap blank area using Actions
try {
    Actions actions = new Actions(driver)

    actions.moveToLocation(200, 200)

    actions.click()

    actions.perform()

    Mobile.delay(2)

    println('Password keyboard - Method 3 success: tap outside')
}
catch (Exception e) {
    println('Password keyboard - Method 3 failed: ' + e.getMessage())
} 

// Extra buffer for Samsung One UI keyboard animation
Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Close TD Success msg'), 30)

String get_CloseTD_SuccessMsg = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/get_txt Close TD Success msg'), 
    5)

//CustomKeywords.'data.Validation.validate1'(get_CloseTD_SuccessMsg, get_Finalpayoutamount)
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Close TD/btn_Go to dashboard'), 30)

Mobile.delay(4)

// Accounts Validation
Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Accounts'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Accounts'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Pre mature closure (Accounts)'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Pre mature closure (Accounts)'), 30)

String Transactiondetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction details'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction details'), 'Transaction details')

String TransactionID = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_Transaction ID'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_Transaction ID'), TransactionID)

println('TransactionID: ' + TransactionID)

String Status = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Status'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Status'), 'Successful')

String Transaction_type = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction type'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction type'), Transaction_type)

String Amount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Amount'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Amount'), Amount)

String From_Acc = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt From'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt From'), From_Acc)

String Date = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Date'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Date'), Date)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

// Final Validation
TestObject validate_FindTD = findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Find your TD')

if (Mobile.waitForElementPresent(validate_FindTD, 10, FailureHandling.OPTIONAL)) {
    String Find_TD = Mobile.getText(validate_FindTD, 30)

    Mobile.verifyEqual(Find_TD.trim(), 'Fund your TD' // Check element visible
        // Scroll Down
        // Start point
        ) // End point
    // Scroll down method
} else {
    println('Element \'Fund your TD\' not present')
}

def scrollAndTapADB(TestObject object) {
    boolean elementFound = false

    int maxScrolls = 8

    for (int i = 0; i < maxScrolls; i++) {
        if (Mobile.verifyElementVisible(object, 3, FailureHandling.OPTIONAL)) {
            elementFound = true

            println('Element found')

            Mobile.tap(object, 10)

            break
        }
        
        println('Scrolling down... Attempt: ' + (i + 1))

        Mobile.swipe(500, 1600, 500, 500)

        Mobile.delay(2)
    }
    
    if (!(elementFound)) {
        assert false : 'Element not found after scrolling'
    }
}


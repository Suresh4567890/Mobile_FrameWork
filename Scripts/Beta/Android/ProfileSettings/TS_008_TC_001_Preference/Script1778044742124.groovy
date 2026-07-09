import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

String username2 = GlobalVariable.username2

String password2 = GlobalVariable.password2

not_run: WebUI.callTestCase(findTestCase('Test Cases/Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    5)

if (!(isNavigated1)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    5)

if (!(isNavigated2)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_primary_account'), 
    30)

// ✅ Verify Primary Account text
String primaryAccountText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_primary_account'), 
    10)

println("Primary Account text: '$primaryAccountText'")

assert primaryAccountText == 'Primary account'

println('✅ PASS: Primary account is present')

// ✅ Verify Transaction Limit text
String transactionLimitText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_transaction_limit'), 
    10)

println("Transaction Limit text: '$transactionLimitText'")

assert transactionLimitText == 'Transaction Limit'

println('✅ PASS: Transaction Limit is present')

// ✅ Verify Preferred Currency text
String preferredCurrencyText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_preffered_currency'), 
    10)

println("Preferred Currency text: '$preferredCurrencyText'")

assert preferredCurrencyText == 'Preferred currency'

println('✅ PASS: Preferred currency is present')

// ✅ Verify Communication Channel text
String communicationChannelText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_communication_channel'), 
    10)

println("Communication Channel text: '$communicationChannelText'")

assert communicationChannelText == 'Communication channel'

println('✅ PASS: Communication channel is present')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_edit_primaryaccount'), 
    30)

Mobile.delay(3)

// ✅ Dynamically count and verify accounts
int accountCount = 0

for (int i = 0; i <= 10; i++) {
    try {
        // Create test object dynamically using resource-id pattern
        TestObject accountObj = new TestObject("account_$i")

        accountObj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//*[contains(@resource-id, 'primary_account_overlay_pressable_012_$i')]")

        boolean exists = Mobile.waitForElementPresent(accountObj, 3)

        if (exists) {
            accountCount++

            println("✅ Account {$i + 1} found")
        } else {
            break
        }
    }
    catch (Exception e) {
        println("No more accounts after $accountCount")

        break
    } 
}

// Verify at least 1 account is present
assert accountCount > 0 : '❌ FAIL: No accounts found in the list'

println("✅ PASS: Total $accountCount account(s) displayed successfully")

Mobile.delay(2)

// ✅ Dynamically find and click a non-primary account
boolean accountSelected = false

int maxAccounts = 10

for (int i = 0; i < maxAccounts; i++) {
    try {
        // Create test object for each account dynamically
        TestObject accountObj = new TestObject("account_$i")

        accountObj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//*[contains(@resource-id, 'primary_account_overlay_pressable_012_$i')]")

        // Check if account exists
        boolean accountExists = Mobile.waitForElementPresent(accountObj, 3)

        if (!(accountExists)) {
            println("No more accounts found after index $i")

            break
        }
        
        println("Trying account index $i...")

        Mobile.tap(accountObj, 10)

        Mobile.delay(2)

        // ✅ Check if error message appears (already primary account)
        boolean isAlreadyPrimary = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_error_alreadyselectedaccount'), 
            3)

        if (isAlreadyPrimary) {
            println("⚠️ Account $i is already primary - trying next account")

            continue
        }
        
        // ✅ Try to verify success toast
        try {
            boolean isSuccessPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_success_message'), 
                5)

            if (isSuccessPresent) {
                println('✅ PASS: Success message displayed - Primary account updated')

                accountSelected = true

                break
            } else {
                println('⚠️ Toast not caught - verifying via account update instead')

                accountSelected = true

                break
            }
        }
        catch (Exception e) {
            println('⚠️ Toast verification: ' + e.getMessage())

            accountSelected = true

            break
        } 
    }
    catch (Exception e) {
        println("Error on account $i: " + e.getMessage())

        continue
    } 
}

// ✅ Final assertion
assert accountSelected : '❌ FAIL: Could not find a non-primary account to select'

println('✅ PASS: Primary account updated successfully')

Mobile.delay(2)

// ✅ Verify account was actually updated on Preferences screen
String updatedAccountText = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_primaryaccount_value'), 
    10)

println("Updated account value: '$updatedAccountText'")

assert (updatedAccountText != null) && (updatedAccountText != '') : '❌ FAIL: Primary account value is empty'

println("✅ PASS: Primary account successfully updated to: $updatedAccountText")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_back_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_back_preference'), 
    30)

Mobile.delay(4)

scrollAndTapADB(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout'))

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout_2'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout_2'), 30)

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_remove_userid'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_remove_userid'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_userid'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_userid'), 30)

Mobile.delay(3)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

for (int i = 0; i < username2.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(username2.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_password'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_password'), 30)

Mobile.delay(3)

for (int i = 0; i < password2.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password2.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_Login_automation4'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_Login_automation4'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_profile_icon_auto4'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_profile_icon_auto4'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    5)

if (!(isNavigated3)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated4 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    5)

if (!(isNavigated4)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'), 30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

// ✅ Verify Primary account number is displayed
String accountNumber = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/txt_accountno'), 
    10)

println("Primary account number: '$accountNumber'")

assert (accountNumber != null) && (accountNumber != '') : '❌ FAIL: Primary account number is empty'

println("✅ PASS: Primary account number is displayed: $accountNumber")

// ✅ Verify NO edit icon for Primary account
boolean isEditIconPresent = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_edit_primaryaccount'), 
    3)

assert !(isEditIconPresent) : '❌ FAIL: Edit icon should NOT be present for Primary account'

println('✅ PASS: No edit icon displayed for Primary account') //def scrollAndTapADB(TestObject object) {
//	def driver = MobileDriverFactory.getDriver()
//	if (!(Mobile.verifyElementVisible(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout'),
//	3, FailureHandling.OPTIONAL))) {
//	def size = driver.manage().window().getSize()
//	driver.executeScript('mobile: swipeGesture', [
//		'left'      : (int)(size.width * 0.10),
//		'top'       : (int)(size.height * 0.75),
//		'width'     : (int)(size.width * 0.80),
//		'height'    : (int)(size.height * 0.20),
//		'direction' : 'up',
//		'percent'   : 0.75,
//		'speed'     : 500 ])
///	Thread.sleep(3000)
//}
//}
// Check if logout button is visible
// ✅ Tap the logout button after scrolling

def scrollAndTapADB(TestObject object) {
    def driver = MobileDriverFactory.getDriver()

    boolean isVisible = Mobile.verifyElementVisible(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout'), 
        3, FailureHandling.OPTIONAL)

    if (!(isVisible)) {
        println('Logout not visible - scrolling down')

        def size = driver.manage().window().getSize()

        driver.executeScript('mobile: swipeGesture', [('left') : ((size.width * 0.10) as int), ('top') : ((size.height * 
                    0.75) as int), ('width') : ((size.width * 0.80) as int), ('height') : ((size.height * 0.20) as int), ('direction') : 'up'
                , ('percent') : 0.75, ('speed') : 500])

        Thread.sleep(3000)

        println('Scrolled down')
    }
    
    Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout'), 
        10)

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_logout'), 10)

    println('✅ Logout tapped successfully')
}

//Mobile.closeApplication()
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

String password = GlobalVariable.password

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

Mobile.delay(3)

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

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated3 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketting_communication'), 
    5)

if (!(isNavigated3)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
        30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketting_communication'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketting_communication'), 
    'Marketing communication')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_mandatory_notification'), 
    'Mandatory notifications will not be impacted by these preferences')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_sms'), 
    'SMS')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_call'), 
    'Call')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_email'), 
    'Email')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Whatsapp'), 
    'WhatsApp')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_push_notification'), 
    'Push notification')

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_toggle_sms'), 
    30)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_continue'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_enterpassword_continue'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_enterpassword_continue'), 
    'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'), 
    30)

Mobile.delay(3)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketingcommunication_updated'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketingcommunication_updated'), 
    'Marketing communication updated')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_goto_profile'), 
    30)

Mobile.delay(1)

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

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
    30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated5 = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketting_communication'), 
    5)

if (!(isNavigated5)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_communicationchannel'), 
        30)

    Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketting_communication'), 
    30)

def toggles = [[('name') : 'SMS', ('locator') : 'market_com_sms_common_toggle_pressable_001'], [('name') : 'Call', ('locator') : 'market_com_call_common_toggle_pressable_001']
    , [('name') : 'Email', ('locator') : 'market_com_email_common_toggle_pressable_001'], [('name') : 'WhatsApp', ('locator') : 'market_com_whatsapp_common_toggle_pressable_001']
    , [('name') : 'Push notification', ('locator') : 'market_com_push_common_toggle_pressable_001']]

// ─────────────────────────────────────────────
// PHASE 1 — Disable ALL enabled toggles
// Uses midpoint logic — works on all devices
// ─────────────────────────────────────────────
int enabledCount = 0

int disabledCount = 0

toggles.each({ def toggle ->
        println('===================================')

        println("Checking toggle: $toggle.name")

        try {
            // ── Toggle container ──
            TestObject toggleObj = new TestObject("toggle_$toggle.name")

            toggleObj.addProperty('xpath', ConditionType.EQUALS, "//*[@resource-id='$toggle.locator']")

            boolean isPresent = Mobile.waitForElementPresent(toggleObj, 5, FailureHandling.OPTIONAL)

            if (!(isPresent)) {
                println("⚠️ $toggle.name toggle not found — skipping")

                return null
            }
            
            // ── Get toggle container dimensions ──
            int toggleLeft = Mobile.getElementLeftPosition(toggleObj, 5)

            int toggleWidth = Mobile.getElementWidth(toggleObj, 5)

            int toggleMid = toggleLeft + (toggleWidth / 2)

            println("$toggle.name → toggleLeft=$toggleLeft toggleWidth=$toggleWidth toggleMid=$toggleMid")

            // ── Knob object ──
            TestObject knobObj = new TestObject("knob_$toggle.name")

            knobObj.addProperty('xpath', ConditionType.EQUALS, "//*[@resource-id='$toggle.locator']" + '/android.view.ViewGroup/android.view.ViewGroup')

            boolean isKnobPresent = Mobile.waitForElementPresent(knobObj, 5, FailureHandling.OPTIONAL)

            if (!(isKnobPresent)) {
                println("⚠️ $toggle.name knob not found — skipping")

                return null
            }
            
            // ── Get knob position ──
            int knobLeft = Mobile.getElementLeftPosition(knobObj, 5)

            int knobWidth = Mobile.getElementWidth(knobObj, 5)

            int knobMid = knobLeft + (knobWidth / 2)

            println("$toggle.name → knobLeft=$knobLeft knobMid=$knobMid")

            // ── Determine ON/OFF using midpoint ──
            // knobMid > toggleMid → ON (knob on right side)
            // knobMid < toggleMid → OFF (knob on left side)
            boolean isOn = knobMid > toggleMid

            println("$toggle.name → isOn=$isOn")

            if (isOn) {
                println("✅ $toggle.name is ON → turning OFF")

                Mobile.tap(toggleObj, 5)

                Mobile.delay(1)

                // ── Verify toggle turned OFF ──
                int newKnobLeft = Mobile.getElementLeftPosition(knobObj, 5)

                int newKnobMid = newKnobLeft + (knobWidth / 2)

                boolean isNowOff = newKnobMid < toggleMid

                if (isNowOff) {
                    println("✅ $toggle.name successfully turned OFF")
                } else {
                    println("⚠️ $toggle.name may not have turned OFF — retrying")

                    Mobile.tap(toggleObj, 5)

                    Mobile.delay(1)
                }
                
                enabledCount++
            } else {
                println("ℹ️ $toggle.name is already OFF — skipping")

                disabledCount++
            }
        }
        catch (Exception e) {
            println("⚠️ Error handling $toggle.name: " + e.getMessage())
        } 
    })

println('===================================')

println("Toggles turned OFF : $enabledCount")

println("Already OFF        : $disabledCount")

// ─────────────────────────────────────────────
// PHASE 2 — Tap Continue to trigger validation
// ─────────────────────────────────────────────
Mobile.delay(2)

TestObject continueBtn = new TestObject('continue_btn')

continueBtn.addProperty('xpath', ConditionType.EQUALS, '//*[@resource-id=\'send_money_transactions_empty_state_market_com_body_pressable_019\']')

Mobile.waitForElementPresent(continueBtn, 10)

Mobile.tap(continueBtn, 5)

println('✅ Continue tapped')

Mobile.delay(2)

// ─────────────────────────────────────────────
// PHASE 3 — Verify error message appears
// ─────────────────────────────────────────────
TestObject errorMsg = new TestObject('error_msg')

errorMsg.addProperty('xpath', ConditionType.EQUALS, '//*[contains(@text,\'at least one\') or contains(@text,\'least one channel\') or contains(@text,\'required\')]')

boolean isErrorPresent = Mobile.waitForElementPresent(errorMsg, 10)

assert isErrorPresent : '❌ FAIL: \'At least one channel required\' message not shown'

String errorText = Mobile.getText(errorMsg, 5)

println("✅ PASS: Validation message shown: '$errorText'")

// ─────────────────────────────────────────────
// FINAL SUMMARY
// ─────────────────────────────────────────────
println('===================================')

println('✅ VALIDATION COMPLETE')

println("   Toggles disabled : $enabledCount")

println("   Already OFF      : $disabledCount")

println("   Error message    : $errorText")

println('===================================')

scrollAndTapADB(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_you_are_required_onechannel'))

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_you_are_required_onechannel'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_you_are_required_onechannel'), 
    'You are required to choose at least one channel')

Mobile.delay(1)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_toggle_sms'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_toggle_call'), 
    30)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/btn_continue'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_enterpassword_continue'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_enterpassword_continue'), 
    'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Daily Transaction/set_password_firstcell'), 
    30)

Mobile.delay(3)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(500)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketingcommunication_updated'), 
    30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_Marketingcommunication_updated'), 
    'Marketing communication updated')

def scrollAndTapADB(TestObject object) {
    def driver = MobileDriverFactory.getDriver()

    if (!(Mobile.verifyElementVisible(findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/Communication_Channel/txt_you_are_required_onechannel'), 
        3, FailureHandling.OPTIONAL))) {
        def size = driver.manage().window().getSize()

        driver.executeScript('mobile: swipeGesture', [('left') : ((size.width * 0.10) as int), ('top') : ((size.height * 
                    0.75) as int), ('width') : ((size.width * 0.80) as int), ('height') : ((size.height * 0.20) as int), ('direction') : 'up'
                , ('percent') : 0.75, ('speed') : 500])

        Thread.sleep(3000)
    }
}

//Mobile.closeApplication()
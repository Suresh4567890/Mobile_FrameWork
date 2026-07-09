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
import com.kms.katalon.core.mobile.keyword.internal.MobileAbstractKeyword as MobileAbstractKeyword
//new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
//latest
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent

not_run: WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/togglebtnBiometric'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/togglebtnBiometric'), 30)

Mobile.delay(3)

// ✅ CORRECT BrowserStack executor — action is "biometric", argument is "biometricMatch"
driver.executeScript('browserstack_executor: {"action":"biometric", "arguments": {"biometricMatch": "pass"}}')

println('✅ Biometric pass sent via BrowserStack executor')

Mobile.delay(2)

//******************************************************************************
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btnFingerPrint'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btnFingerPrint'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/pass_biometri'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/pass_biometri'), 30)

String txtEnabled = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/txt_enabled_biometric'), 
    5)

println(txtEnabled)

Mobile.verifyEqual(txtEnabled, 'Enabled')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/togglebtnBiometric'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/togglebtnBiometric'), 30)

Mobile.delay(3)

// ✅ CORRECT BrowserStack executor — action is "biometric", argument is "biometricMatch"
driver.executeScript('browserstack_executor: {"action":"biometric", "arguments": {"biometricMatch": "pass"}}')

println('✅ Biometric pass sent via BrowserStack executor')

Mobile.delay(2)

//******************************************************************************
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btnFingerPrint'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btnFingerPrint'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/pass_biometri'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/pass_biometri'), 30)

String txtDisabled = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/txt_Disabled'), 
    10)

println(txtDisabled)

Mobile.verifyEqual(txtDisabled, 'Disabled')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_back_Security'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_back_Security'), 30)

Mobile.scrollToText('Log out')

//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/lnk_logout'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/lnk_logout'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_logout2'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_logout2'), 30)

String password = GlobalVariable.password

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/passcodetxtBx'), 
    10)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/passcodetxtBx'), 30)

//
//
for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(500)
}

//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_Relogin'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/biometric_authentication_enable/btn_Relogin'), 30)

//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnkSecurity'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/lnk_changePasscode'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_changePasscode'), 
    30)

String headingChangePasscode = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_changePasscode'), 
    5)

println(headingChangePasscode)

Mobile.verifyEqual(headingChangePasscode, 'Change passcode')

//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/btn_back_changePasscode'), 
    30)

String txtSecurity = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_Manage_Security_Settings/txt_security'), 
    5)

println(txtSecurity)

Mobile.verifyEqual(txtSecurity, 'Security')


import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

String username = GlobalVariable.username

String password = GlobalVariable.password

String Mobilenum = GlobalVariable.MobileNumber

String Account = '1235'

Mobile.startApplication(GlobalVariable.apk_path, false)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_SignIn'), 5)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 
    30, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_userId'), 5, FailureHandling.STOP_ON_FAILURE)

for (char c : username.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.hideKeyboard()

Mobile.takeScreenshot()

WebUI.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Forgot_Passcode/btn_Forgot passcode'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Forgot_Passcode/btn_Forgot passcode'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Txt_Mobile number'), 30)

for (char c : Mobilenum.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Forgot_Passcode/txt_Account number'), 30)

for (char c : Account.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/btn_Continue'), 30)


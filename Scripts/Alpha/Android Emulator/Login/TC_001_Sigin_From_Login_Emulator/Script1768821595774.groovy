import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import io.appium.java_client.android.AndroidDriver as AndroidDriver

String username = GlobalVariable.username

String password = GlobalVariable.password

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

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

WebUI.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_userId_continue'), 5)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_first passsword digit'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/txt_input_first passsword digit'), 5)

Mobile.delay(2)

for (char c : password.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Sigin_And_Login/btn_password _second signIn'), 5)


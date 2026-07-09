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

String username = GlobalVariable.username

String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

Mobile.clearText(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

for (char c : username.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.takeScreenshot()

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Passcode'), 0, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Passcode'), 0, FailureHandling.STOP_ON_FAILURE)

Mobile.delay(1)

for (char c : password.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Login'), 0)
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
import io.appium.java_client.ios.IOSDriver as IOSDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory

String username = GlobalVariable.username

String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

Mobile.clearText(findTestObject('Alpha/IOS_Browserstack/Login/Login/Txt_Username'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Login/Login/Txt_Username'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Login/Login/Txt_Username'), 30)

Mobile.delay(3)

for (char c : username.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Login/Login/Txt_password'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Login/Login/Txt_password'), 30)

for (char c : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Login/Login/Btn_Login'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Login/Login/Btn_Login'), 30)
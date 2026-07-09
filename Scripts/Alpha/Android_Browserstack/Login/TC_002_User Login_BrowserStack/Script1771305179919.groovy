import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.MobileElement as MobileElement
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import io.appium.java_client.android.AndroidElement as AndroidElement
import org.openqa.selenium.Keys as Keys

String username = GlobalVariable.username

String password = GlobalVariable.password

Mobile.startApplication(GlobalVariable.apk_path, false)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.clearText(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/txt_UserId'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.delay(3)

for (int i = 0; i < username.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(username.charAt(i))])

    Thread.sleep(300)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Passcode'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Passcode'), 30, FailureHandling.STOP_ON_FAILURE)

Mobile.delay(3)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(300)
}

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Login/Direct_Login/Txt_Login'), 30)
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.PointerInput as PointerInput
import org.openqa.selenium.interactions.Sequence as Sequence
import java.time.Duration as Duration

//Mobile.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

WebUI.delay(5)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.delay(5)

def driver = MobileDriverFactory.getDriver()

def size = driver.manage().window().getSize()

int startX = ((size.width * 0.80) as int)

int endX = ((size.width * 0.20) as int)

int centerY = ((size.height * 0.35) as int)

for (int i = 0; i < 5; i++) {
    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, 'finger')

    Sequence swipe = new Sequence(finger, 0)

    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, centerY))

    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))

    swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), startX, centerY))

    swipe.addAction(finger.createPointerMove(Duration.ofMillis(1200), PointerInput.Origin.viewport(), endX, centerY))

    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()))

    driver.perform([swipe])

    Thread.sleep(2000)
}

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/BackToDashboard_And_Logout/btn_clickprofileTD'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/BackToDashboard_And_Logout/btn_clickprofileTD'), 30)

Mobile.delay(2)

if (!(Mobile.verifyElementVisible(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'), 
    3, FailureHandling.OPTIONAL))) {
    int centerX = ((size.width * 0.5) as int)

    int startY = ((size.height * 0.80) as int)

    int endY = ((size.height * 0.40) as int)

    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, 'finger')

    Sequence scroll = new Sequence(finger, 0)

    scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY))

    scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))

    scroll.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), centerX, startY))

    scroll.addAction(finger.createPointerMove(Duration.ofMillis(1200), PointerInput.Origin.viewport(), centerX, endY))

    scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()))

    driver.perform([scroll])

    Thread.sleep(1500)
}

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'), 5)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Banking Dashboard/btn_logout(Cancel)'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Banking Dashboard/btn_logout(Cancel)'), 30)

Mobile.delay(5)

Mobile.closeApplication()
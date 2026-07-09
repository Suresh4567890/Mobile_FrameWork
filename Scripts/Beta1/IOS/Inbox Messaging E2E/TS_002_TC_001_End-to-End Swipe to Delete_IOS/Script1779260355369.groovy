import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import io.appium.java_client.AppiumDriver as AppiumDriver
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.Rectangle as Rectangle

//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)


AppiumDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Bellicon'), 30)

Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_Bellicon'), 30)

Mobile.verifyElementText(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_VerificationTab'), 'Notification')

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_MessageTab'), 30)

Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/btn_MessageTab'), 30)

boolean noMessagePresent = Mobile.verifyElementExist(findTestObject('Beta1/IOS/InboxMessaging E2E/1NotificatioMessage/verify_No MessageText'), 
    5, FailureHandling.OPTIONAL)

if (noMessagePresent) {
    Mobile.takeScreenshot()

    println('No Message Found') 
} else {
    Mobile.delay(2)

    String firstMessageXpath = ((('(' + '//XCUIElementTypeStaticText[@label=\'EIBank Team\']') + ' | ') + '//XCUIElementTypeStaticText[@label=\'Relationship Manager\']') + 
    ')[1]'

    WebElement firstMessage = driver.findElement(By.xpath(firstMessageXpath))

    Rectangle rect = firstMessage.getRect()

    println('Message Rect : ' + rect)

    int startX = rect.x + ((rect.width * 90) / 100)

    int endX = rect.x + ((rect.width * 10) / 100)

    int y = rect.y + (rect.height / 2)

    println('StartX : ' + startX)

    println('EndX : ' + endX)

    println('Y : ' + y)

    Mobile.swipe(startX, y, endX, y)

    println('First swipe completed')

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Not now'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Not now'), 30)

    Mobile.delay(2)

    WebElement secondMessage = driver.findElement(By.xpath(firstMessageXpath))

    Rectangle rect2 = secondMessage.getRect()

    int startX2 = rect2.x + ((rect2.width * 90) / 100)

    int endX2 = rect2.x + ((rect2.width * 10) / 100)

    int y2 = rect2.y + (rect2.height / 2)

    Mobile.swipe(startX2, y2, endX2, y2)

    println('Second swipe completed')

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Delete'), 30)

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Confirm_Delete'), 30)

    Mobile.tap(findTestObject('Beta1/IOS/InboxMessaging E2E/3Delete_flow/btn_Confirm_Delete'), 30)

    Mobile.takeScreenshot()
}
//Mobile.closeApplication()
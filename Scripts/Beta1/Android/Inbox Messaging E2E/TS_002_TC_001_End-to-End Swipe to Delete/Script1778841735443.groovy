import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.Rectangle as Rectangle
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

//Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)
JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_Bank'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/Btn_Notification(or)Bell icon'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_Notification'), 
    'Notification')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/btn_MessageTap'), 30)

boolean noMessagePresent = Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/1NotificatioMessage/verify_No MessageText'), 
    5, FailureHandling.OPTIONAL)

if (noMessagePresent) {
    Mobile.takeScreenshot()

    println('No Message Found') 
} else {
    Mobile.delay(2)

    String firstMessageXpath = ((('(' + '//android.widget.TextView[contains(@text,\'EIBank Team\')]') + ' | ') + '//android.widget.TextView[contains(@text,\'Relationship Manager\')]') + 
    ')[1]'

    WebElement firstMessage = MobileDriverFactory.getDriver().findElement(By.xpath(firstMessageXpath))

    Rectangle rect = firstMessage.getRect()

    println('Message Rect : ' + rect)

    int startX = rect.x + ((rect.width * 90) / 100)

    int endX = rect.x + ((rect.width * 10) / 100)

    int y = rect.y + (rect.height / 2)

    println('StartX : ' + startX)

    println('EndX : ' + endX)

    println('Y : ' + y)

    Mobile.swipe(startX, y, endX, y)

    println('Swipe completed')

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Not now'), 30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Not now'), 30)

    Mobile.delay(2)

    WebElement secondMessage = MobileDriverFactory.getDriver().findElement(By.xpath(firstMessageXpath))

    Rectangle rect2 = secondMessage.getRect()

    int startX2 = rect2.x + ((rect2.width * 90) / 100)

    int endX2 = rect2.x + ((rect2.width * 10) / 100)

    int y2 = rect2.y + (rect2.height / 2)

    Mobile.swipe(startX2, y2, endX2, y2)

    println('Second swipe completed')

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_Delete'), 30)

    Mobile.delay(2)

    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_ConfirmDelete'), 
        30)

    Mobile.tap(findTestObject('Beta/Android/Pages/Inbox Messaging E2E/2Delete_flow/btn_ConfirmDelete'), 30)

    Mobile.takeScreenshot()
}

//Mobile.closeApplication()
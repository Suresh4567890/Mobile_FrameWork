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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import io.appium.java_client.ios.IOSDriver as IOSDriver
import io.appium.java_client.MobileElement as MobileElement
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import org.openqa.selenium.interactions.PointerInput as PointerInput
import org.openqa.selenium.interactions.Sequence as Sequence
import java.time.Duration as Duration

Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)

IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String Status = 'Transaction Submitted successfully'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful'

String LocalBeneficiary = 'Roshini'

WebUI.delay(5)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/DropDown_Local BankTransfer'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/DropDown_Local BankTransfer'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'), 30)

for (char c : LocalBeneficiary.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.hideKeyboard()

TestObject account = new TestObject()

account.addProperty('xpath', ConditionType.EQUALS, '//XCUIElementTypeStaticText[contains(@label,"AE")]')

Mobile.tap(account, 10)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_FromSavingAcc_ChangeButton'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_FromSavingAcc_ChangeButton'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/DropDown_SelecFrom_AccountList'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/DropDown_SelecFrom_AccountList'), 
    30)

try {
    Mobile.tap(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn- Select'), 
        30)
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Chnage_ToAccount'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Chnage_ToAccount'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn- Select'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn- Select'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/txt_EnterAmount'), 
    inputAmount, 200)

try {
    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_keyboard_DoneButton'), 30)
}
catch (Exception e) {
    Mobile.hideKeyboard()

    e.printStackTrace()
} 

Mobile.delay(4)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_EducationalSupport'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/txt_Add Not to the Receipt'), 
    optionalMessage, 200)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/Insufficient_Balance/Btn_TransferNow'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/txt_EnterPasscode'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/txt_EnterPasscode'), 30)

Mobile.delay(1)

for (char c : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.delay(6)

Mobile.hideKeyboard()

TestObject objGetting = findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/Insufficient_Balance/GetTxt_Transaction successful')

TestObject objGetting1 = findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/Insufficient_Balance/Gettxt_Transaction Submitted')

TestObject objGetting2 = findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/Insufficient_Balance/Gettx_transaction Submitted successfully')

String message = null

if (Mobile.waitForElementPresent(objGetting, 5)) {
    message = Mobile.getText(objGetting, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, transactStatus)
} else if (Mobile.waitForElementPresent(objGetting1, 5)) {
    message = Mobile.getText(objGetting1, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, TransactStatus)
} else if (Mobile.waitForElementPresent(objGetting2, 5)) {
    message = Mobile.getText(objGetting2, 30)

    println('The Transact Message is: ' + message)

    CustomKeywords.'data.Validation.validate1'(message, Status)
} else {
    KeywordUtil.markFailedAndStop('No transaction status message found on screen')
}

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Go to dashboard'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/Btn_Home'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/Btn_Home'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/Btn_viewAll'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/Reset/Btn_viewAll'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/Btn_ViewLatestAccountReceipt'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/Btn_ViewLatestAccountReceipt'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/btn_view Receipt'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Local Transfer Other Bank Within UAE/btn_view Receipt'), 30)

Mobile.scrollToText('Date and Time')

Mobile.takeScreenshot()

Mobile.delay(5)

Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.switchTo().activeElement().sendKeys(String.valueOf(text.charAt(i)))

        Thread.sleep(delayMs)
    }
}


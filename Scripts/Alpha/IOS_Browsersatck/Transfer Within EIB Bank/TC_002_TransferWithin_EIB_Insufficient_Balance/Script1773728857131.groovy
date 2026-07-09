import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.interactions.PointerInput as PointerInput
import org.openqa.selenium.interactions.Sequence as Sequence
import org.openqa.selenium.interactions.Pause as Pause
import org.openqa.selenium.Dimension as Dimension
import java.time.Duration as Duration
import io.appium.java_client.TouchAction as TouchAction
import io.appium.java_client.touch.offset.PointOption as PointOption
import io.appium.java_client.touch.WaitOptions as WaitOptions
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = 'Excel Data/Account to Account Transfer_DataFile.xlsx'

AppiumDriver driver = MobileDriverFactory.getDriver()

String password = GlobalVariable.password

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String Status = 'Transaction Submitted successfully!'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful!'

String LocalBeneficiary = 'RAJU'

String Balance = 'Insufficient Balance'

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Within EIB accounts'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Within EIB accounts'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'), 30)

for (char c : LocalBeneficiary.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}
try {
	Mobile.hideKeyboard()
	
} catch (e) {
	e.printStackTrace()
}


TestObject account = new TestObject()

account.addProperty('xpath', ConditionType.EQUALS, '//XCUIElementTypeStaticText[contains(@label,\'AE\') and contains(@label,\'048\')]')

Mobile.tap(account, 10)

def RawCurrentAccountAvailableAmount = Mobile.getText(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Gettxt_CurrentAccount Available Amount'), 
    30)

println('Raw amount text: ' + RawCurrentAccountAvailableAmount)

String cleanedAmount = RawCurrentAccountAvailableAmount.replaceAll('[^0-9]', '')

BigInteger amount = new BigInteger(cleanedAmount)

BigInteger updatedAmount = amount.add(BigInteger.ONE)

String finalCurrentAmount = updatedAmount.toString()

println('Final amount: ' + finalCurrentAmount)

CustomKeywords.'utility.excel_Util.setCellData_Using_colName_and_rowNum'(excelFilePath, 'All_Data', 'AmountHavingInAccounts', 
    1, finalCurrentAmount)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/txt_EnterAmount'), 
    finalCurrentAmount, 200)

try {
	Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_keyboard_DoneButton'), 30)
}
catch (Exception e) {
	Mobile.hideKeyboard()
    e.printStackTrace()
} 

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

String CurrentAccountBalance = Mobile.getText(findTestObject('Object Repository/Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Gettxt_Insufficient Balance'), 
    30)

println('The Amount is :' + CurrentAccountBalance)

CustomKeywords.'data.Validation.validate1'(CurrentAccountBalance, Balance)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.delay(3)

//Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.switchTo().activeElement().sendKeys(String.valueOf(text.charAt(i)))

        Thread.sleep(delayMs)
    }
}


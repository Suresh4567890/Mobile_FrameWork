import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.ios.IOSDriver as IOSDriver
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String username = GlobalVariable.username

String password = GlobalVariable.password

String Account = findTestData('Beta1_Request Cheque book').getValue('Account Type', 1)

not_run: Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

String ValidateRqCheque = Mobile.getText(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

CustomKeywords.'data.Validation.validate1'(ValidateRqCheque, 'Request cheque book')

Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Request Cheque Book'), 30)

if (Mobile.verifyElementExist(findTestObject('Object Repository/Beta1/IOS/Request Cheque Book/validate_No Cheque Book request Found'), 
    10, FailureHandling.OPTIONAL)) {
    println('No Cheque Book request Found')
} else {
    println('Cheque Book request Found')

    IOSDriver driver = MobileDriverFactory.getDriver()

    List<WebElement> chequeList = driver.findElements(By.xpath('//XCUIElementTypeOther[contains(@name,\'send_money_transactions_empty_state_track_cheque_book_body_pressable\') and contains(@label,\'Est. delivery\')]'))

    int count = chequeList.size()

    println('Total cheque menus found: ' + count)

    CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(excelFilePath, 'Beta1_Request Cheque book', 'Number of Cheque List', 
        2, count.toString())

    for (int i = 0; i < count; i++) {
        chequeList = driver.findElements(By.xpath('//XCUIElementTypeOther[contains(@name,\'send_money_transactions_empty_state_track_cheque_book_body_pressable\') and contains(@label,\'Est. delivery\')]'))

        chequeList.get(i).click()

        println('Clicked cheque menu : ' + (i + 1))

        Mobile.delay(2)

        Mobile.takeScreenshot()

        Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Back_ChequeList'), 10)

        Mobile.delay(2)
    }
    
    Mobile.tap(findTestObject('Beta1/IOS/Request Cheque Book/btn_Close_Cheque List'), 10)
}




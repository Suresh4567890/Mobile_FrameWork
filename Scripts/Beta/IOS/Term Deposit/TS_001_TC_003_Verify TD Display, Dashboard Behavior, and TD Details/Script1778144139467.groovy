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
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Nickname_XL = findTestData('TermDeposit').getValue('Nickname', 1)

//import io.appium.java_client.MobileElement
not_run: WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/btn_Deposit'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/get_txt Nickname Card'), 30)

// move right

//AppiumDriver driver = MobileDriverFactory.getDriver()



Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/nav_TD sidebar'), 30)

// Validation1
Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 10)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_EditNickname'), 'Edit nickname')

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 10)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 'TD details')

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'), 10)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Download_E advice'), 'Download E-advice')

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Close TD'), 10)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/tab_Close TD'), 'Close TD')

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/tab_TD_Details'), 30)

Mobile.delay(2)

// TD Details Validation
String TD_Nickname = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD Nickname'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD Nickname'), TD_Nickname)

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD Status'), 10)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD Status'), 'Active')

Mobile.verifyElementVisible(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Principle amount'), 10)

String Principleamount = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Principle amount'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Principle amount'), Principleamount)

String Startdate = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Start date'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Start date'), Startdate)

String Tenure = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Tenure'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Tenure'), Tenure)

String MaturityDate = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Maturity date'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Maturity date'), MaturityDate)

String MaturityAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Maturity amount'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Maturity amount'), MaturityAmount)

String TD_IBAN = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD IBAN'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt TD IBAN'), TD_IBAN)

String FundingAcc = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Funding account'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Funding account'), FundingAcc)

String Interestdetails = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Interest details'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Interest details'), 'Interest details')

String InterestRate = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_Interest rate'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_Interest rate'), InterestRate)

String Accrued_interest = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Accrued interest'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Accrued interest'), '0.00')

String Expectedtotal_interest = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Expected total interest'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Expected total interest'), Expectedtotal_interest)

String RenewalDetails = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Renewal details'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Renewal details'), 'Renewal details')

String Renewal_instruction = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Renewal instruction'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Renewal instruction'), 'Principal + Interest')

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 3, 5, Renewal_instruction)

String renewal_Date = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Next renewal date'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/get_txt Next renewal date'), renewal_Date)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 3, 6, renewal_Date)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/TD Details/btn_Go to dashboard'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/headerBar/btn_Accounts'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/headerBar/btn_Accounts'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/tap_Funded TD'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/tap_Funded TD'), 30)

// Scroll down
scrollAndTapADB(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt From'))

String Transactiondetails = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Transaction details'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Transaction details'), 'Transaction details')

String TransactionID = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_Transaction ID'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_Transaction ID'), TransactionID)

println('TransactionID: ' + TransactionID)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 3, 7, TransactionID)

String Status = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Status'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Status'), 'Successful')

String Transaction_type = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Transaction type'), 
    30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Transaction type'), Transaction_type)

println('Transaction_type: ' + Transaction_type)

String Amount = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Amount'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Amount'), Amount)

println('Amount: ' + Amount)

String From_Acc = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt From'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt From'), From_Acc)

println('From: ' + From_Acc)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 3, 1, TransactionID)

String Date = Mobile.getText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Date'), 30)

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/get_txt Date'), Date)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

// Final Validation
TestObject validate_FindTD = findTestObject('Object Repository/Beta/IOS/Pages/TermDeposit/Accounts/get_txt Find your TD')

if (Mobile.waitForElementPresent(validate_FindTD, 10, FailureHandling.OPTIONAL)) {
    String Find_TD = Mobile.getText(validate_FindTD, 30)

    Mobile.verifyEqual(Find_TD.trim(), 'Fund your TD') // Scroll down
} else {
    println('Element \'Find your TD\' not present')
}




// Scroll down
def scrollAndTapADB(TestObject object) {

    boolean elementFound = false

    int maxScrolls = 8

    def driver = MobileDriverFactory.getDriver()

    int width = driver.manage().window().getSize().width
    int height = driver.manage().window().getSize().height

    int startX = width / 2
    int startY = (int)(height * 0.80)

    int endX = width / 2
    int endY = (int)(height * 0.30)

    for (int i = 0; i < maxScrolls; i++) {

        if (Mobile.verifyElementVisible(object, 3, FailureHandling.OPTIONAL)) {

            elementFound = true

            println('Element found')

            Mobile.tap(object, 10)

            break
        }

        println('Scrolling down... Attempt: ' + (i + 1))

        Mobile.swipe(startX, startY, endX, endY)

        Mobile.delay(2)
    }

    if (!elementFound) {

        assert false : 'Element not found after scrolling'
    }
}





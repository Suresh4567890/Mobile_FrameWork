import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def Nickname_XL = findTestData('TermDeposit').getValue('Nickname', 1)

println('Nickname_XL: ' + Nickname_XL)

WebUI.callTestCase(findTestCase('Beta/Android/Term Deposit/Login/signIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Deposit'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/btn_nav Open new TD'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/btn_nav Open new TD'), 'Open new TD')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/nav_TD sidebar'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/tab_TD_Details'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/tab_TD_Details'), 'TD details')

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/tab_TD_Details'), 30)

Mobile.delay(2)

String TD_Nickname = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt TD Nickname'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt TD Nickname'), TD_Nickname)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt TD Status'), 'Active')

Mobile.verifyElementVisible(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Principle amount'), 10)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Principle amount'), '10,000.00')

String Startdate = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Start date'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Start date'), Startdate)


String Tenure = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Tenure'), 30)

println('Tenure: '+ Tenure)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Tenure'), Tenure)

String MaturityDate = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Maturity date'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Maturity date'), MaturityDate)

String TD_IBAN = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt TD IBAN'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt TD IBAN'), TD_IBAN)

println('TD_IBAN: ' + TD_IBAN)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 7, 1, TD_IBAN)

String FundingAcc = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Funding account'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Funding account'), FundingAcc)

// Scroll down
scrollAndTapADB(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Next renewal date'))

String RenewalDetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Renewal details'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Renewal details'), 'Renewal details')

String Renewal_instruction = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Renewal instruction'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Renewal instruction'), 'Principal + Interest')

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 7, 5, Renewal_instruction)

String renewal_Date = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Next renewal date'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/get_txt Next renewal date'), renewal_Date)

println('renewal_Date: '+ renewal_Date)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 7, 6, renewal_Date)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/TD Details/btn_Go to dashboard'), 30)

// Accounts Validation

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Accounts'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Accounts'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Funded TD'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Funded TD'), 30)

String Transactiondetails = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction details'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction details'), 'Transaction details')

String TransactionID = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_Transaction ID'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_Transaction ID'), TransactionID)

println('TransactionID: ' + TransactionID)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'TermDeposit', 7, 7, TransactionID)

String Status = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Status'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Status'), 'Successful')

String Transaction_type = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction type'),
	30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Transaction type'), 'Funded TD')

String Amount = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Amount'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Amount'), '10,000.00')

String From_Acc = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt From'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt From'), From_Acc)

String Date = Mobile.getText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Date'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Date'), Date)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_Share icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/tap_CopyTransactionID'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/btn_Open new TD'), 'Open new TD')

Mobile.tap(findTestObject('Beta/Android/Pages/TermDeposit/Accounts/btn_Open new TD'), 30)

// Final Validation
TestObject validate_FindTD = findTestObject('Beta/Android/Pages/TermDeposit/Accounts/get_txt Find your TD')

if (Mobile.waitForElementPresent(validate_FindTD, 10, FailureHandling.OPTIONAL)) {
	String Find_TD = Mobile.getText(validate_FindTD, 30)

	Mobile.verifyEqual(Find_TD.trim(), 'Fund your TD')
} // Check element visible
// Scroll Down
// Start point
// End point
else {
	println('Element \'Fund your TD\' not present')
}









// Scroll down method
def scrollAndTapADB(TestObject object) {
	boolean elementFound = false

	int maxScrolls = 8

	for (int i = 0; i < maxScrolls; i++) {
		if (Mobile.verifyElementVisible(object, 3, FailureHandling.OPTIONAL)) {
			elementFound = true

			println('Element found')

			Mobile.tap(object, 10)

			break
		}
		
		println('Scrolling down... Attempt: ' + (i + 1))

		Mobile.swipe(500, 1600, 500, 500)

		Mobile.delay(2)
	}
	
	if (!(elementFound)) {
		assert false : 'Element not found after scrolling'
	}
}



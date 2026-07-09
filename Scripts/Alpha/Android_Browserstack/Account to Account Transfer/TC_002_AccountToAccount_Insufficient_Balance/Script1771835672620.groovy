import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType

//Mobile.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String accounttype1 = 'Current'

String accounttype2 = 'Saving'

String Balance = 'Insufficient Balance'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_Own account transfer'), 
    30)


scrollAndTapADB(findTestObject('Object Repository/Alpha/Android_Browserstack/Purpose Of Payment/Btn_SAVING BANK AC'))

//Mobile.verifyElementVisible(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_SAVING BANK AC'), 
//    30, FailureHandling.STOP_ON_FAILURE)
//
//Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_SAVING BANK AC'), 30, FailureHandling.STOP_ON_FAILURE)

def RawCurrentAccountAvailableAmount = Mobile.getText(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Gettxt_CurrentAccount Available Amountt'), 
    30)

println('Raw amount text: ' + RawCurrentAccountAvailableAmount)

String cleanedAmount = RawCurrentAccountAvailableAmount.replaceAll('[^0-9]', '')

int amount = Integer.parseInt(cleanedAmount)

int updatedAmount = amount + 1

String finalCurrentAmount = updatedAmount.toString()

println('Final amount: ' + finalCurrentAmount)

CustomKeywords.'utility.excel_Util.setCellData_Using_colName_and_rowNum'(excelFilePath, 'All_Data', 'AmountHavingInAccounts', 
    1, finalCurrentAmount)

Mobile.delay(1)

enterTextViaMobileType(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    finalCurrentAmount, 30)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

String CurrentAccountBalance = Mobile.getText(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/Insufficient_Balance/Gettxt_Insufficient Balance'), 
    30)

println('The Amount is :' + CurrentAccountBalance)

CustomKeywords.'data.Validation.validate1'(CurrentAccountBalance, Balance)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.delay(5)

//Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.executeScript('mobile: type', [('text') : String.valueOf(text.charAt(i))])

        Thread.sleep(delayMs)
    }
}

def scrollAndTapADB(TestObject object) {
	def driver = MobileDriverFactory.getDriver()

	if (Mobile.verifyElementVisible(object, 2, FailureHandling.OPTIONAL)) {
		Mobile.tap(object, 5)

		return null
	}
	
	driver.executeScript('mobile: scrollGesture', [('left') : 100, ('top') : 900, ('width') : 800, ('height') : 1200, ('direction') : 'down'
			, ('percent') : 0.6])

	Thread.sleep(1500)

	Mobile.tap(object, 5)
}

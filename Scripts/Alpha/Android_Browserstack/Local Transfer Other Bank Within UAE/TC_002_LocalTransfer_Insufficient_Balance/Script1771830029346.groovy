import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver

Mobile.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String password = GlobalVariable.password

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String Status = 'Transaction Submitted successfully'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful'

String LocalBeneficiary = 'Roshini'

String Balance = 'Insufficient Balance'

Mobile.delay(5, FailureHandling.STOP_ON_FAILURE)

Mobile.verifyElementVisible(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/DropDown_ Local bank transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/DropDown_ Local bank transfer'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'), 30)

for (int i = 0; i < LocalBeneficiary.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(LocalBeneficiary.charAt(i))])

    Thread.sleep(300)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.tap(findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Btn_SelectlocalAcc(Roshini)'), 
    30)

def RawCurrentAccountAvailableAmount = Mobile.getText(findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Gettxt_CurrentAcAvailableAmount'), 
    0)

println('Raw amount text: ' + RawCurrentAccountAvailableAmount)

String cleanedAmount = RawCurrentAccountAvailableAmount.replaceAll('[^0-9]', '')

int amount = Integer.parseInt(cleanedAmount)

int updatedAmount = amount + 1

String finalCurrentAmount = updatedAmount.toString()

println('Final amount: ' + finalCurrentAmount)

CustomKeywords.'utility.excel_Util.setCellData_Using_colName_and_rowNum'(excelFilePath, 'All_Data', 'AmountHavingInAccounts', 
    1, finalCurrentAmount)

enterTextViaMobileType(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    finalCurrentAmount, 30)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 30)

String CurrentAccountBalance = Mobile.getText(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/Insufficient_Balance/Gettxt_Insufficient Balance'), 
    30)

println('The Amount is :' + CurrentAccountBalance)

CustomKeywords.'data.Validation.validate1'(CurrentAccountBalance, Balance)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 30)

Mobile.delay(5)

Mobile.closeApplication()

def enterTextViaMobileType(TestObject object, String text, int delayMs = 300) {
    Mobile.tap(object, 5)

    Thread.sleep(800)

    def driver = MobileDriverFactory.getDriver()

    for (int i = 0; i < text.length(); i++) {
        driver.executeScript('mobile: type', [('text') : String.valueOf(text.charAt(i))])

        Thread.sleep(delayMs)
    }
}


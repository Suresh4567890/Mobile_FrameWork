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

WebUI.callTestCase(findTestCase('Alpha/Android Emulator/Login/TC_002_User Login_Emulator'), [:], FailureHandling.STOP_ON_FAILURE)

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String Status = 'Transaction Submitted successfully'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful'

String LocalBeneficiary = 'Roshini'

String Balance = 'Insufficient Balance'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/DropDown_ Local bank transfer'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/DropDown_ Local bank transfer'), 
    30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'), 30)

for (char c : LocalBeneficiary.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Btn_SelectlocalAcc(Roshini)'), 
    30)

Mobile.takeScreenshot()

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

enterTextViaADB(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    finalCurrentAmount, 30)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.takeScreenshot()

String CurrentAccountBalance = Mobile.getText(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/Insufficient_Balance/Gettxt_Insufficient Balance'), 
    30)

println('The Amount is :' + CurrentAccountBalance)

CustomKeywords.'data.Validation.validate1'(CurrentAccountBalance, Balance)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.delay(5)

Mobile.takeScreenshot()

Mobile.closeApplication()

def enterTextViaADB(TestObject object, String text, int delayMs = 200) {
    Mobile.tap(object, 5)

    Mobile.delay(2)

    for (char c : text.toCharArray()) {
        String command = 'adb shell input text ' + c

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(delayMs)
    }
    
    Mobile.delay(1)

    Mobile.hideKeyboard()
}


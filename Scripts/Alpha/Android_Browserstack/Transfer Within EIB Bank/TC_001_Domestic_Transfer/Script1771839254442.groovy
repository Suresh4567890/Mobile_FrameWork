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
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

//Mobile.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String password = GlobalVariable.password

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String optionalMessage = findTestData('Account to Account Transfer_DataFile').getValue('Optional Message to recipient', 
    1)

String Status = 'Transaction Submitted successfully'

String TransactStatus = 'Transaction Submitted'

String transactStatus = 'Transaction successful'

String LocalBeneficiary = 'Raju'

WebUI.delay(10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/DropDown_Within EIB accounts'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/DropDown_Within EIB accounts'), 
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

TestObject account = new TestObject()

account.addProperty('xpath', ConditionType.EQUALS, '//android.widget.TextView[contains(@text,\'AE\') and contains(@text,\' 048\')]')

Mobile.tap(account, 10)

//This Xpath WorkFine but disable why because above given xapth for conatin 048 account,but the below xpath only select rajuBahi account
not_run: Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_SelectLocalBeneficiary'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_FromCurrentAC_ChangeButton'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_FromCurrentAC_ChangeButton'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Transfer Within EIB Bank/DropDown_SelectFrom_CurrentAccount(SvgView)'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/Transfer Within EIB Bank/DropDown_SelectFrom_CurrentAccount(SvgView)'), 
    30)

try {
    Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Changing From_To_Accounts/Btn- Select'), 
        30)
}
catch (Exception e) {
    e.printStackTrace()
} 

TestObject changeBtn = new TestObject()

//changeBtn.addProperty('xpath',ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'$LocalBeneficiary')]/parent::android.view.ViewGroup//android.widget.TextView[contains(@text,'Change')]")
changeBtn.addProperty('xpath', ConditionType.EQUALS, '(//*[@class = \'android.widget.TextView\' and (@text = \'Change\' or . = \'Change\')]/parent::android.view.ViewGroup)[2]')

Mobile.tap(changeBtn, 10)

try {
    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Transfer Within EIB Bank/DropDown_SelectTo_SavingAccount(SvgView)'), 
        30)

    Mobile.tap(findTestObject('Alpha/Android_Browserstack/Transfer Within EIB Bank/DropDown_SelectTo_SavingAccount(SvgView)'), 
        0)
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Changing From_To_Accounts/Btn- Select'), 
    30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    inputAmount, 200)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Purpose Of Payment/Btn_Educational Support'), 
    30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/Android_Browserstack/Purpose Of Payment/Txt_Write a note to the recipient'), 
    optionalMessage, 200)

try {
	Mobile.hideKeyboard()
}
catch (Exception e) {
	e.printStackTrace()
}

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Btn_Transfer now'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Txt_EnterPasscode'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Txt_EnterPasscode'), 30)

Mobile.delay(1)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(300)
}

Mobile.delay(6)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

TestObject objGetting = findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Gettxt_Transaction successful')

TestObject objGetting1 = findTestObject('Alpha/Android_Emulator/Account to Account/Changing From_To_Accounts/Gettxt_Transaction Submitted')

TestObject objGetting2 = findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Gettx_transaction Submitted successfully')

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

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/Btn_Go to dashboard'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_clickprofileTD'), 
    30)

Mobile.delay(2)

scrollAndTapADB(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'))

Mobile.delay(4)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_confirm logout'), 
    30)

Mobile.delay(4)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_confirm logout'), 30)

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

    if (!(Mobile.verifyElementVisible(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'),
    3, FailureHandling.OPTIONAL))) {

    def size = driver.manage().window().getSize()

    driver.executeScript('mobile: swipeGesture', [
        'left'      : (int)(size.width * 0.10),
        'top'       : (int)(size.height * 0.75),  
        'width'     : (int)(size.width * 0.80),
        'height'    : (int)(size.height * 0.20),
        'direction' : 'up',
        'percent'   : 0.75,
        'speed'     : 500 ])

    Thread.sleep(3000)
}
}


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
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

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

WebUI.delay(5)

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

enterTextViaMobileType(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/txt_EnterAmount'), 
    inputAmount, 200)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Purpose Of Payment/Btn_Educational Support'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/Money Sending In OwnAccount/Btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Btn_Transfer now'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Txt_EnterPasscode'), 30)

for (int i = 0; i < password.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(i))])

    Thread.sleep(300)
}

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

TestObject obj1 = findTestObject('Alpha/Android_Emulator/Account to Account/TransactSuccesfully_page/Gettxt_Transaction successful')

TestObject obj2 = findTestObject('Alpha/Android_Emulator/Account to Account/Changing From_To_Accounts/Gettxt_Transaction Submitted')

TestObject obj3 = findTestObject('Alpha/Android_Emulator/Local Transfer Other Bank Within UAE/LocalBankPage/Gettx_transaction Submitted successfully')

String message = null

if (Mobile.waitForElementPresent(obj1, 5)) {
    message = Mobile.getText(obj1, 30)

    CustomKeywords.'data.Validation.validate1'(message, transactStatus)
} else if (Mobile.waitForElementPresent(obj2, 5)) {
    message = Mobile.getText(obj2, 30)

    CustomKeywords.'data.Validation.validate1'(message, TransactStatus)
} else if (Mobile.waitForElementPresent(obj3, 5)) {
    message = Mobile.getText(obj3, 30)

    CustomKeywords.'data.Validation.validate1'(message, Status)
} else {
    KeywordUtil.markFailedAndStop('No transaction status message found')
}

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/Btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_clickprofileTD'), 30)

scrollAndTapADB(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'))

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_confirm logout'), 30)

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

def scrollAndTapADB(TestObject object) {
    def driver = MobileDriverFactory.getDriver()

    if (!(Mobile.verifyElementVisible(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'), 
        3, FailureHandling.OPTIONAL))) {
        def size = driver.manage().window().getSize()

        driver.executeScript('mobile: swipeGesture', [('left') : ((size.width * 0.10) as int), ('top') : ((size.height * 
                    0.75) as int), ('width') : ((size.width * 0.80) as int), ('height') : ((size.height * 0.20) as int), ('direction') : 'up'
                , ('percent') : 0.75, ('speed') : 500])

        Thread.sleep(3000)
    }
}


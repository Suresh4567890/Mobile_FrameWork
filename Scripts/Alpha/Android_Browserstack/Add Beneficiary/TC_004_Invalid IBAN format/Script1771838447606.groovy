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

String MobNumber = new BigDecimal(findTestData('Account to Account Transfer_DataFile').getValue('DubaiMobileNumber', 1)).toPlainString()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_New beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_New beneficiary'), 
    30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Domestic beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Domestic beneficiary'), 
    30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/Txt_Enter IBAN Number'), 
    MobNumber, 200)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Continue'), 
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


import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.ios.IOSDriver as IOSDriver
import io.appium.java_client.AppiumDriver as AppiumDriver

//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String Banificary = findTestData('Account to Account Transfer_DataFile').getValue('List Of Beneficiary', 2)

String BanificaryName = findTestData('Account to Account Transfer_DataFile').getValue('Name Of Beneficiary', 2)

String BanificaryNickName = findTestData('Account to Account Transfer_DataFile').getValue('Name Of Beneficiary', 1)

String MobNumber = new BigDecimal(findTestData('Account to Account Transfer_DataFile').getValue('DubaiMobileNumber', 1)).toPlainString()

String Status = 'New Beneficiary Saved'

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

//Mobile.waitForElementPresent(findTestObject('Object Repository/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 30)
//Mobile.tap(findTestObject('Object Repository/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 30)
Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Within EIB accounts'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Within EIB accounts'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/btn_ADDNew beneficiary'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/btn_ADDNew beneficiary'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Domestic beneficiary'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Domestic beneficiary'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/Txt_Enter IBAN Number'), 
    Banificary, 200)

Mobile.hideKeyboard()

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.delay(3)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/txt_Contact Name'), 
    BanificaryName, 200)

Mobile.hideKeyboard()

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/txt_Nick name'), BanificaryNickName, 
    200)

Mobile.hideKeyboard()

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/txt_Mobile number (optional)'), 
    MobNumber, 200)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.delay(1)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/txt_EnterPasscode'), 30)

for (char c : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(c))

    Thread.sleep(200)
}

Mobile.delay(6)

Mobile.hideKeyboard()

String NewBeni = Mobile.getText(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/Gettxt_New Beneficiary Saved'), 
    30)

println('The Transact Message is: ' + NewBeni)

CustomKeywords.'data.Validation.validate1'(NewBeni, Status)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Go to dashboard'), 30)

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


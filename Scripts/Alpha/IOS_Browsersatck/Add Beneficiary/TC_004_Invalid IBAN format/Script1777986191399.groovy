import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.ios.IOSDriver as IOSDriver

//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String MobNumber = new BigDecimal(findTestData('Account to Account Transfer_DataFile').getValue('DubaiMobileNumber', 1)).toPlainString()

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Manage Beneficiary'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Manage Beneficiary'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/btn_New beneficiary'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/btn_New beneficiary'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Domestic beneficiary'), 
    30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/DropDown_Domestic beneficiary'), 30)

enterTextViaMobileType(findTestObject('Object Repository/Alpha/IOS_Browserstack/Add Beneficiary/NEWCreation/Txt_Enter IBAN Number'), 
    MobNumber, 200)
try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard not present')
} 

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Continue'), 30)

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
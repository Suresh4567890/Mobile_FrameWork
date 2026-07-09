import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import io.appium.java_client.ios.IOSDriver as IOSDriver
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)
IOSDriver driver = ((MobileDriverFactory.getDriver()) as IOSDriver)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String password = GlobalVariable.password
String Banificary = findTestData('Account to Account Transfer_DataFile').getValue('List Of Beneficiary', 2)
println(Banificary)


String Delete = 'Beneficiary deleted'

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Account Management/HomePage/btn_Send Money'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Manage Beneficiary'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Manage Beneficiary'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'),
	30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Transfer Within EIB Bank/DomesticTransfer/btn_Search'), 30)

for (char c : Banificary.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))

	Thread.sleep(200)
}
try {
	Mobile.hideKeyboard()
} catch (e) {
	e.printStackTrace()
}


Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Selecting the IBAN from local Beneficiary'), 
    0)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Selecting the IBAN from local Beneficiary'), 
    0)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Delete'), 30)

Mobile.delay(2)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Delete'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/Gettxt_BeneficiaryDeleted'), 
    30)

String BeneficaryDelete = Mobile.getText(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/Gettxt_BeneficiaryDeleted'), 
    30)
Mobile.takeScreenshot()
println('The Given Beneficiary is:' + BeneficaryDelete)

CustomKeywords.'data.Validation.validate1'(BeneficaryDelete, Delete)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Add Beneficiary/Delete/btn_Go to dashboard'), 30)

Mobile.delay(2)

//Mobile.closeApplication()


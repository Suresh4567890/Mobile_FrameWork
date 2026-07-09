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
String Banificary = findTestData('Account to Account Transfer_DataFile').getValue('List Of Beneficiary', 2)
println(Banificary)

String Delete = 'Beneficiary deleted'

WebUI.delay(10)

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


Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/DropDown_Within EIB accounts'),
	30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'),
	30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Search'), 30)

for (int i = 0; i < Banificary.length(); i++) {
	driver.executeScript('mobile: type', [('text') : String.valueOf(Banificary.charAt(i))])

	Thread.sleep(300)
}

try {
	Mobile.hideKeyboard()
}
catch (Exception e) {
	e.printStackTrace()
}

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/BackToDashboard_And_Logout/btn_Selecting the IBAN from local Beneficiary'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/BackToDashboard_And_Logout/btn_Selecting the IBAN from local Beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/DeleteBeneficiary/btn_Delete'), 30)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/DeleteBeneficiary/btn_Delete'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Add Beneficiary/DeleteBeneficiary/gettxt_Beneficiary deleted'), 
    30)

String BeneficaryDelete = Mobile.getText(findTestObject('Alpha/Android_Emulator/Add Beneficiary/DeleteBeneficiary/gettxt_Beneficiary deleted'), 
    30)

println('The Given Beneficiary is:' + BeneficaryDelete)

CustomKeywords.'data.Validation.validate1'(BeneficaryDelete, Delete)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Add Beneficiary/DeleteBeneficiary/btn_Go to dashboard'), 30)

Mobile.delay(2)

//Mobile.closeApplication()


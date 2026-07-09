import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

//Mobile.callTestCase(findTestCase('Alpha/IOS_Browsersatck/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)
Mobile.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_ArrowButtonIn_HomePage'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_ArrowButtonIn_HomePage'), 30)

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_Add Beneficiary'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_Add Beneficiary'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.delay(3)

try {
    Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_SendMoney'), 30)

    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_SendMoney'), 30)
}
catch (Exception e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_Domestic_Transfer'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_Domestic_Transfer'), 30)

Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_CrossButton2'), 30)

try {
    Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_SendMoney'), 30)

    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_SendMoney'), 30)
}
catch (Exception e) {
    e.printStackTrace()
} 

try {
    Mobile.pressBack()

    Mobile.waitForElementPresent(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_ViewAll'), 30)

    Mobile.tap(findTestObject('Alpha/IOS_Browserstack/Landing Dashboard/Btn_ViewAll'), 30)
}
catch (def e) {
    e.printStackTrace()
} 

Mobile.delay(3)
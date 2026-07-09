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
import io.appium.java_client.AppiumDriver as AppiumDriver

//WebUI.callTestCase(findTestCase('Alpha/Android_Browserstack/Login/TC_001_Sigin_From_Login_BrowserStack'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

AppiumDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Landing Dashboard/Btn_ArrowbuttonIn_Homepage'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Browserstack/Landing Dashboard/Btn_ArrowbuttonIn_Homepage'), 30)

Mobile.delay(3)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_ Add beneficiary'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.delay(3)

try {
    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
        30)

    Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
        30)

    Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)
}
catch (def e) {
    e.printStackTrace()
} 

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.delay(1)

try {
    Mobile.pressBack()
}
catch (def e) {
    Mobile.tap(findTestObject('Alpha/Android_Emulator/Landing Dashboard/btn_Backpresskey'), 30)

    e.printStackTrace()
   
} 
try {
	
	Mobile.waitForElementPresent(findTestObject('Alpha/Android_Browserstack/Account Management/btn_View all'), 30)
	
	Mobile.tap(findTestObject('Alpha/Android_Browserstack/Account Management/btn_View all'), 30)
	
} catch (e) {
	e.printStackTrace()
}
//Mobile.closeApplication()


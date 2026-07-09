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

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/Btn_ArrowbuttonIn_Homepage'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/Btn_ArrowbuttonIn_Homepage'), 30)

Mobile.delay(3)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_ Add beneficiary'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.takeScreenshot()

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Landing Dashboard/btn_Close_CrossButton'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 30)

Mobile.pressBack()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_View all'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_View all'), 30)

Mobile.pressBack()

Mobile.delay(3)

Mobile.closeApplication()


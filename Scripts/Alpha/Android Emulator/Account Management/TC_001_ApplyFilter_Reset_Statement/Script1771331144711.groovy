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

String inputAmount = findTestData('Account to Account Transfer_DataFile').getValue('Amount', 1)

String FromAmount = '1'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account Management/HomePage/Btn_Home PageCurrent account'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account Management/HomePage/Btn_Home PageCurrent account'), 
    30)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_CopyIBAN1'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_CopyIBAN1'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_View all'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_SelectCredit'), 30)

Mobile.takeScreenshot()

enterTextViaADB(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/txt_Enter_To amount'), inputAmount, 200)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_Enter_From amount'), 30)

Mobile.takeScreenshot()

for (char c : FromAmount.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/btn_Apply Filter button'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/HomePage/Btn_Filter(View)'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Reset'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ApplyFilterAfterReset'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ApplyFilterAfterReset'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_box_Last 7 Days'), 30)

boolean ownTransferVisible = Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Select_Own transfer'), 
    30)

if (ownTransferVisible) {
    Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Select_Own transfer'), 30)
} else {
    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ This Month'), 30)

    Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_ This Month'), 30)

    Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_SelectFirstListOfAccount'), 
        30)

    Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_SelectFirstListOfAccount'), 30)
}

Mobile.takeScreenshot()

Mobile.delay(5)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Cross_Closebutton'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/btn_Cross_Closebutton'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Download statement'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Account Management/Reset/Btn_Download statement'), 30)

Mobile.takeScreenshot()

Mobile.pressBack()

Mobile.delay(1)

Mobile.pressBack()

Mobile.closeApplication()

def enterTextViaADB(TestObject object, String text, int delayMs = 200) {
    Mobile.tap(object, 5)

    Mobile.delay(2)

    for (char c : text.toCharArray()) {
        String command = 'adb shell input text ' + c

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(delayMs)
    }
    
    Mobile.delay(1)

    Mobile.hideKeyboard()
}
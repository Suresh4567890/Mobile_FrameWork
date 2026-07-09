import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/IFT E2E_TestData.xlsx'

String originalBeneficiary = findTestData('IFT E2E_TestData').getValue('Beneficiary Name', 1)

println('the Beneficiary Name is :' + originalBeneficiary)

def typeText = { String text ->
    for (int i = 0; i < text.length(); i++) {
        js.executeScript('mobile: type', [('text') : String.valueOf(text.charAt(i))])

        Thread.sleep(300)
    }
}

def hideKeyboard = { 
    try {
        Mobile.hideKeyboard()
    }
    catch (Exception e) {
        println('Keyboard already hidden: ' + e.getMessage())
    } 
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Home/btn_Send Money'), 30)

Mobile.tap(findTestObject('Beta/Android/Home/btn_Send Money'), 30)

WebUI.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Manage Beneficiary'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Manage Beneficiary'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_International'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_International'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Searchbox'),30)

typeText(originalBeneficiary)
Mobile.delay(1)
hideKeyboard()
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Gettext_Inactive Status'), 30)

String inactiveStatus = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Gettext_Inactive Status'), 30)

println('The Account is In Coolingperiod Untill:' + inactiveStatus)


if (inactiveStatus.toLowerCase().startsWith('inactive until')) {
	println('Beneficiary inactive status verified: ' + inactiveStatus)
	KeywordUtil.markPassed('Cooling period active. Status: ' + inactiveStatus)
} else {
	KeywordUtil.markFailed('Expected Inactive until but got: ' + inactiveStatus)
	throw new Exception('Beneficiary inactive status not found')
}

String cooldownEndTime = inactiveStatus.split('until ')[1]

println('Cooling period ends at: ' + cooldownEndTime)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Gettext_Inactive Status'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Gettext_Inactive Status'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Btn_Filter_Alphabetical'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/Btn_Filter_Alphabetical'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_FilterBeneficiary added (newest)'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_FilterBeneficiary added (newest)'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter_Beneficiary added (oldest)'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter_Beneficiary added (oldest)'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter_Last modified'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter_Last modified'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Filter'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Reset'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Reset'), 30)

WebUI.takeScreenshot()

WebUI.delay(2)

Mobile.closeApplication()


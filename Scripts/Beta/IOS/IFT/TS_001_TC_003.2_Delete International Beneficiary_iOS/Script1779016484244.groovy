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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory

// ================= LOGIN =================

Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

// ================= START WATCHDOG =================
CustomKeywords.'data.AppStabilityKeywords.startWatchdog'()

// ================= READ BENEFICIARY NAME FROM EXCEL =================
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String inputBeneficiary = findTestData('IFT E2E_TestData').getValue('Beneficiary Name', 1)

println('Beneficiary name from Excel: ' + inputBeneficiary)

// ================= TAP WITH RETRY HELPER =================
def tapWithRetry = { def testObj, int retries = 3 ->
    for (int i = 0; i < retries; i++) {
        try {
            Mobile.waitForElementPresent(testObj, 15)

            Mobile.tap(testObj, 15)

            return null
        }
        catch (Exception e) {
            println((('Tap attempt ' + (i + 1)) + ' failed: ') + e.getMessage())

            Thread.sleep(2000)

            if (i == (retries - 1)) {
                throw e
            }
        } 
    }
}

// ================= NAVIGATION TO BENEFICIARY =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Home/btn_Send Money'), 30)

tapWithRetry(findTestObject('Beta/IOS/Home/btn_Send Money'))

WebUI.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'))

Mobile.delay(1)

// ================= VERIFY RECENTLY ADDED BENEFICIARY =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/txt_validate beneficiary list'), 30)

String recentBeneficiaryName = Mobile.getText(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/txt_validate beneficiary list'), 
    30)

CustomKeywords.'data.Validation.validate'(recentBeneficiaryName.toLowerCase(), inputBeneficiary.toLowerCase())

println('Recent beneficiary displayed: ' + recentBeneficiaryName)

// ================= TAP INTERNATIONAL TAB =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_International'), 30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_International'))

Mobile.delay(2)

Mobile.takeScreenshot()

// ================= TAP BENEFICIARY =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_Beneficiary status_Active'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_Beneficiary status_Active'), 10)

Mobile.delay(2)

// ================= NAVIGATE TO BENEFICIARY PAGE =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_Edit nickname'), 1)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_Delete'), 30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Cooling Period/btn_Delete'))

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Delete International Beneficiary/btn_confirm_Delete'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/Delete International Beneficiary/btn_confirm_Delete'), 30)

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Delete International Beneficiary/btn_Go To Dashboard'), 
    30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/Delete International Beneficiary/btn_Go To Dashboard'), 30)

Mobile.delay(1)



// ================= STOP WATCHDOG =================
CustomKeywords.'data.AppStabilityKeywords.stopWatchdog'()

println('Script completed successfully.')

// Only close app if running standalone — suite listener handles this
if (!(BrowserStackListener.isRunningInSuite)) {
    Mobile.closeApplication()
}


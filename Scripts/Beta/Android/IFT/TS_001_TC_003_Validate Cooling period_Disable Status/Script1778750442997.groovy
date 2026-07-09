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

// ================= LOGIN =================

//Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

// ================= STANDALONE RUN GUARD =================
// If running this test case directly (not via suite),
// start the app and sign in manually
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory

Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)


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

Mobile.waitForElementPresent(findTestObject('Beta/Android/Home/btn_Send Money'), 30)

tapWithRetry(findTestObject('Beta/Android/Home/btn_Send Money'))

WebUI.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'), 
    30)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'))

Mobile.delay(1)

// ================= VERIFY RECENTLY ADDED BENEFICIARY =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/txt_validate beneficiary list'), 30)

String recentBeneficiaryName = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/Cooling Period/txt_validate beneficiary list'), 30)

CustomKeywords.'data.Validation.validate'(recentBeneficiaryName.toLowerCase(), inputBeneficiary.toLowerCase())

println('Recent beneficiary displayed: ' + recentBeneficiaryName)

// ================= TAP INTERNATIONAL TAB =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'), 30)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'))

Mobile.delay(2)

// ================= STEP 7: VERIFY BENEFICIARY INACTIVE STATUS =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 30)

String inactiveStatus = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 30)

println('Beneficiary status message: ' + inactiveStatus)

if (inactiveStatus.toLowerCase().startsWith('inactive until')) {
    println('Beneficiary inactive status verified: ' + inactiveStatus)

    KeywordUtil.markPassed('Cooling period active. Status: ' + inactiveStatus)
} else {
    KeywordUtil.markFailed('Expected Inactive until but got: ' + inactiveStatus)

    throw new Exception('Beneficiary inactive status not found')
}

// Extract and log cooling end time
String cooldownEndTime = inactiveStatus.split('until ')[1]

println('Cooling period ends at: ' + cooldownEndTime)

Mobile.delay(1)

// ================= TAP BENEFICIARY DURING COOLING PERIOD =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 10)

Mobile.delay(2)

println('Tapped beneficiary during cooling period')

// ================= VERIFY NO ACTION HAPPENED =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 10)

String statusAfterTap = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_beneficiary status_inactive'), 10)

CustomKeywords.'data.Validation.validate1'(statusAfterTap.toLowerCase(), 'inactive until')

println('No action triggered — status still: ' + statusAfterTap)

Mobile.takeScreenshot()

Mobile.delay(2)

// ================= STOP WATCHDOG =================
CustomKeywords.'data.AppStabilityKeywords.stopWatchdog'()

println('Script completed successfully.')

Mobile.closeApplication()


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
Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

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

String recentBeneficiaryName = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/Cooling Period/txt_validate beneficiary list'), 
    30)

CustomKeywords.'data.Validation.validate'(recentBeneficiaryName.toLowerCase(), inputBeneficiary.toLowerCase())

println('Recent beneficiary displayed: ' + recentBeneficiaryName)

// ================= TAP INTERNATIONAL TAB =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'), 30)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'))

Mobile.delay(2)

Mobile.takeScreenshot()

// ================= TAP BENEFICIARY =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Beneficiary status_Active'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Beneficiary status_Active'), 10)

Mobile.delay(2)

// ================= NAVIGATE TO BENEFICIARY PAGE =================
Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Edit nickname'), 0)

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Delete'), 0)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Delete'))

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Delete International Beneficiary/btn_confirm_Delete'), 
    0)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/Delete International Beneficiary/btn_confirm_Delete'), 10)

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Delete International Beneficiary/btn_Go To Dashboard'), 
    0)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_Go To Dashboard'))

Mobile.delay(2)

println('Script completed successfully.')

Mobile.closeApplication()


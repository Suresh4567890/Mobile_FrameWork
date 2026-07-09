import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import io.appium.java_client.AppiumDriver as AppiumDriver
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// ================= LOGIN =================

//Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

// ================= STANDALONE RUN GUARD =================
// If running this test case directly (not via suite),
// start the app and sign in manually
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory

boolean isDriverAlive = false
try {
	def d = MobileDriverFactory.getDriver()
	isDriverAlive = (d != null)
} catch (Exception e) {
	isDriverAlive = false
}

if (!isDriverAlive) {
	println('No driver found — starting app for standalone run')
	Mobile.startApplication(GlobalVariable.apk_path, false)
	Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)
}

// ================= READ BENEFICIARY NAME FROM EXCEL =================

CustomKeywords.'data.AppStabilityKeywords.startWatchdog'()

AppiumDriver driver = MobileDriverFactory.getDriver()
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String originalBeneficiary = findTestData('IFT E2E_TestData').getValue('Beneficiary Name', 1)

println('the Beneficiary Name is :' + originalBeneficiary)


def typeText = { String text ->
	for (char c : text.toCharArray()) {
		driver.switchTo().activeElement().sendKeys(String.valueOf(c))

		Thread.sleep(200)
	}
}

def hideKeyboard = {
	try {
		Mobile.delay(1)

		CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
	}
	catch (Exception e) {
		println('Keyboard already hidden or dismiss failed: ' + e.getMessage())
	}
}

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

// ================= TAP INTERNATIONAL TAB =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'), 30)

tapWithRetry(findTestObject('Beta/Android/Pages/IFT/Cooling Period/btn_International'))

Mobile.delay(2)
Mobile.tap(findTestObject('Beta/Android/Pages/IFT/2CoolingPeriod/btn_Searchbox'),30)

typeText(originalBeneficiary)
Mobile.delay(1)
hideKeyboard()
Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Gettxt_InActiveStatus'), 30)

String inactiveStatus = Mobile.getText(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Gettxt_InActiveStatus'), 30)

println('Beneficiary status message: ' + inactiveStatus)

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

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Alphabetical'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Alphabetical'), 30)
Mobile.delay(1)
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)
Mobile.delay(1)
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Beneficiary added (newest)'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Beneficiary added (newest)'), 30)
Mobile.delay(1)
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Beneficiary added (oldest)'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Beneficiary added (oldest)'), 30)
Mobile.delay(1)
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/Btn_Filter'), 30)
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Last modified'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Last modified'), 30)
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Reset'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/2CoolingPeriod/btn_Reset'), 30)

WebUI.takeScreenshot()

WebUI.delay(2)

Mobile.closeApplication()


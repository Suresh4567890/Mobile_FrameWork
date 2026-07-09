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

//Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
// ================= STANDALONE RUN GUARD =================
// If running this test case directly (not via suite),
// start the app and sign in manually
boolean isDriverAlive = false

try {
    def d = MobileDriverFactory.getDriver()

    isDriverAlive = (d != null)
}
catch (Exception e) {
    isDriverAlive = false
} 

if (!(isDriverAlive)) {
    println('No driver found — starting app for standalone run')

    Mobile.startApplication(GlobalVariable.apk_path, false)

    Mobile.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)
}

// ================= START WATCHDOG =================
CustomKeywords.'data.AppStabilityKeywords.startWatchdog'()

AppiumDriver driver = MobileDriverFactory.getDriver()

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

def typeText = { String text ->
    for (char c : text.toCharArray()) {
        driver.switchTo().activeElement().sendKeys(String.valueOf(c))

        Thread.sleep(200)
    }
}

// ================= HIDE KEYBOARD HELPER (iOS) =================
def hideKeyboard = { 
    try {
        Mobile.delay(1)

        CustomKeywords.'data.KeyboardUtils.dismissIOSKeyboard'()
    }
    catch (Exception e) {
        println('Keyboard already hidden or dismiss failed: ' + e.getMessage())
    } 
}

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

String country = findTestData('IFT E2E_TestData').getValue('Country', 3)

String Accountnum = findTestData('IFT E2E_TestData').getValue('IBAN Number', 3)

String swiftcode = findTestData('IFT E2E_TestData').getValue('Swift code', 3)

String buildingName = findTestData('IFT E2E_TestData').getValue('Building Name', 1)

String streetName = findTestData('IFT E2E_TestData').getValue('Street Name', 1)

String cityName = findTestData('IFT E2E_TestData').getValue('City Name', 1)

String originalNickname = findTestData('IFT E2E_TestData').getValue('Nick Name',1)

String baseNickname = originalNickname.replaceAll('\\d', '')

String nicknameDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + nicknameDigits

println('Generated Nickname: ' + inputNickname)

String originalBeneficiary = findTestData('IFT E2E_TestData').getValue('Beneficiary Name', 3)

String baseBeneficiary = originalBeneficiary.replaceAll('\\d', '')

String beneficiaryDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputBeneficiary = baseBeneficiary + beneficiaryDigits

println('Generated Beneficiary: ' + inputBeneficiary)

String randomSearch = 'hsagv21'

String invalidIban = '14sdftywq006'

String invalidcountry = 'AUSTRIA'

String minSwiftCode = '1Xyz'

String maxSwiftCode = 'ABCDEFGHIJKLMN'

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Home/btn_Send Money'), 30)

tapWithRetry(findTestObject('Beta/IOS/Home/btn_Send Money'))

WebUI.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_New Beneficiary'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_New Beneficiary'))

Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_International Beneficiary_Add Beneficiary Screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_International Beneficiary_Add Beneficiary Screen'), 
    30)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_back icon country screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_back icon country screen'))

Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Manage Beneficiary_Send Money Screen'))

Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_New beneficiary_Manage Beneficiaries Screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_New beneficiary_Manage Beneficiaries Screen'))

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_International beneficiary_Manage Beneficiaries Screen'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_International beneficiary_Manage Beneficiaries Screen'))

Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.verifyElementText(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_validate country selection screen'), 
    'Select country')

// ================= ENTER INVALID COUNTRY SEARCH =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_search_country selection'))

Mobile.delay(2)

typeText(randomSearch)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

String invalidCountryResult = Mobile.getText(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_validate_No Result Found_Country Screen'), 
    10)

CustomKeywords.'data.Validation.validate1'(invalidCountryResult.toLowerCase(), 'no result found')

println('Invalid country result: ' + invalidCountryResult)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_close icon_invalid country search'), 
    30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_close icon_invalid country search'))

Mobile.delay(1)

// ================= ENTER VALID COUNTRY =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_search_country selection'))

Mobile.delay(2)

typeText(country)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/1New_Inter_AccountNmber/Btn_SelectCountry'))

Mobile.delay(1)

tapWithRetry(findTestObject('Object Repository/Beta/IOS/Pages/IFT/1New_Inter_AccountNmber/Txt_Account numberEnter'))

Mobile.delay(2)

typeText(Accountnum)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/1New_Inter_AccountNmber/Txt_Re-enter account number'))

Mobile.delay(2)

typeText(Accountnum)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/1New_Inter_AccountNmber/txt_Enter SWIFT code'))

Mobile.delay(2)

typeText(swiftcode)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Continue_Bank details'), 
    30)

Mobile.tap(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/btn_Continue_Bank details'), 30)

Mobile.delay(3)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_Beneficiary name'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_Beneficiary name'))

Mobile.delay(1)

typeText(inputBeneficiary)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'IFT E2E', 1, 4, inputBeneficiary)

// ================= INPUT NICKNAME =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input nickname'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input nickname'))

Mobile.delay(1)

typeText(inputNickname)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'IFT E2E', 1, 5, inputNickname)

// ================= INPUT BUILDING NAME =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input Building Name'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input Building Name'))

Mobile.delay(1)

typeText(buildingName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

// ================= INPUT STREET NAME =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_Street Name'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_Street Name'))

Mobile.delay(1)

typeText(streetName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

// ================= INPUT CITY NAME =================
CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_City Name'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_City Name'))

Mobile.delay(1)

typeText(cityName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

CustomKeywords.'data.AppStabilityKeywords.ensureAppActive'()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_first passcode digit'),
	30)

tapWithRetry(findTestObject('Beta/IOS/Pages/IFT/Add International Beneficiary_IBAN/txt_input_first passcode digit'))

Mobile.delay(1)

typeText(password)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

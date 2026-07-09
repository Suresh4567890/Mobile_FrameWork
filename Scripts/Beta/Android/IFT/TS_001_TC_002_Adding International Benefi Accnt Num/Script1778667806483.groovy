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
import org.openqa.selenium.JavascriptExecutor

Mobile.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

JavascriptExecutor js = ((MobileDriverFactory.getDriver()) as JavascriptExecutor)
String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/IFT E2E_TestData.xlsx'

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

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_New Beneficiary'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_New Beneficiary'), 30)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_International Beneficiary_Add Beneficiary Screen'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_International Beneficiary_Add Beneficiary Screen'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_back icon country screen'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_back icon country screen'), 30)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_Manage Beneficiary_Send Money Screen'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_Manage Beneficiary_Send Money Screen'), 30)

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_New beneficiary_Manage Beneficiaries Screen'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_New beneficiary_Manage Beneficiaries Screen'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_International beneficiary_Manage Beneficiaries Screen'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_International beneficiary_Manage Beneficiaries Screen'), 30)

Mobile.delay(1)

Mobile.verifyElementText(findTestObject('Beta/Android/Pages/IFT/txt_validate country selection screen'), 'Select country')

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_search_country selection'), 10)

Mobile.delay(2)

typeText(randomSearch)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

String invalidCountryResult = Mobile.getText(findTestObject('Beta/Android/Pages/IFT/txt_validate country selection screen'), 
    10)

CustomKeywords.'data.Validation.validate1'(invalidCountryResult.toLowerCase(), 'No result found')

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_close icon_invalid country search'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_close icon_invalid country search'), 30)

Mobile.delay(1)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_search_country selection'), 10)

Mobile.delay(2)

typeText(country)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/Btn_SelectCountry'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/Btn_SelectCountry'), 30)

Mobile.delay(1)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/Txt_Account numberEnter'), 30)

typeText(Accountnum)

hideKeyboard()

Mobile.delay(1)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/Txt_Re-enter account number'), 30)

typeText(Accountnum)

hideKeyboard()

Mobile.delay(1)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/txt_Enter SWIFT code'), 30)

typeText(swiftcode)

hideKeyboard()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_Bank details_Continue'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_Bank details_Continue'), 30)

Mobile.delay(5)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/btn_Bank details_Continue'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/btn_Bank details_Continue'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/txt_input_Beneficiary name'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/txt_input_Beneficiary name'), 30)

Mobile.delay(1)

typeText(inputBeneficiary)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'IFT E2E', 2, 4, inputBeneficiary)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/txt_input nickname'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/1New_Inter_AccountNmber/txt_input nickname'), 30)

Mobile.delay(1)

typeText(inputNickname)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'IFT E2E', 2, 5, inputNickname)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/txt_input Building Name'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/txt_input Building Name'), 30)

Mobile.delay(1)

typeText(buildingName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/txt_input_Strret Name'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/txt_input_Strret Name'), 30)

Mobile.delay(1)

typeText(streetName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

Mobile.scrollToText('City')

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/txt_input_City Name'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/txt_input_City Name'), 30)

Mobile.delay(1)

typeText(cityName)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/IFT/txt_input_first passcode digit'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/IFT/txt_input_first passcode digit'), 30)

Mobile.delay(1)

typeText(password)

Mobile.delay(1)

hideKeyboard()

Mobile.delay(1)
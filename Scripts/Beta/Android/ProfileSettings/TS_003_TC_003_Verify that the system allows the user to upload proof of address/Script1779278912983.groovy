import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint

// Excel File Path
String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

not_run: WebUI.callTestCase(findTestCase('Beta/Android/ProfileSettings/Login_J/Login_android_J'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

//def Excel_phNumber = findTestData('Profile Setting E2E').getValue('phNumber', 2)
Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Customer Profile/tap_PersonalDetails'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Existing_Address'), 
    30)

String get_Exist_Address = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Existing_Address'), 
    10)

println('get_Exist_Address: ' + get_Exist_Address)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Profile Setting E2E', 3, 1, get_Exist_Address)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Address'), 30)

String get_AddressTxt = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Address'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_AddressTxt, 'Address')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Edit_Address'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Edit_Address'), 30)

Mobile.delay(2)

// Disclaimer validation
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Disclaimer(Address)'), 
    30)

String get_DisclaimerAddress = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Disclaimer(Address)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_DisclaimerAddress, 'Upload any one of the following: Ejari, latest utility bill, latest phone bill, latest Internet bill')

// File Format Validation
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt_Upload files Format (Address)'), 
    30)

String get_Files_Format = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt_Upload files Format (Address)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Files_Format, 'Upload a file in PDF, JPEG, or PNG format')

// in Address/Browserstack.jpg
//// ── Push passport PNG file to device ─────────────────────────────────────
//String projectDir = RunConfiguration.getProjectDir()
//byte[] frontBytes = new File("$projectDir/Assets/Address/Browserstack.jpg").bytes
//androidDriver.pushFile('/sdcard/Download/Browserstack.jpg', frontBytes)
//KeywordUtil.logInfo("File pushed — size: ${frontBytes.length} bytes")
//WebUI.delay(2)
// Tap Upload
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Upload proof of your address'), 
    30)

String get_Uploadproof_of_your_address = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Upload proof of your address'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Uploadproof_of_your_address, 'Upload proof of your address')

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Upload proof of your address'), 30)

Mobile.delay(2)

//
//// ── Handle file picker ────────────────────────────────────────────────────
//KeywordUtil.logInfo("Calling handleFilePicker for Android")
//CustomKeywords.'data.MobileFileHelper.handleFilePicker'('Browserstack.jpg', 'android')
//KeywordUtil.logInfo('File picker handled')
//
//// ── Check if Continue is now active ──────────────────────────────────────
//boolean continueActive = false
//try {
//	Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/profile_Passport/btn_Continue'), 5)
//	continueActive = true
//	KeywordUtil.logInfo('Continue button is active — upload successful')
//} catch (Exception e) {
//	KeywordUtil.logInfo('Continue not active — app may have opened image in viewer')
//}
//
//// ── If image opened in viewer press Back ──────────────────────────────────
//if (!continueActive) {
//	try {
//		androidDriver.pressKey(new KeyEvent(AndroidKey.BACK))
//		WebUI.delay(2)
//		KeywordUtil.logInfo('Pressed Back from viewer')
//	} catch (Exception e) {
//		KeywordUtil.logInfo("Back press failed: ${e.message}")
//	}
//}
//JPG file upload
// Scroll down
scrollAndTapADB(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_BrowserStack.jpg'))

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_BrowserStack.jpg'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_BrowserStack.jpg'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Upload (Address)'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Upload (Address)'), 30)

try {
    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Upload (Address)'), 30)
}
catch (Exception e) {
} 

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated = Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Review Details(Address)'), 
    5)

if (!(isNavigated)) {
    println('⚠️ First tap didn\'t navigate - trying again')

    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Upload (Address)'), 30)

    Mobile.delay(3)
}

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Review Details(Address)'), 
    30)

String get_ReviewDetails = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Review Details(Address)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_ReviewDetails, 'Review Details')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_Confirm_Address_Disclimer'), 
    30)

String get_Confirm_Address_Disclimer = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_Confirm_Address_Disclimer'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Confirm_Address_Disclimer, 'Confirm your address details, ensure all details are correct')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Edit_AddressDetails(New)'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Edit_AddressDetails(New)'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Edit address Details(Page)'), 
    30)

String get_Editaddress = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_txt Edit address Details(Page)'), 
    10)

CustomKeywords.'data.Validation.validate1'(get_Editaddress, 'Edit address Details')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_uploadedFilename'), 
    30)

String get_uploadedFilename = Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/get_uploadedFilename'), 
    10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Country_Dropdown'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Country_Dropdown'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_Country'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_Country'), 30)

// text fields
// ApartmentUnit input text
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt ApartmentUnit'), 
    30)

TestObject inputApartmentUnit = findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt ApartmentUnit')

def randomNum1 = new Random().nextInt(10)

def editedApartment = 'Aki' + randomNum1

println('editedApartment ' + editedApartment)

Mobile.tap(inputApartmentUnit, 10)

// Enter new text
// Get driver
AndroidDriver driver = ((MobileDriverFactory.getDriver()) as AndroidDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt ApartmentUnit'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt ApartmentUnit'), 10)

Mobile.delay(2)

// Type apartmentUnit character by character (BrowserStack compatible)
for (int i = 0; i < editedApartment.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(editedApartment.charAt(i))])

    Thread.sleep(300)
}

// Building input text
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Building'), 
    30)

TestObject inputBuilding = findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Building')

def randomNum2 = new Random().nextInt(10)

def editedBuilding = 'Kila' + randomNum2

println('editedBuilding ' + editedBuilding)

Mobile.tap(inputBuilding, 10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Building'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Building'), 10)

Mobile.delay(2)

// Type apartmentUnit character by character (BrowserStack compatible)
for (int i = 0; i < editedBuilding.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(editedBuilding.charAt(i))])

    Thread.sleep(300)
}

// Street input text
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Street'), 30)

TestObject inputStreet = findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Street')

def randomNum3 = new Random().nextInt(10)

def editedStreet = 'Logi' + randomNum3

println('editedStreet ' + editedStreet)

Mobile.tap(inputStreet, 10)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Street'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/input_txt Street'), 10)

Mobile.delay(2)

// Type apartmentUnit character by character (BrowserStack compatible)
for (int i = 0; i < editedStreet.length(); i++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(editedStreet.charAt(i))])

    Thread.sleep(300)
}

// Scroll down
scrollAndTapADB(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Town and City_Dropdown'))

// Select Region
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_State_Region_Dropdown'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_State_Region_Dropdown'), 30)

Mobile.delay(1 // Scroll down method
    )

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_State_Region'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_State_Region'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Town and City_Dropdown'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/tap_Town and City_Dropdown'), 30)

Mobile.delay(1 // Scroll down method
    )

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_TownCity'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/select_TownCity'), 30)

Mobile.delay(1 // Scroll down method
    )

// Continue btn Edit Address
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Continue (Edit Address)'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/Customer Profile/btn_Continue (Edit Address)'), 30)

Mobile.delay(3 // Scroll down method
    )

def scrollAndTapADB(TestObject object) {
    boolean elementFound = false

    int maxScrolls = 8

    for (int i = 0; i < maxScrolls; i++) {
        if (Mobile.verifyElementVisible(object, 3, FailureHandling.OPTIONAL)) {
            elementFound = true

            println('Element found')

            Mobile.tap(object, 10)

            break
        }
        
        println('Scrolling down... Attempt: ' + (i + 1))

        Mobile.swipe(500, 1600, 500, 500)

        Mobile.delay(2)
    }
    
    if (!(elementFound)) {
        assert false : 'Element not found after scrolling'
    }
}


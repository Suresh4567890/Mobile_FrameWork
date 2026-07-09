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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.ios.IOSDriver as IOSDriver

import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration


//precondition--1.photo should be in deleted state
//precondition--2.login should be with automation1

//import io.appium.java_client.MobileElement
WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

//Execution done by login credential automation 1
IOSDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/bottom_Navigation_Bar/lnk_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/txt_Initials'), 30)
String nameInitials1 = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/txt_Initials'), 30)
println(nameInitials1)
Mobile.verifyEqual(nameInitials1, "SK")

//String fullNameRM = Mobile.getText(
//	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/txt_Initials'), 5)
//println(fullNameRM)
//Mobile.verifyEqual(fullNameRM, "PV")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)



//String userInitials

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkCamera'), 30)
String textCamera = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkCamera'), 10)
println(textCamera)
Mobile.verifyEqual(textCamera, "Camera")



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkGallery'), 30)
String textGallery = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkGallery'), 10)
println(textGallery)
Mobile.verifyEqual(textGallery, "Gallery")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkCamera'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkCamera'), 30)



try {
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/allow_Camera'), 30)

	Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/allow_Camera'), 30)

	
} catch (Exception e) {
	println("Allowing camera once" + e.getMessage())
}

try {

	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/allow_camera_ok'), 30)

		Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/allow_camera_ok'), 30)
//	
	
} catch (Exception e) {
	println("Allowing camera once" + e.getMessage())
}
try {

		Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/cam_ok'), 30)

			Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/cam_ok'), 30)
		
		
	
} catch (Exception e) {
	println("Allowing camera once" + e.getMessage())
}



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/takeCameraPicture'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/takeCameraPicture'), 30)


//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/toastSuccessCamera'), 30)
String successtoastCamera = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/toastSuccessCamera'), 100)
println(successtoastCamera)
Mobile.verifyEqual(successtoastCamera, "Profile uploaded")
Mobile.delay(5)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkRemovePhoto'), 30)
String textRemovePhoto = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkRemovePhoto'), 20)
println(textRemovePhoto)
Mobile.verifyEqual(textRemovePhoto, "Remove photo")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkRemovePhoto'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkRemovePhoto'), 30)


//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/toastSuccessRemovalPhoto'), 30)
String successtoastRemoval = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/toastSuccessRemovalPhoto'), 30)
println(successtoastRemoval)
Mobile.verifyEqual(successtoastRemoval, "Profile photo removed")



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/txt_Initials'), 30)
String nameInitials = Mobile.getText(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/txt_Initials'), 20)
println(nameInitials)
Mobile.verifyEqual(nameInitials, "SK")


// new ones for upload image using injection

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/editPicLink'), 30)
//
//
////// ── Push passport PNG file to device ─────────────────────────────────────
//// Pushing to Chrome's sandbox — appears as On My iPhone → Chrome folder in Files picker
//String projectDir = RunConfiguration.getProjectDir()
//byte[] frontBytes = new File("$projectDir/Assets/InvalidSizeImage/500kb.jpg").bytes
//driver.pushFile('@com.google.chrome.ios/Documents/500kb.jpg', frontBytes)
//KeywordUtil.logInfo("File pushed — size: ${frontBytes.length} bytes")
//WebUI.delay(2)
////
////
////
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkGallery'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_photoValidations/lnkGallery'), 30)
////
//
////// ── Handle file picker (iOS) ──────────────────────────────────────────────
//// handleIOSPicker: taps Browse → On My iPhone → Chrome folder → selects file
//KeywordUtil.logInfo("Calling handleFilePicker for iOS")
//CustomKeywords.'data.MobileFileHelper.handleFilePicker'('500kb.jpg', 'ios')
//KeywordUtil.logInfo('File picker handled')


Mobile.closeApplication()
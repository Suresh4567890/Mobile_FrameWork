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

// new ones
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.android.AndroidDriver
import com.kms.katalon.core.testdata.TestDataFactory



// precondition  initially pro pic for automation1 should not be preseent

WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)

AndroidDriver driver = MobileDriverFactory.getDriver()

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_initials'), 30)
String nameInitials1 = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_initials'), 50)
println(nameInitials1)
Mobile.verifyEqual(nameInitials1, "SK")

//ttttttttttttttttttttttttttt

//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)


//
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 30)
String textCamera = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 10)
println(textCamera)
Mobile.verifyEqual(textCamera, "Camera")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
String textGallery = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 20)
println(textGallery)
Mobile.verifyEqual(textGallery, "Gallery")
//
//

//  CAMERA
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 30)
//
//
//
try {
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/Cam_whileUsingTheApp'), 5)

	Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/Cam_whileUsingTheApp'), 5)

	
} catch (Exception e) {
	println("Allowing camera once" + e.getMessage())
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/btnTakePhoto'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/btnTakePhoto'), 30)
//
//// toast message needs to be fetched
String successtoastCamera = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/toast_profileUploadedCamera'), 100)
println(successtoastCamera)
Mobile.verifyEqual(successtoastCamera, "Profile uploaded")
Mobile.delay(2)
//

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
Mobile.delay(1)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)
String textRemovePhoto = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 20)
println(textRemovePhoto)
Mobile.verifyEqual(textRemovePhoto, "Remove photo")
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)
//
String successtoastcam = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/toastProPicDeleted'), 100)
println(successtoastcam)
Mobile.verifyEqual(successtoastcam, "Profile photo removed")


   // GALLERY

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/randomImageOne'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/randomImageOne'), 30)


String successtoastgallery = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/toast_profileUploadedCamera'), 100)
println(successtoastgallery)
Mobile.verifyEqual(successtoastgallery, "Profile uploaded")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
Mobile.delay(1)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)
String textRemovePhotoGal = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 20)
println(textRemovePhotoGal)
Mobile.verifyEqual(textRemovePhotoGal, "Remove photo")
//
Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)
//
String successtoastRemovalGallery = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/toastProPicDeleted'), 10)
println(successtoastRemovalGallery)
Mobile.verifyEqual(successtoastRemovalGallery, "Profile photo removed")

String nameInitials2 = Mobile.getText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_initials'), 10)
println(nameInitials2)
Mobile.verifyEqual(nameInitials2, "SK")
//tttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttt



//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//
//
//
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)







//
//
//String nameInitials = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_initials'), 5)
//println(nameInitials)
//Mobile.verifyEqual(nameInitials, "SK")


// EARLIER ANDROID


//String FullName = Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_FullName'), 5)
//println(FullName)
//
//// Extract initials
//String initials = FullName.trim().split("\\s+").collect { it[0].toUpperCase() }.join("")
//println(initials)
//
//String fetchedInitials=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txt_initials'), 5)
//println(fetchedInitials)
//
//
//Mobile.verifyEqual(initials, fetchedInitials)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//String txtCamera=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 5)
//println(txtCamera)
//Mobile.verifyEqual(txtCamera, "Camera")
//
//String txtGallary=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 5)
//println(txtGallary)
//Mobile.verifyEqual(txtCamera, "Gallery")
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/text_camera'), 30)
//
//try {
//    Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txtWhileUsingApp'), 30)
//    Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txtWhileUsingApp'), 30)
//    println("'While Using App' permission dialog handled successfully")
//} catch (Exception e) {
//    println("'While Using App' prompt not appeared - skipping: " + e.getMessage())
//}
//
//
//String textCancel=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/txtCancel'), 5)
//println(textCancel)
//
//
//Mobile.verifyEqual(textCancel, "Cancel")
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/camaraClickBtn'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/camaraClickBtn'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/profilePicUploadedSuccess'), 40)
//
//String successValidation=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/profilePicUploadedSuccess'), 5)
//println(successValidation)
//
//
//Mobile.verifyEqual(successValidation, "Profile uploaded")
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/randomImageOne'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/randomImageOne'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/successValidationGallery'), 40)
//
//String successValidationgallery=Mobile.getText(
//	findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/successValidationGallery'), 5)
//println(successValidationgallery)
//
//
//Mobile.verifyEqual(successValidationgallery, "Profile uploaded")
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 30)
//String successValidationgallery=Mobile.getText(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textRemovePhoto'), 5)
//println(successValidationgallery)
//
//
//Mobile.verifyEqual(successValidationgallery, "Profile uploaded")
//
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/randomImageOne'), 30)

Mobile.closeApplication()







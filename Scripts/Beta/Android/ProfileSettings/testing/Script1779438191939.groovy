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

import utility.WriteExcel_ClmnName
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration





//WriteExcel_ClmnName excel = new WriteExcel_ClmnName()
//
//
//String filePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'
//String sheetName = "Profile_1"
//String columnName = "Current_Password"
//int rowNumber = 2
//
//String value = excel.getCellValue(filePath, sheetName, columnName, rowNumber)
//String value2 = excel.getCellValue(filePath, sheetName, columnName, 3)
//println("Excel Value : " + value)
//println("Excel Value : " + value2)




String amountFromExcel = findTestData('Profile Setting E2E').getValue('Email_OTP', 2)
println("Excel Value : " + amountFromExcel)




// Current_Password
// New_Password

// Profile_1    C:\Users\SebinR\Desktop\EIB_Mob_Final_30Apr\EIB_Mobile\Excel Data
 



// precondition  initially pro pic for automation1 should not be preseent

//WebUI.callTestCase(findTestCase('Beta/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)
//
//AndroidDriver driver = MobileDriverFactory.getDriver()
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/bottom_Navigation_Bar/nav_bar_dashboard_bank'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/editPiclnk'), 30)
////
//
////
//
//
//// here i want to call this common mnethod for uploading the photo
//
//
//
//
//
//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
//
//Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_photo_validations/textGallery'), 30)
//
//CustomKeywords.'data.MobileFileHelper.handleFilePicker'('valid.jpeg', 'android')






//String imagePath="C:\Users\SebinR\Desktop\EIB_Mob_Final_30Apr\EIB_Mobile\Assets\InvalidSizeImage";

//C:\Users\SebinR\Desktop\EIB_Mob_Final_30Apr\EIB_Mobile\Assets\InvalidSizeImage
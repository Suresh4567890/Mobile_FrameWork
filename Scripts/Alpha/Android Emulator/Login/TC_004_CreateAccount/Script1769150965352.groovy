import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String MobNumber = new BigDecimal(findTestData('Account to Account Transfer_DataFile').getValue('DubaiMobileNumber', 1)).toPlainString()


String Email = GlobalVariable.Email
Mobile.startApplication(GlobalVariable.apk_path, false)

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Btn_Create account'), 30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Btn_Create account'), 30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/Txt_Mobile number'), 30)

for (char c : MobNumber.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/txt_ Email'), 30)

for (char c : Email.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(200)
}

Mobile.delay(1)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Login/CreateAccount/btn_Continue'), 30)


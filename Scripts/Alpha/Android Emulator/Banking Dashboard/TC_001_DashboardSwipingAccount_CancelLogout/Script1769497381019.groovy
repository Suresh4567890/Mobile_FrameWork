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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.callTestCase(findTestCase('Alpha/Android Emulator/Login/TC_002_User Login_Emulator'), [:], FailureHandling.STOP_ON_FAILURE)

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.takeScreenshot()

Mobile.delay(5)

String swipeLeftCommand = 'adb shell input swipe 918 720 162 720 500'

for (int i = 0; i < 5; i++) {
    Runtime.getRuntime().exec(swipeLeftCommand).waitFor()

    Mobile.takeScreenshot()

    Thread.sleep(3000)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_clickprofileTD'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_clickprofileTD'), 
    30)

Mobile.takeScreenshot()

Mobile.delay(2)

scrollAndTapADB(findTestObject('Alpha/Android_Emulator/Account to Account/BackToDashboard_And_Logout/btn_logout'))

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Banking Dashboard/btn_logout(Cancel)'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Banking Dashboard/btn_logout(Cancel)'), 30)

Mobile.takeScreenshot()

def scrollAndTapADB(TestObject object) {
    if (Mobile.verifyElementVisible(object, 2, FailureHandling.OPTIONAL)) {
        println('Element already visible, no scroll needed')

        Mobile.tap(object, 5)

        return null
    }
    
    println('Scrolling down once using ADB...')

    try {
        String command = 'adb shell input swipe 540 1500 540 500 500'

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(1500)

        Mobile.waitForElementPresent(object, 10)

        Mobile.delay(1)

        if (Mobile.verifyElementVisible(object, 5, FailureHandling.OPTIONAL)) {
            println('Element now visible after scroll, tapping...')

            Mobile.tap(object, 5)

            println('Scroll and tap completed successfully')
        } else {
            println('WARNING: Element still not visible after scroll, attempting tap anyway')

            Mobile.tap(object, 5)
        }
    }
    catch (Exception e) {
        println('Scroll process encountered error: ' + e.getMessage())

        println('Attempting direct tap...')

        try {
            Mobile.tap(object, 5)
        }
        catch (Exception e2) {
            println('Direct tap also failed: ' + e2.getMessage())
        } 
    } 
}

Mobile.delay(5)

Mobile.closeApplication()

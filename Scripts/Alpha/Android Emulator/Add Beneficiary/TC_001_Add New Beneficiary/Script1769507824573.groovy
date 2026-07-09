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

String password = GlobalVariable.password

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Account to Account Transfer_DataFile.xlsx'

String Banificary = findTestData('Account to Account Transfer_DataFile').getValue('List Of Beneficiary', 2)

String BanificaryName = findTestData('Account to Account Transfer_DataFile').getValue('Name Of Beneficiary', 2)

String BanificaryNickName = findTestData('Account to Account Transfer_DataFile').getValue('Name Of Beneficiary', 1)

String MobNumber = new BigDecimal(findTestData('Account to Account Transfer_DataFile').getValue('DubaiMobileNumber', 1)).toPlainString()

String Status = 'New Beneficiary Saved'

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/Btn_Bank'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Account to Account/DashBoard_Menu/btn_ Send money'), 30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 
    30)

Mobile.takeScreenshot()

Mobile.tap(findTestObject('Alpha/Android_Emulator/Transfer Within EIB Bank/DomesticTransfer/Btn_Domestic transfer'), 30)

//Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 30)
//Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Manage Beneficiary'), 30)
Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Within EIB accounts'), 
    30)

Mobile.tap(findTestObject('Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Within EIB accounts'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_New beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_New beneficiary'), 
    30)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Domestic beneficiary'), 
    30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/DropDown_Domestic beneficiary'), 
    30)

Mobile.takeScreenshot()


enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/Txt_Enter IBAN Number'), 
    Banificary, 200)

Mobile.hideKeyboard()

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Continue'), 30)


Mobile.delay(3)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Continue'), 30)

enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/txt_Contact Name'), BanificaryName, 
    200)

Mobile.hideKeyboard()

enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/txt_Nick name'), BanificaryNickName, 
    200)

Mobile.hideKeyboard()

enterTextViaADB(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/txt_Mobile number (optional)'), 
    MobNumber, 200)

Mobile.takeScreenshot()

Mobile.delay(1)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/manage beneficinary/btn_Continue'), 30)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/txt_EnterPasscode'), 30)

for (char c : password.toCharArray()) {
    String command = 'adb shell input text ' + c

    Runtime.getRuntime().exec(command).waitFor()

    Thread.sleep(300)
}

Mobile.delay(6)

Mobile.hideKeyboard()

Mobile.takeScreenshot()

String NewBeni = Mobile.getText(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/Gettxt_New Beneficiary Saved'), 
    30)

println('The Transact Message is: ' + NewBeni)

CustomKeywords.'data.Validation.validate1'(NewBeni, Status)

Mobile.tap(findTestObject('Object Repository/Alpha/Android_Emulator/Add Beneficiary/FieldsEnter/btn_Go to dashboard'), 30)

Mobile.takeScreenshot()

Mobile.delay(3)

Mobile.closeApplication()

def enterTextViaADB(TestObject object, String text, int delayMs = 200) {
    Mobile.tap(object, 5)

    Mobile.delay(2)

    for (char c : text.toCharArray()) {
        String command = 'adb shell input text ' + c

        Runtime.getRuntime().exec(command).waitFor()

        Thread.sleep(delayMs)
    }
    
    Mobile.delay(1)

    Mobile.hideKeyboard()
}
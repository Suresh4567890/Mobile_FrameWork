import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import io.appium.java_client.AppiumDriver as AppiumDriver
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

String username = GlobalVariable.username

String password = GlobalVariable.password

String Account = findTestData('Beta1_Request Cheque book').getValue('Account Type', 1)

not_run: Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Bank'), 30)

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Bank'), 30)

Mobile.waitForElementPresent(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

String ValidateRqCheque = Mobile.getText(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

CustomKeywords.'data.Validation.validate1'(ValidateRqCheque, 'Request cheque book')

Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Request Cheque Book'), 30)

if (Mobile.verifyElementExist(findTestObject('Object Repository/Beta1/Android/Request Cheque Book/validate_No Cheque Book request Found'), 
    10, FailureHandling.OPTIONAL)) {
    println('No Cheque Book request Found') // Verify Track Request screen is displayed
    // Verify status flow: Initiated → In-process → Delivered
    // Read and write Initiated Date
    // Validate other fields exist
    // Read and write all field values to Excel
} else {
    println('Cheque Book request Found')

    AppiumDriver driver = MobileDriverFactory.getDriver()

    List<WebElement> chequeList = driver.findElements(By.xpath('//android.view.ViewGroup[contains(@content-desc,\'Est. delivery\')]'))

    int count = chequeList.size()

    println('Total cheque menus found: ' + count)

    CustomKeywords.'utility.WriteExcel_ClmnName.setCellValue'(excelFilePath, 'Beta1_Request Cheque book', 'Number of Cheque List', 
        3, count.toString())

    for (int i = 0; i < count; i++) {
        chequeList = driver.findElements(By.xpath('//android.view.ViewGroup[contains(@content-desc,\'Est. delivery\')]'))

        chequeList.get(i).click()

        println('Clicked cheque menu : ' + (i + 1))

        Mobile.delay(2)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_validate Track Request Screen'), 10)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_track Status_Initiated'), 10)

        println('Initiated status is present')

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_track Status_In-process'), 10)

        println('In-process status is present')

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_track Status_Delivered'), 10)

        println('Delivered status is present')

        println('Status flow verified: Initiated → In-process → Delivered')

        Mobile.delay(2)

        String initiatedDate = Mobile.getText(findTestObject('Beta1/Android/Track Cheque Book/txt_track Status_Initiated_Date Time'), 
            10)

        println('Initiated Date = ' + initiatedDate)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Request Cheque book', 2, 7, initiatedDate)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_validate Reference ID'), 10)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_validate Account Name'), 10)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_validate Account Number'), 10)

        Mobile.verifyElementExist(findTestObject('Beta1/Android/Track Cheque Book/txt_validate Est. delivery date'), 10)

        Mobile.delay(2)

        String referenceID = Mobile.getText(findTestObject('Beta1/Android/Track Cheque Book/txt_get Reference ID'), 10)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Request Cheque book', 2, 3, referenceID)

        String accountName = Mobile.getText(findTestObject('Beta1/Android/Track Cheque Book/txt_get Account Name'), 10)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Request Cheque book', 2, 4, accountName)

        String accountNumber = Mobile.getText(findTestObject('Beta1/Android/Track Cheque Book/txt_get Account Number'), 
            10)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Request Cheque book', 2, 5, accountNumber)

        String estDeliveryDate = Mobile.getText(findTestObject('Beta1/Android/Track Cheque Book/txt_get Estimated Delivery Date'), 
            10)

        println('Estimated Delivery Date: ' + estDeliveryDate)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'Beta1_Request Cheque book', 2, 6, estDeliveryDate)

        Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Back_ChequeList'), 10)

        Mobile.delay(2)
    }
    
    Mobile.tap(findTestObject('Beta1/Android/Request Cheque Book/btn_Close_Cheque List'), 10)
}

println('Script completed successfully.')



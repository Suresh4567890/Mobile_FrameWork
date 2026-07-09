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
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import io.appium.java_client.android.AndroidDriver as AndroidDriver

not_run: Mobile.callTestCase(findTestCase('Beta/Android/Savings Account/common_SignIn_Android'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/common_SignIn_Parallel_Android'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ================= WAIT =================
Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)

// ================= TEST DATA =================
String password = GlobalVariable.password

String currency = findTestData('SA E2E_TestData').getValue('Currency', 4)

// ================= DYNAMIC AMOUNT =================
String amountFromExcel = findTestData('SA E2E_TestData').getValue('Amount', 4)

// FIX: Use 'def' instead of 'double' to avoid Groovy scope resolution issues
def amount = Double.parseDouble(amountFromExcel)

String inputAmount = String.valueOf(((amount) as int))

println('Generated Amount: ' + inputAmount)

def updatedAmount = amount + 3

String originalNickname = findTestData('SA E2E_TestData').getValue('Nickname', 4)

// Remove digits if already present
String baseNickname = originalNickname.replaceAll('\\d', '')

// Generate random nickname for every account opening, random 4-digit number
String randomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + randomDigits

println('Generated Nickname: ' + inputNickname)

String scrollText = 'Open now'

// ================= NAVIGATION =================
Mobile.tap(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 30)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.scrollToText(scrollText)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_open New Savings Account'), 30)

// ================= CURRENCY =================
String currencyCode = currency.replaceAll('.*\\((.*)\\)', '$1')

TestObject currencyObj = findTestObject('Beta/Android/Pages/Savings Account Open/txt_currency_dynamic', [('currency') : currencyCode])

boolean found = false

for (int i = 0; i < 5; i++) {
    if (Mobile.waitForElementPresent(currencyObj, 3, FailureHandling.OPTIONAL)) {
        found = true

        break
    }
    
    Mobile.swipe(500, 1500, 500, 500)
}

if (found) {
    Mobile.tap(currencyObj, 10)

    Mobile.comment('Selected currency: ' + currency)
} else {
    KeywordUtil.markFailed('Currency not found: ' + currency)
}

// ================= ACCOUNT VALIDATION + MAX TRACK =================
TestObject popupBtn = findTestObject('Beta/Android/Pages/Savings Account Open/btn_default account change')

double maxBalance = -1

int bestIndex = -1

int i = 0

int maxAccounts = 50

while (i < maxAccounts) {
    println(('------ Checking Account Index: ' + i) + ' ------')

    if (Mobile.waitForElementPresent(popupBtn, 5, FailureHandling.OPTIONAL)) {
        Mobile.tap(popupBtn, 10)
    } else {
        KeywordUtil.markFailed('Popup button not found')
    }
    
    Mobile.delay(1)

    String resId = 'send_money_transactions_empty_state_select_principal_overlay_view_015_' + i

    TestObject account = new TestObject()

    account.addProperty('resource-id', ConditionType.EQUALS, resId)

    boolean isPresent = Mobile.waitForElementPresent(account, 5, FailureHandling.OPTIONAL)

    if (!(isPresent)) {
        println('No more accounts found. Total checked: ' + i)

        Mobile.tapAtPosition(500, 300)

        break
    }
    
    Mobile.tap(account, 10)

    Mobile.delay(1)

    TestObject balanceObj = findTestObject('Beta/Android/Pages/Savings Account Open/txt_balance')

    Mobile.waitForElementPresent(balanceObj, 10)

    String balanceText = Mobile.getText(balanceObj, 10)

    println('Balance Text: ' + balanceText)

    String cleanBalance = balanceText.replaceAll('[^0-9.]', '')

    if ((cleanBalance == null) || cleanBalance.trim().isEmpty()) {
        KeywordUtil.markFailed('Invalid balance at index: ' + i)
    }
    
    double balance = Double.parseDouble(cleanBalance)

    println('Parsed Balance: ' + balance)

    if (balance > maxBalance) {
        maxBalance = balance

        bestIndex = i
    }
    
    i++
}

// ================= FINAL SELECTION =================
println((('Highest Balance: ' + maxBalance) + ' at index: ') + bestIndex)

if (bestIndex == -1) {
    KeywordUtil.markFailed('No valid accounts found')
}

Mobile.tap(popupBtn, 10)

Mobile.delay(1)

String bestResId = 'send_money_transactions_empty_state_select_principal_overlay_view_015_' + bestIndex

TestObject bestAccount = new TestObject()

bestAccount.addProperty('resource-id', ConditionType.EQUALS, bestResId)

Mobile.waitForElementPresent(bestAccount, 10)

Mobile.tap(bestAccount, 10)

println('Selected highest balance account')

// ================= FINAL VALIDATION =================
if (maxBalance >= amount) {
    KeywordUtil.markPassed('Balance is sufficient')
} else {
    KeywordUtil.markFailed('Balance is insufficient')
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Funding Account Number'), 
    30)

String fundingAccountNumber = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Funding Account Number'), 
    30)

println('Captured funding account number from ui: ' + fundingAccountNumber)

// ================= ENTER AMOUNT =================
TestObject amountField = findTestObject('Beta/Android/Pages/Savings Account Open/txt_input Amount')

Mobile.tap(amountField, 10)

Mobile.delay(2)

for (int k = 0; k < inputAmount.length(); k++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(inputAmount.charAt(k))])

    Thread.sleep(300)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported on this device: ' + e.getMessage())
} 

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 2, String.valueOf(((updatedAmount) as int)))

// ================= ENTER NICKNAME =================
TestObject nicknameField = findTestObject('Beta/Android/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(nicknameField, 10)

Mobile.delay(2)

for (int j = 0; j < inputNickname.length(); j++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(inputNickname.charAt(j))])

    Thread.sleep(300)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported on this device: ' + e.getMessage())
} 

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 3, inputNickname)

// ================= FINAL ACTIONS =================
Mobile.delay(2)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/link_terms and condition'), 
    30)

not_run: Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.delay(3)

not_run: Mobile.delay(3)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/link_Key Facts Statement'), 
    30)

not_run: Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 
    30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 30)

Mobile.delay(2)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

TestObject verifyReviewDetailsScreenExist = findTestObject('Beta/Android/Pages/Savings Account Open/txt_verify_Review Details')

if (!(Mobile.waitForElementPresent(verifyReviewDetailsScreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('The screen is not navigated to the Review Screen')
}

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate funding Account Balence'), 
    30)

String fundingAccountBalence = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate funding Account Balence'), 
    30)

println('Captured funding account balance from review screen: ' + fundingAccountBalence)

String cleanAccountBalance = fundingAccountBalence.replaceAll('[^0-9.]', '')

double uiBalance = Double.parseDouble(cleanAccountBalance)

println((('UI Balance: ' + uiBalance) + ' | Max Balance: ') + maxBalance)

CustomKeywords.'data.Validation.validate'(String.valueOf(uiBalance), String.valueOf(maxBalance))

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate funding Account Number Review Screen'), 
    30)

String fundingAccountNumberReview = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate funding Account Number Review Screen'), 
    30)

println('Captured funding account number from review screen: ' + fundingAccountNumberReview)

CustomKeywords.'data.Validation.validate'(fundingAccountNumberReview, fundingAccountNumber)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Nick Name'), 30)

String validateNickname = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Nick Name'), 
    30)

println('Captured nickname from review screen: ' + validateNickname)

CustomKeywords.'data.Validation.validate'(validateNickname, inputNickname)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate input Amount'), 30)

String validateinputAmount = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate input Amount'), 
    30)

println('Captured amount from review screen: ' + validateinputAmount)

String cleanAmount = validateinputAmount.replaceAll('[^0-9.]', '')

double uiAmount = Double.parseDouble(cleanAmount)

CustomKeywords.'data.Validation.validate'(String.valueOf(uiAmount), String.valueOf(amount))

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.delay(3)

TestObject verifypasscodescreenExist = findTestObject('Beta/Android/Pages/Savings Account Open/txt_verify passcode screen')

if (!(Mobile.waitForElementPresent(verifypasscodescreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('passcode entering popup is not appeared')
}

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_first passcode digit Textbox'), 30)

Mobile.delay(3)

for (int p = 0; p < password.length(); p++) {
    driver.executeScript('mobile: type', [('text') : String.valueOf(password.charAt(p))])

    Thread.sleep(500)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported on this device: ' + e.getMessage())
} 

Mobile.delay(3)

TestObject verifySuccessMsg = findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate_success msg')

if (!(Mobile.waitForElementPresent(verifySuccessMsg, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Savings Account has been created successfully message is not appeared')
}

String successMsg = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate_success msg'), 30)

CustomKeywords.'data.Validation.validate1'(successMsg, 'has been created successfully')

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Dashboard_Home icon'), 30)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Dashboard_Home icon'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/btn_validate Domestic transfer icon'), 
    30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)

Mobile.tap(findTestObject('Beta/Android/Menu/btn_Dashboard_Bank icon'), 60)

Mobile.delay(3)

// ================= SESSION EXPIRY HANDLER =================
CustomKeywords.'data.SessionHandler_Android.handleSessionExpiry'()

// ================= ACCOUNT CARD VALIDATION =================
boolean isMatched = false

int maxCards = 60

int swipeCount = 0

for (int s = 0; s < maxCards; s++) {
    println(((('========== Checking Card: ' + s) + ' | SwipeCount: ') + swipeCount) + ' ==========')

    // ================= BUILD CARD OBJECT USING SWIPE COUNT =================
    String cardResId = ('__CAROUSEL_ITEM_' + swipeCount) + '__'

    TestObject cardObj = new TestObject('carouselCard_' + swipeCount)

    cardObj.addProperty('resource-id', ConditionType.EQUALS, cardResId)

    println('Looking for: ' + cardResId)

    // ================= CONFIRM CARD EXISTS IN DOM =================
    boolean cardVisible = Mobile.waitForElementPresent(cardObj, 10, FailureHandling.OPTIONAL)

    if (!(cardVisible)) {
        println((('Card ' + cardResId) + ' not found — end of carousel. Total checked: ') + s)

        break
    }
    
    println(('Found: ' + cardResId) + ' — tapping')

    // ================= TAP CARD =================
    Mobile.tap(cardObj, 10)

    Thread.sleep(4000)

    // ================= READ NICKNAME =================
    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_card_verify nickname'), 15)

    Thread.sleep(1000)

    String cardNickname = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_card_verify nickname'), 
        10)

    println(((('Nickname: [' + cardNickname) + '] | Expected: [') + inputNickname) + ']')

    // ================= READ BALANCE =================
    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/Savings Account Open/txt_card_verify balence'), 15)

    String balanceText = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_card_verify balence'), 
        10)

    double cardBalance = Double.parseDouble(balanceText.replaceAll('[^0-9.]', ''))

    println(((('Balance: [' + cardBalance) + '] | Expected: [') + amount) + ']')

    // ================= READ ACCOUNT TYPE =================
    Mobile.waitForElementPresent(findTestObject('Beta/Android/Pages/View Newly created Account/txt_validate_Account type'), 
        15)

    String accountType = Mobile.getText(findTestObject('Beta/Android/Pages/View Newly created Account/txt_validate_Account type'), 
        10)

    println(('Account Type: [' + accountType) + '] | Expected: [Savings account]')

    // ================= MATCH CHECK =================
    boolean isNameMatch = cardNickname.trim().equalsIgnoreCase(inputNickname.trim())

    boolean isBalanceMatch = Math.abs(cardBalance - amount) < 0.01

    boolean isAccountTypeMatch = accountType.trim().equalsIgnoreCase('Savings account')

    println((((('Match → name:' + isNameMatch) + ' | balance:') + isBalanceMatch) + ' | accountType:') + isAccountTypeMatch)

    if ((isNameMatch && isBalanceMatch) && isAccountTypeMatch) {
        println((('MATCH FOUND at card: ' + s) + ' resource-id: ') + cardResId)

        isMatched = true

        // ================= VALIDATE UI ELEMENTS PRESENT =================
        Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/View Newly created Account/btn_validate_Account Details'), 
            30)

        println('Account Details button is present')

        Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/View Newly created Account/btn_validate_Domestic Transfer'), 
            30)

        println('Domestic Transfer button is present')

        Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/View Newly created Account/btn_validate_Download Statement'), 
            30)

        println('Download Statement button is present')

        // ================= OPEN RECENT TRANSACTION =================
        Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_recent transaction_Account Cards'), 10)

        Mobile.delay(2)

        Mobile.verifyElementExist(findTestObject('Beta/Android/Pages/Savings Account Open/txt_transaction details pop up validate'), 
            10)

        println('Transaction popup opened successfully')

        // ================= TRANSACTION ID =================
        String transactionID = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Transaction ID'), 
            10)

        println('Transaction ID: ' + transactionID)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 4, transactionID)

        // ================= TRANSACTION STATUS =================
        String status = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate_Transaction Status'), 
            10)

        println('Transaction Status: ' + status)

        CustomKeywords.'data.Validation.validate1'(status.toLowerCase(), 'successful')

        // ================= TRANSACTION TYPE =================
        String txnType = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Transaction Type'), 
            10)

        println('Transaction Type: ' + txnType)

        CustomKeywords.'data.Validation.validate1'(txnType, 'Funded Savings')

        // ================= TRANSACTION AMOUNT =================
        String txnAmountText = Mobile.getText(findTestObject('Beta/Android/Pages/Savings Account Open/txt_validate Transaction Amount_Account Cards'), 
            10)

        double txnAmount = Double.parseDouble(txnAmountText.replaceAll('[^0-9.]', ''))

        println('Transaction Amount: ' + txnAmount)

        if (Math.abs(txnAmount - amount) < 0.01) {
            println('Transaction amount matched')
        } else {
            KeywordUtil.markFailed((('Transaction amount mismatch — expected: ' + amount) + ' got: ') + txnAmount)
        }
        
        // ================= CLOSE POPUP =================
        Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_recent transaction_close icon'), 10)

        Mobile.delay(1)

        // ================= BACK TO DASHBOARD =================
        Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_back icon_account_details'), 10)

        Mobile.delay(2)

        break
    }
    
    // ================= NOT MATCHED — GO BACK AND SWIPE =================
    println('No match — going back and swiping to next card')

    // Step 1 — go back to card list
    Mobile.tap(findTestObject('Beta/Android/Pages/Savings Account Open/btn_back icon_account_details'), 10)

    Thread.sleep(3000)

    // Step 2 — wait for current card to be visible before swiping
    Mobile.waitForElementPresent(cardObj, 15, FailureHandling.OPTIONAL)

    Thread.sleep(1000)

    // Step 3 — swipe to next card
    println(('Swiping from card: ' + cardResId) + ' to next...')

    driver.executeScript('mobile: dragGesture', [('startX') : 850, ('startY') : 729, ('endX') : 50, ('endY') : 729, ('speed') : 600])

    Thread.sleep(3000)

    // Step 4 — increment swipe count so next iteration uses correct resource-id
    swipeCount++

    println(((('SwipeCount incremented to: ' + swipeCount) + ' — next card will be: __CAROUSEL_ITEM_') + swipeCount) + '__')
}

// ================= FINAL RESULT =================
if (!(isMatched)) {
    KeywordUtil.markFailed('Created account not found in dashboard cards')
} else {
    KeywordUtil.markPassed('Account + Transaction validated successfully')
}



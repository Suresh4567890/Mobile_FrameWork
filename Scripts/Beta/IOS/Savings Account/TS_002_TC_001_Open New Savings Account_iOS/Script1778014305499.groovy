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

// ================= LOGIN =================
not_run: Mobile.callTestCase(findTestCase('Beta/IOS/Savings Account/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/Common_SignIn Parallel_IOS'), [:], FailureHandling.STOP_ON_FAILURE)

AppiumDriver driver = MobileDriverFactory.getDriver()

String excelFilePath = RunConfiguration.getProjectDir() + '/Excel Data/Mobile_Beta & Beta1_TestData.xlsx'

// ================= WAIT =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 60)

// ================= TEST DATA =================
String password = GlobalVariable.password

String currency = findTestData('SA E2E_TestData').getValue('Currency', 1)

// ================= DYNAMIC AMOUNT =================
String amountFromExcel = findTestData('SA E2E_TestData').getValue('Amount', 1)

double amount = Double.parseDouble(amountFromExcel)

String inputAmount = String.valueOf(((amount) as int))

println('Generated Amount: ' + inputAmount)

double updatedAmount = amount + 3

String originalNickname = findTestData('SA E2E_TestData').getValue('Nickname', 1)

String baseNickname = originalNickname.replaceAll('\\d', '')

String randomDigits = String.valueOf(new Random().nextInt(9000) + 1000)

String inputNickname = baseNickname + randomDigits

println('Generated Nickname: ' + inputNickname)

String scrollText = 'Open now'

// ================= NAVIGATION =================
Mobile.tap(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 30)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.scrollToText(scrollText)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_open New Savings Account'), 30)

// ================= CURRENCY =================
Map<String, String> currencyMap = [('AED') : 'UAE Dirham (AED)', ('USD') : 'US Dollar (USD)', ('EUR') : 'Euro (EUR)', ('GBP') : 'British Pound (GBP)']

String currencyCode = currencyMap.containsKey(currency.trim()) ? currencyMap[currency.trim()] : currency.trim()

println('Currency label to search: ' + currencyCode)

TestObject currencyObj = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_currency_dynamic', [('currency') : currencyCode])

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
TestObject popupBtn = findTestObject('Beta/IOS/Pages/Savings Account Open/btn_default account change')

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

    account.addProperty('name', ConditionType.EQUALS, resId)

    boolean isPresent = Mobile.waitForElementPresent(account, 5, FailureHandling.OPTIONAL)

    if (!(isPresent)) {
        println('No more accounts found. Total checked: ' + i)

        driver.executeScript('mobile: tap', [('x') : 500, ('y') : 300])

        break
    }
    
    Mobile.tap(account, 10)

    Mobile.delay(1)

    TestObject balanceObj = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_balance')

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

bestAccount.addProperty('name', ConditionType.EQUALS, bestResId)

Mobile.waitForElementPresent(bestAccount, 10)

Mobile.tap(bestAccount, 10)

println('Selected highest balance account')

// ================= FINAL VALIDATION =================
if (maxBalance >= amount) {
    KeywordUtil.markPassed('Balance is sufficient')
} else {
    KeywordUtil.markFailed('Balance is insufficient')
}

// ================= ENTER AMOUNT =================
TestObject amountField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input Amount')

Mobile.tap(amountField, 10)

Mobile.delay(2)

for (char k : inputAmount.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(k))

    Thread.sleep(200)
}

Mobile.delay(1)

try {
    Mobile.hideKeyboard()
}
catch (Exception e) {
    println('Keyboard already hidden or not supported on this device: ' + e.getMessage())
} 

Mobile.delay(1)

CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 1, 2, String.valueOf(((updatedAmount) as int)))

// ================= ENTER NICKNAME =================
TestObject nicknameField = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_input_Nickname')

Mobile.tap(nicknameField, 10)

Mobile.delay(2)

for (char j : inputNickname.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(j))

    Thread.sleep(200)
}

Mobile.delay(1)

// ================= DISMISS KEYBOARD =================
TestObject doneBtn = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done')

if (Mobile.waitForElementPresent(doneBtn, 3, FailureHandling.OPTIONAL)) {
    // Done button visible - tap it
    Mobile.tap(doneBtn, 5)

    println('Keyboard dismissed via Done button') // Done button not found - fallback tap outside
} else {
    try {
        driver.executeScript('mobile: tap', [('x') : 200, ('y') : 100])

        println('Keyboard dismissed via tap outside')
    }
    catch (Exception e) {
        println('Keyboard dismiss fallback failed: ' + e.getMessage())
    } 
}

Mobile.delay(1)

//Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_random click'), 30)
//Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_random click'), 30)
CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 1, 3, inputNickname)

// ================= FINAL ACTIONS =================
Mobile.delay(2)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/link_terms and condition'), 30)

not_run: Mobile.delay(3)

not_run: Mobile.delay(3)

not_run: Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/link_Key Facts Statement'), 30)

not_run: Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 
    30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/checkbox_Accept Terms and Condition'), 30)

Mobile.delay(2)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Submit'), 30)

Mobile.delay(4)

// ================= REVIEW SCREEN VALIDATION =================
TestObject verifyReviewDetailsScreenExist = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_verify_Review Details')

if (!(Mobile.waitForElementPresent(verifyReviewDetailsScreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('The screen is not navigated to the Review Screen')
}

// Validate Nickname
TestObject nickNameObj = new TestObject('txt_validate Nick Name')

nickNameObj.addProperty('name', ConditionType.EQUALS, 'send_money_transactions_empty_state_opening_saving_confirm_body_text_024')

Mobile.waitForElementPresent(nickNameObj, 30)

String validateNickname = Mobile.getText(nickNameObj, 30)

println('Captured nickname from review screen: ' + validateNickname)

CustomKeywords.'data.Validation.validate'(validateNickname, inputNickname)

// Validate Amount
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 30)

String validateinputAmount = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate input Amount'), 
    30)

println('Captured amount from review screen: ' + validateinputAmount)

String cleanAmount = validateinputAmount.replaceAll('[^0-9.]', '')

double uiAmount = Double.parseDouble(cleanAmount)

CustomKeywords.'data.Validation.validate'(String.valueOf(uiAmount), String.valueOf(amount))

Mobile.takeScreenshot()

// ================= CONFIRM =================
Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Confirm'), 30)

Mobile.delay(3)

// ================= PASSCODE =================
TestObject verifypasscodescreenExist = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_verify passcode screen')

if (!(Mobile.waitForElementPresent(verifypasscodescreenExist, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('passcode entering popup is not appeared')
}

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_first passcode digit Textbox'), 30)

Mobile.delay(3)

for (char p : password.toCharArray()) {
    driver.switchTo().activeElement().sendKeys(String.valueOf(p))

    Thread.sleep(200)
}

Mobile.delay(1)

// ================= DISMISS KEYBOARD =================
TestObject passworddoneBtn = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done')

if (Mobile.waitForElementPresent(passworddoneBtn, 3, FailureHandling.OPTIONAL)) {
    // Done button visible - tap it
    Mobile.tap(passworddoneBtn, 5)

    println('Keyboard dismissed via Done button') // Done button not found - fallback tap outside
} else {
    try {
        driver.executeScript('mobile: tap', [('x') : 200, ('y') : 100])

        println('Keyboard dismissed via tap outside')
    }
    catch (Exception e) {
        println('Keyboard dismiss fallback failed: ' + e.getMessage())
    } 
}

Mobile.delay(3)

// ================= SUCCESS VALIDATION =================
TestObject verifySuccessMsg = findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg')

if (!(Mobile.waitForElementPresent(verifySuccessMsg, 15, FailureHandling.OPTIONAL))) {
    KeywordUtil.markFailed('Savings Account has been created successfully message is not appeared')
}

String successMsg = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_success msg'), 30)

CustomKeywords.'data.Validation.validate1'(successMsg, 'has been created successfully')

Mobile.delay(1)

Mobile.takeScreenshot()

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_Go to dashboard'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_cheques book request'), 30)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Menu/btn_Dashboard_Home icon'), 30)

Mobile.tap(findTestObject('Beta/IOS/Menu/btn_Dashboard_Home icon'), 30)

Mobile.delay(2)

Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_validate Domestic transfer icon'), 30)

Mobile.delay(3)

Mobile.waitForElementPresent(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 60)

Mobile.tap(findTestObject('Beta/IOS/Menu/btn_Dashboard_Bank icon'), 60)

Mobile.delay(3)

// ================= SESSION EXPIRY HANDLER =================
CustomKeywords.'data.SessionHandler_iOS.handleSessionExpiry'()

// ================= ACCOUNT CARD VALIDATION =================
boolean isMatched = false

int maxCards = 60

int swipeCount = 0

for (int s = 0; s < maxCards; s++) {
    println(((('========== Checking Card: ' + s) + ' | SwipeCount: ') + swipeCount) + ' ==========')

    String cardResId = ('__CAROUSEL_ITEM_' + swipeCount) + '__'

    TestObject cardObj = new TestObject('carouselCard_' + swipeCount)

    cardObj.addProperty('name', ConditionType.EQUALS, cardResId)

    println('Looking for: ' + cardResId)

    boolean cardVisible = Mobile.waitForElementPresent(cardObj, 10, FailureHandling.OPTIONAL)

    if (!(cardVisible)) {
        println((('Card ' + cardResId) + ' not found — end of carousel. Total checked: ') + s)

        break
    }
    
    println(('Found: ' + cardResId) + ' — tapping')

    Mobile.tap(cardObj, 10)

    Thread.sleep(4000)

    // ================= READ NICKNAME =================
    Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_card_verify nickname'), 15)

    Thread.sleep(1000)

    String cardNickname = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_card_verify nickname'), 
        10)

    println(((('Nickname: [' + cardNickname) + '] | Expected: [') + inputNickname) + ']')

    // ================= READ BALANCE =================
    Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_card_verify balence'), 15)

    String balanceText = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_card_verify balence'), 10)

    double cardBalance = Double.parseDouble(balanceText.replaceAll('[^0-9.]', ''))

    println(((('Balance: [' + cardBalance) + '] | Expected: [') + amount) + ']')

    // ================= MATCH CHECK =================
    boolean isNameMatch = cardNickname.trim().equalsIgnoreCase(inputNickname.trim())

    boolean isBalanceMatch = Math.abs(cardBalance - amount) < 0.01

    println((('Match → name:' + isNameMatch) + ' | balance:') + isBalanceMatch)

    if (isNameMatch && isBalanceMatch) {
        println((('MATCH FOUND at card: ' + s) + ' resource-id: ') + cardResId)

        isMatched = true

        // ================= READ IBAN =================
        Mobile.waitForElementPresent(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_get Iban Number'), 15)

        String ibanNumber = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_get Iban Number'), 10)

        println('Captured IBAN from account card: ' + ibanNumber)

        // ================= DERIVE ACCOUNT NUMBER FROM IBAN =================
        String cleanIban = ibanNumber.trim().toUpperCase().replaceAll('[^A-Z0-9]', '')

        println('Clean IBAN: ' + cleanIban)

        println('Clean IBAN length: ' + cleanIban.length())

        String accountNumber = cleanIban.substring(8)

        println('Account Number: ' + accountNumber)

        // ================= WRITE IBAN AND ACCOUNT NUMBER TO EXCEL =================
        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 5, ibanNumber)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 6, accountNumber)

        Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_recent transaction_Account Cards'), 10)

        Mobile.delay(2)

        Mobile.verifyElementExist(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_transaction details pop up validate'), 
            10)

        println('Transaction popup opened successfully')

        String transactionID = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate Transaction ID'), 
            10)

        println('Transaction ID: ' + transactionID)

        CustomKeywords.'data.WriteData.writeStringToExcel'(excelFilePath, 'SA E2E', 4, 4, transactionID)

        String status = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate_Transaction Status'), 
            10)

        println('Transaction Status: ' + status)

        CustomKeywords.'data.Validation.validate1'(status.toLowerCase(), 'successful')

        String txnType = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate Transaction Type'), 
            10)

        println('Transaction Type: ' + txnType)

        CustomKeywords.'data.Validation.validate1'(txnType, 'Funded Savings')

        String txnAmountText = Mobile.getText(findTestObject('Beta/IOS/Pages/Savings Account Open/txt_validate Transaction Amount_Account Cards'), 
            10)

        double txnAmount = Double.parseDouble(txnAmountText.replaceAll('[^0-9.]', ''))

        println('Transaction Amount: ' + txnAmount)

        if (Math.abs(txnAmount - amount) < 0.01) {
            println('Transaction amount matched')
        } else {
            KeywordUtil.markFailed((('Transaction amount mismatch — expected: ' + amount) + ' got: ') + txnAmount)
        }
        
        Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_recent transaction_close icon'), 10)

        Mobile.delay(1)

        Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_back icon_account_details'), 10)

        Mobile.delay(2)

        break
    }
    
    // ================= NO MATCH - GO BACK THEN SWIPE ONE CARD =================
    println('No match — going back and swiping to next card')

    Mobile.tap(findTestObject('Beta/IOS/Pages/Savings Account Open/btn_back icon_account_details'), 10)

    Thread.sleep(3000)

    Mobile.waitForElementPresent(cardObj, 10, FailureHandling.OPTIONAL)

    Thread.sleep(1000)

    println(('Swiping from card: ' + cardResId) + ' to next...')

    // ================= FULLY DYNAMIC SWIPE - WORKS ON ALL iOS DEVICES =================
    try {
        def screenSize = driver.manage().window().getSize()

        int screenWidth = screenSize.getWidth()

        int screenHeight = screenSize.getHeight()

        int cardTop = ((screenHeight * 0.219) as int)

        int cardHeight = ((screenHeight * 0.199) as int)

        int swipeY = cardTop + ((cardHeight * 0.50) as int)

        int startX = ((screenWidth * 0.80) as int)

        int endX = ((screenWidth * 0.20) as int)

        println((('Device: ' + screenWidth) + 'x') + screenHeight)

        println((((('Swipe — startX:' + startX) + ' endX:') + endX) + ' swipeY:') + swipeY)

        driver.executeScript('mobile: dragFromToForDuration', [('fromX') : startX, ('fromY') : swipeY, ('toX') : endX, ('toY') : swipeY
                , ('duration') : 1.0])

        println('Swipe done via mobile: dragFromToForDuration')
    }
    catch (Exception e1) {
        println('dragFromToForDuration failed: ' + e1.getMessage())

        try {
            def screenSize = driver.manage().window().getSize()

            int screenWidth = screenSize.getWidth()

            int screenHeight = screenSize.getHeight()

            int cardTop = ((screenHeight * 0.219) as int)

            int cardHeight = ((screenHeight * 0.199) as int)

            int swipeY = cardTop + ((cardHeight * 0.50) as int)

            int startX = ((screenWidth * 0.80) as int)

            int endX = ((screenWidth * 0.20) as int)

            def finger = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, 'finger')

            def sequence = new Sequence(finger, 0)

            sequence.addAction(finger.createPointerMove(java.time.Duration.ZERO, org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 
                    startX, swipeY))

            sequence.addAction(finger.createPointerDown(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()))

            sequence.addAction(finger.createPointerMove(java.time.Duration.ofMillis(800), org.openqa.selenium.interactions.PointerInput.Origin.viewport(), 
                    endX, swipeY))

            sequence.addAction(finger.createPointerUp(org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT.asArg()))

            driver.perform([sequence])

            println('Swipe done via W3C PointerInput fallback')
        }
        catch (Exception e2) {
            println('W3C PointerInput failed: ' + e2.getMessage())

            def screenSize = driver.manage().window().getSize()

            int screenWidth = screenSize.getWidth()

            int screenHeight = screenSize.getHeight()

            int cardTop = ((screenHeight * 0.219) as int)

            int cardHeight = ((screenHeight * 0.199) as int)

            int swipeY = cardTop + ((cardHeight * 0.50) as int)

            int startX = ((screenWidth * 0.80) as int)

            int endX = ((screenWidth * 0.20) as int)

            Mobile.swipe(startX, swipeY, endX, swipeY)

            println('Final fallback Mobile.swipe done')
        } 
    } 
    
    Thread.sleep(3000)

    swipeCount++

    println(((('SwipeCount incremented to: ' + swipeCount) + ' — next card will be: __CAROUSEL_ITEM_') + swipeCount) + '__')
}

// ================= FINAL RESULT =================
if (!(isMatched)) {
    KeywordUtil.markFailed('Created account not found in dashboard cards')
} else {
    KeywordUtil.markPassed('Account + Transaction validated successfully')
}


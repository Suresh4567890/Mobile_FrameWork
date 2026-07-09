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
import com.kms.katalon.core.testobject.ConditionType
import java.text.SimpleDateFormat
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import java.text.SimpleDateFormat
import java.util.Date

WebUI.callTestCase(findTestCase('Beta1/Android/SignIn/singIn_Common'), [:], FailureHandling.STOP_ON_FAILURE)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'),
	5
)

if (!isNavigated1) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/Android/Pages/headerBar/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_app_settings_/Preference/btn_preference'),
	30
)



Mobile.delay(2)

Mobile.scrollToText('Customer support')

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'), 30)


Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/lnkCustomerSupport'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'),
	30
)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'),
	'FAQs',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'FAQs' text matched successfully")


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'),
	'Contact us',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'Contact us' text matched successfully")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_back_contact_us'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_back_contact_us'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtt_FAQs'), 30)

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta1/Android/Service Request/txt_title_FAQ'),
	'FAQs',
	FailureHandling.STOP_ON_FAILURE
)

Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_back_FAQ'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/Android/Pages/profile_contactUs/txtContactUs'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_get_customer_support'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_get_customer_support'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_CustomerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/Title_Active_tab'), 30)
println "✅ Active tab is present"

// Step 2 — Verify Active tab is enabled
boolean isEnabled = Mobile.verifyElementAttributeValue(
    findTestObject('Object Repository/Beta1/Android/Service Request/Title_Active_tab'),
    "enabled",
    "true",
    10
)
assert isEnabled : "❌ FAIL: Active tab is not enabled by default"
println "✅ PASS: Active tab is enabled by default"


Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/Title_Resolved_Tab'), 30)

List<Date> requestDates = []
SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy")
sdf.setLenient(false)
int totalResolvedRequests = 0
Set<String> validatedRequestIds = []
boolean moreCards = true
while (moreCards) {
	moreCards = false
	for (int i = 0; i <= 20; i++) {
		// ==========================================
		// CARD OBJECT
		// ==========================================
		TestObject resolvedCard = new TestObject("resolved_card_${i}")
		resolvedCard.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//*[@resource-id='send_money_transactions_empty_state_customer_request_body_view_016_${i}']"
		)
		boolean cardExists = Mobile.waitForElementPresent(
			resolvedCard,
			2
		)
		if (!cardExists) {
			continue
		}
		// ==========================================
		// REQUEST ID OBJECT
		// ==========================================
		TestObject requestIdObject = new TestObject("request_id_${i}")
		requestIdObject.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"(//*[@resource-id='send_money_transactions_empty_state_customer_request_body_view_016_${i}']//android.widget.TextView)[2]"
		)
		String requestId = Mobile.getText(
			requestIdObject,
			5
		).trim()
		// Avoid duplicates after scrolling
		if (validatedRequestIds.contains(requestId)) {
			continue
		}
		validatedRequestIds.add(requestId)
		assert requestId != "" :
			"❌ FAIL: Empty Request ID at card ${i}"
		// ==========================================
		// DATE OBJECT
		// ==========================================
		TestObject dateObject = new TestObject("date_${i}")
		dateObject.addProperty(
			"xpath",
			ConditionType.EQUALS,
			"(//*[@resource-id='send_money_transactions_empty_state_customer_request_body_view_016_${i}']//android.widget.TextView)[4]"
		)
		String dateText = Mobile.getText(
			dateObject,
			5
		).trim()
		assert dateText != "" :
			"❌ FAIL: Empty Date at card ${i}"
		// ==========================================
		// VALIDATE DATE FORMAT
		// ==========================================
		Date parsedDate
		try {
			parsedDate = sdf.parse(dateText)
		} catch (Exception e) {
			assert false :
				"❌ FAIL: Invalid date format -> ${dateText}"
		}
		requestDates.add(parsedDate)
		totalResolvedRequests++
		println("══════════════════════════════")
		println("✅ Resolved Request ${totalResolvedRequests}")
		println("Request ID : ${requestId}")
		println("Date       : ${dateText}")
		println("══════════════════════════════")
		moreCards = true
	}
	// ==========================================
	// SCROLL DOWN
	// ==========================================
	Mobile.swipe(
		500,
		1700,
		500,
		700
	)
	Mobile.delay(2)
}
// ==========================================
// HANDLE EMPTY RESOLVED TAB
// ==========================================
if (totalResolvedRequests == 0) {
	println("═══════════════════════════════════════")
	println("⚠️ No resolved requests available")
	println("Skipping resolved tab validation")
	println("═══════════════════════════════════════")
} else {
	// ==========================================
	// VERIFY REVERSE CHRONOLOGICAL ORDER
	// ==========================================
	boolean isSorted = true
	for (int j = 0; j < requestDates.size() - 1; j++) {
		if (requestDates[j].before(requestDates[j + 1])) {
			isSorted = false
			println("❌ Order mismatch found")
			println("${requestDates[j]} should not come before ${requestDates[j + 1]}")
			break
		}
	}
	assert isSorted :
		"❌ FAIL: Requests are NOT in reverse chronological order"
	// ==========================================
	// FINAL SUMMARY
	// ==========================================
	println("═══════════════════════════════════════")
	println("✅ RESOLVED TAB VALIDATION COMPLETE")
	println("Total Resolved Requests : ${totalResolvedRequests}")
	println("All Request IDs         : Present ✅")
	println("All Dates               : Valid format ✅")
	println("Sorted Order            : Correct ✅")
	println("═══════════════════════════════════════")
}

	
	


Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/Title_Active_tab'), 30)

Mobile.delay(2)



// Step 2 — Count total active request cards

// STEP 1 — COUNT ACTIVE REQUEST CARDS
// =====================================================

Set<String> uniqueRequestIds = new HashSet<>()
List<Date> requestDates2 = []

SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy")
sdf2.setLenient(false)

boolean reachedEnd = false
int scrollAttempts = 0

println("══════════════════════════════")
println("🔍 VALIDATING SERVICE REQUESTS")
println("══════════════════════════════")

// ==========================================
// MAIN LOOP
// ==========================================

while (!reachedEnd && scrollAttempts < 15) {

	boolean foundNewCard = false

	// Scan visible cards
	for (int i = 0; i < 10; i++) {

		String cardXpath =
			"//*[@resource-id='send_money_transactions_empty_state_customer_request_body_view_016_${i}']"

		TestObject card = new TestObject("card_${i}")

		card.addProperty(
			"xpath",
			ConditionType.EQUALS,
			cardXpath
		)

		boolean exists = Mobile.waitForElementPresent(card, 2)

		if (!exists) {
			continue
		}

		// ==========================================
		// GET ALL TEXTVIEWS INSIDE CARD
		// ==========================================

		List<WebElement> textViews =
			MobileDriverFactory.getDriver().findElements(
				By.xpath(cardXpath + "//android.widget.TextView")
			)

		String requestIdText = ""
		String dateText = ""

		// ==========================================
		// EXTRACT REQUEST ID + DATE
		// ==========================================

		for (WebElement tv : textViews) {

			String txt = tv.getText()?.trim()

			if (txt == null || txt == "") {
				continue
			}

			// Match date
			if (txt ==~ "\\d{2}/\\d{2}/\\d{4}") {

				dateText = txt
			}

			// Match numeric request id
			else if (txt ==~ "\\d+") {

				requestIdText = txt
			}
		}

		// Skip invalid cards
		if (requestIdText == "" || dateText == "") {
			continue
		}

		// Skip duplicates after scrolling
		if (uniqueRequestIds.contains(requestIdText)) {
			continue
		}

		foundNewCard = true

		println("══════════════════════════════")
		println("✅ Request Found")
		println("Request ID  : ${requestIdText}")
		println("Date Raised : ${dateText}")

		// ==========================================
		// VALIDATE DATE FORMAT
		// ==========================================

		Date parsedDate

		try {

			parsedDate = sdf2.parse(dateText)

			println("Date Format : VALID ✅")

		} catch (Exception e) {

			assert false :
				"❌ FAIL: Invalid date format -> ${dateText}"
		}

		// Store values
		requestDates2.add(parsedDate)
		uniqueRequestIds.add(requestIdText)

		println("══════════════════════════════")
	}

	// ==========================================
	// STOP IF NO NEW CARDS FOUND
	// ==========================================

	if (!foundNewCard) {

		reachedEnd = true

		println("✅ No more new requests found")

		break
	}

	// ==========================================
	// SCROLL DOWN
	// ==========================================

	Mobile.swipe(500, 1700, 500, 600)

	scrollAttempts++

	Thread.sleep(1500)
}

// ==========================================
// FINAL VALIDATION
// ==========================================

assert requestDates2.size() > 0 :
	"❌ FAIL: No service requests found"

println("══════════════════════════════")
println("📊 TOTAL REQUESTS FOUND: ${requestDates2.size()}")
println("══════════════════════════════")

// ==========================================
// VERIFY REVERSE CHRONOLOGICAL ORDER
// ==========================================

boolean isSorted2 = true

for (int j = 0; j < requestDates2.size() - 1; j++) {

	Date current = requestDates2[j]
	Date next = requestDates2[j + 1]

	if (current.before(next)) {

		isSorted2 = false

		println("❌ Incorrect Date Order")
		println("${current} appears before ${next}")

		break
	}
}

assert isSorted2 :
	"❌ FAIL: Service requests are NOT in reverse chronological order"

// ==========================================
// SUCCESS
// ==========================================

println("══════════════════════════════")
println("✅ PASS: All requests validated successfully")
println("✅ PASS: Requests are in reverse chronological order")
println("✅ Total Requests Validated: ${requestDates2.size()}")
println("══════════════════════════════")
try {

	boolean clicked = false

	// Try visible request cards only
	for (int i = 0; i <= 10; i++) {

		TestObject visibleCard = new TestObject("visible_card_${i}")

		visibleCard.addProperty(
			"xpath",
			com.kms.katalon.core.testobject.ConditionType.EQUALS,
			"(//android.view.ViewGroup[contains(@resource-id,'send_money_transactions_empty_state_customer_request_body_view_016_')])[${i + 1}]"
		)

		if (Mobile.waitForElementPresent(visibleCard, 2)) {

			Mobile.tap(visibleCard, 5)

			println("✅ Clicked visible request card index: ${i}")

			clicked = true
			break
		}
	}

	if (!clicked) {

		println("⚠️ No visible request card found")
	}

} catch (Exception e) {

	println("❌ Failed to click visible request")
	println(e.getMessage())
}

	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/txt_Subject_Request'), 30)

	// Subject field
	TestObject subjectField = findTestObject(
		"Object Repository/Beta1/Android/Service Request/txt_Subject_Request"
	)
	
	boolean isSubjectPresent =
			Mobile.waitForElementPresent(subjectField, 5)
	
	assert isSubjectPresent :
			"❌ FAIL: Subject field is not displayed"
	
	String subjectText =
			Mobile.getAttribute(subjectField, "contentDescription", 5)
	
	assert subjectText != null && subjectText.trim() != "" :
			"❌ FAIL: Subject text is empty"
	
	println("✅ PASS: Subject displayed -> " + subjectText)
	
	// Verify Description
	String descriptionText = Mobile.getText(
		findTestObject("Object Repository/Beta1/Android/Service Request/txt_Description_Request"),
		5
	)
	
	assert descriptionText != null && descriptionText.trim() != "" :
		"❌ FAIL: Description is not displayed"
	
	println("✅ Description displayed: " + descriptionText)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_Contact_Rm'), 30)
	Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_Contact_Rm'), 30)
	
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_email_to_customer_service'), 30)
	Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_email_to_customer_service'), 30)
	
	Mobile.delay(2)
	
	Mobile.verifyElementText(
		findTestObject('Object Repository/Beta1/Android/Service Request/txt_Welcome_to_Gmail'),
		'Welcome to Gmail',
		FailureHandling.STOP_ON_FAILURE
	)
	
	// Check if back navigation worked after Method 1
	boolean isBack = Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta1/Android/Service Request/btn_email_to_customer_service'), 5
	)
	
	if (!isBack) {
		println "Method 1 did not navigate back, trying Method 2..."
		
		// Method 2: pressBack
		try {
			Mobile.pressBack()
			Mobile.delay(3)
			println "Method 2 executed: pressBack"
		} catch (Exception e) {
			println "Method 2 failed: " + e.getMessage()
		}
		
		// Check again
		isBack = Mobile.waitForElementPresent(
			findTestObject('Object Repository/Beta1/Android/Service Request/btn_email_to_customer_service'), 5
		)
	}
	
	if (!isBack) {
		println "Method 2 did not navigate back, trying Method 3..."
		
		// Method 3: pressBack twice (browser sometimes needs two presses)
		try {
			Mobile.pressBack()
			Mobile.delay(2)
			Mobile.pressBack()
			Mobile.delay(3)
			println "Method 3 executed: double pressBack"
		} catch (Exception e) {
			println "Method 3 failed: " + e.getMessage()
		}
	}
	
	
	Mobile.waitForElementPresent(
		findTestObject('Object Repository/Beta1/Android/Service Request/btn_email_to_customer_service'),
		15
	)
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_call_customer_services'), 30)
	Mobile.tap(findTestObject('Object Repository/Beta1/Android/Service Request/btn_call_customer_services'), 30)
	
	Mobile.takeScreenshot()

Mobile.closeApplication()
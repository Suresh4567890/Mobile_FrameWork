import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ConditionType
import java.text.SimpleDateFormat


WebUI.callTestCase(findTestCase('Beta/IOS/signIn/common_SignIn_iOS'), [:], FailureHandling.STOP_ON_FAILURE)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/headerBar/lnk_Profile_Icon'), 30)

Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated1 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	5
)

if (!isNavigated1) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/btn_app_settings'),
	30
)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Customer_Support'), 30)

Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Customer_Support'), 30)


Mobile.delay(3)

// ✅ Verify navigation happened - check for Daily transaction limit screen
boolean isNavigated2 = Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'),
	5
)

if (!isNavigated2) {
	println "⚠️ First tap didn't navigate - trying again"
	Mobile.tap(
		findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Customer_Support'),
		30
	)
	Mobile.delay(3)
}

// ✅ Now verify
Mobile.waitForElementPresent(
	findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'),
	30
)





Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'),
	'FAQs',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'FAQs' text matched successfully")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'), 30)
Mobile.verifyElementText(
	findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'),
	'Contact us',
	FailureHandling.STOP_ON_FAILURE
)
println("✅ PASSED: 'Contact us' text matched successfully")

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_back_contact_us'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_back_contact_us'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_FAQs_1'), 30)

Mobile.verifyElementText(
	findTestObject('Object Repository/Beta1/IOS/Service Request/Title_FAQs'),
	'FAQs',
	FailureHandling.STOP_ON_FAILURE
)

Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_back_FAQs'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_contact_us'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_get_customer_support'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_get_customer_support'), 30)


//Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/Android/Service Request/btn_CustomerSupport'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Active_Tab'), 30)
println "✅ Active tab is present"

// Step 2 — Verify Active tab is enabled in iOS

boolean isEnabled = Mobile.verifyElementAttributeValue(
	findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Active_Tab'),
	"accessible",
	"true",
	10
)

assert isEnabled :
	"❌ FAIL: Active tab is not enabled by default in iOS"

println "✅ PASS: Active tab is enabled by default in iOS"

Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Resolved_Tab'), 30)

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
			"name",
			ConditionType.EQUALS,
			"send_money_transactions_empty_state_customer_request_body_view_016_${i}"
		)

		boolean cardExists = Mobile.waitForElementPresent(
			resolvedCard,
			2
		)

		if (!cardExists) {
			continue
		}

		// ==========================================
		// GET LABEL
		// ==========================================

		String cardLabel = Mobile.getAttribute(
			resolvedCard,
			"label",
			5
		).trim()

		println("Card Label : ${cardLabel}")

		// Example:
		// Request ID 217 Date raised 20/05/2026

		// ==========================================
		// EXTRACT REQUEST ID
		// ==========================================

		def requestMatcher = (cardLabel =~ /Request ID\s+(\d+)/)

		assert requestMatcher.find() :
			"❌ FAIL: Request ID not found in card ${i}"

		String requestId = requestMatcher.group(1)

		// Avoid duplicate validations after scroll

		if (validatedRequestIds.contains(requestId)) {
			continue
		}

		validatedRequestIds.add(requestId)

		// ==========================================
		// EXTRACT DATE
		// ==========================================

		def dateMatcher = (cardLabel =~ /(\d{2}\/\d{2}\/\d{4})/)

		assert dateMatcher.find() :
			"❌ FAIL: Date not found in card ${i}"

		String dateText = dateMatcher.group(1)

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

		// ==========================================
		// LOGS
		// ==========================================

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
	println("Skipping validation for IDs, dates and sorting")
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
	println("✅ IOS RESOLVED TAB VALIDATION COMPLETE")
	println("Total Resolved Requests : ${totalResolvedRequests}")
	println("All Request IDs         : Present ✅")
	println("All Dates               : Valid format ✅")
	println("Sorted Order            : Correct ✅")
	println("═══════════════════════════════════════")
}

Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_Active_Tab'), 30)

Mobile.delay(2)

Set<String> uniqueRequestIds = new HashSet<>()
List<Date> requestDates2 = []

SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy")
sdf2.setLenient(false)

boolean reachedEnd = false
int scrollAttempts = 0

println("══════════════════════════════")
println("🔍 VALIDATING IOS ACTIVE REQUESTS")
println("══════════════════════════════")

// ==========================================
// MAIN LOOP
// ==========================================

while (!reachedEnd && scrollAttempts < 15) {

	boolean foundNewCard = false

	// Scan visible cards
	for (int i = 0; i < 10; i++) {

		TestObject card = new TestObject("card_${i}")

		card.addProperty(
			"name",
			ConditionType.EQUALS,
			"send_money_transactions_empty_state_customer_request_body_view_016_${i}"
		)

		boolean exists = Mobile.waitForElementPresent(card, 2)

		if (!exists) {
			continue
		}

		// ==========================================
		// GET LABEL
		// ==========================================

		String cardLabel = Mobile.getAttribute(
			card,
			"label",
			5
		).trim()

		// Example:
		// Request ID 217 Date raised 20/05/2026

		if (cardLabel == "") {
			continue
		}

		println("Card Label : ${cardLabel}")

		// ==========================================
		// EXTRACT REQUEST ID
		// ==========================================

		def requestMatcher =
			(cardLabel =~ /Request ID\s+(\d+)/)

		if (!requestMatcher.find()) {
			continue
		}

		String requestIdText =
			requestMatcher.group(1)

		// ==========================================
		// EXTRACT DATE
		// ==========================================

		def dateMatcher =
			(cardLabel =~ /(\d{2}\/\d{2}\/\d{4})/)

		if (!dateMatcher.find()) {
			continue
		}

		String dateText =
			dateMatcher.group(1)

		// ==========================================
		// SKIP DUPLICATES AFTER SCROLL
		// ==========================================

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

	Mobile.swipe(
		200,
		700,
		200,
		200
	)

	scrollAttempts++

	Mobile.delay(2)
}

// ==========================================
// FINAL VALIDATION
// ==========================================

assert requestDates2.size() > 0 :
	"❌ FAIL: No active service requests found"

println("══════════════════════════════")
println("📊 TOTAL ACTIVE REQUESTS FOUND: ${requestDates2.size()}")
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
println("✅ PASS: All iOS active requests validated successfully")
println("✅ PASS: Requests are in reverse chronological order")
println("✅ Total Requests Validated: ${requestDates2.size()}")
println("══════════════════════════════")


try {
	
		boolean clicked = false
	
		// Try visible request cards only
		for (int i = 0; i <= 10; i++) {
	
			TestObject visibleCard = new TestObject("visible_card_${i}")
	
			visibleCard.addProperty(
				"name",
				com.kms.katalon.core.testobject.ConditionType.EQUALS,
				"send_money_transactions_empty_state_customer_request_body_view_016_${i}"
			)
	
			if (Mobile.waitForElementPresent(visibleCard, 2)) {
	
				Mobile.tap(visibleCard, 5)
	
				println("✅ Clicked visible iOS request card index: ${i}")
	
				clicked = true
				break
			}
		}
	
		if (!clicked) {
	
			println("⚠️ No visible iOS request card found")
		}
	
	} catch (Exception e) {
	
		println("❌ Failed to click visible iOS request")
		println(e.getMessage())
	}
	
	
	Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/txt_subject_request'), 30)
	
	TestObject subjectField = findTestObject(
		"Object Repository/Beta1/IOS/Service Request/txt_subject_request"
	)
	
	boolean isSubjectPresent =
			Mobile.waitForElementPresent(subjectField, 5)
	
	assert isSubjectPresent :
			"❌ FAIL: Subject field is not displayed"
	
	String subjectText =
			Mobile.getAttribute(subjectField, "label", 5)
	
	assert subjectText != null && subjectText.trim() != "" :
			"❌ FAIL: Subject text is empty"
	
	println("✅ PASS: Subject displayed -> " + subjectText)
	
	TestObject descriptionField = findTestObject(
	"Object Repository/Beta1/IOS/Service Request/txt_description_request"
)

boolean isDescriptionPresent =
		Mobile.waitForElementPresent(descriptionField, 5)

assert isDescriptionPresent :
		"❌ FAIL: Description field is not displayed"

String descriptionText =
		Mobile.getAttribute(descriptionField, "value", 5)

assert descriptionText != null &&
	   descriptionText.trim() != "" :
		"❌ FAIL: Description is empty"

println("✅ Description displayed: " + descriptionText)



Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_contact_RM'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_contact_RM'), 30)


Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_email_to_customer_serivice'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_email_to_customer_serivice'), 30)






Mobile.waitForElementPresent(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_call_customer_service'), 30)
Mobile.tap(findTestObject('Object Repository/Beta1/IOS/Service Request/btn_call_customer_service'), 30)

Mobile.takeScreenshot()

Mobile.closeApplication()

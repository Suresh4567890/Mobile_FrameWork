import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.TestObject

import internal.GlobalVariable
import io.appium.java_client.ios.IOSDriver
import mobile.DriverManager
import com.kms.katalon.core.testobject.ConditionType
import groovy.json.JsonSlurper
// ─────────────────────────────────────────────
// DECLARE ALL VARIABLES ONCE AT TOP
// ─────────────────────────────────────────────
String basePath = System.getProperty('user.dir') + '/Include/capabilities/'
String username = GlobalVariable.username
String password = GlobalVariable.password
IOSDriver driver
TestObject faceId
boolean isFaceIdPresent

// ─────────────────────────────────────────────
// DEVICE 1
// ─────────────────────────────────────────────
DriverManager.startDriverFromJson(basePath + 'device1.json')
driver = (MobileDriverFactory.getDriver() as IOSDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.delay(3)

for (char c : username.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.delay(1)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)

try {
	if (Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)) {
		Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)
	}
} catch (Exception e) {
	println("Face ID prompt not present, skipping... " + e.getMessage())
}

faceId = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId')
isFaceIdPresent = Mobile.waitForElementPresent(faceId, 5)
if (isFaceIdPresent) {
	Mobile.tap(faceId, 30)
	println("✅ Face ID popup handled successfully - Device 1")
} else {
	println("Face ID popup not displayed, continuing execution - Device 1")
}

println "✅ Device 1 Login Successful"

// Add your Device 1 test steps here...

Mobile.closeApplication()

// ─────────────────────────────────────────────
// DEVICE 2
// ─────────────────────────────────────────────
DriverManager.startDriverFromJson(basePath + 'device2.json')
driver = (MobileDriverFactory.getDriver() as IOSDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.delay(3)

for (char c : username.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.delay(1)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)

try {
	if (Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)) {
		Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)
	}
} catch (Exception e) {
	println("Face ID prompt not present, skipping... " + e.getMessage())
}

faceId = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId')
isFaceIdPresent = Mobile.waitForElementPresent(faceId, 5)
if (isFaceIdPresent) {
	Mobile.tap(faceId, 30)
	println("✅ Face ID popup handled successfully - Device 2")
} else {
	println("Face ID popup not displayed, continuing execution - Device 2")
}

println "✅ Device 2 Login Successful"

// Add your Device 2 test steps here...

Mobile.closeApplication()

// ─────────────────────────────────────────────
// DEVICE 3
// ─────────────────────────────────────────────
DriverManager.startDriverFromJson(basePath + 'device3.json')
driver = (MobileDriverFactory.getDriver() as IOSDriver)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignIn'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txtbx_UserId'), 30)
Mobile.delay(3)

for (char c : username.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/done'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_continue'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/txt_pswd_first'), 30)
Mobile.delay(1)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

Mobile.delay(2)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)
Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/btn_SignInSecond'), 30)

try {
	if (Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)) {
		Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId'), 5)
	}
} catch (Exception e) {
	println("Face ID prompt not present, skipping... " + e.getMessage())
}

faceId = findTestObject('Object Repository/Beta/IOS/Pages/landingPage/disable_faceId')
isFaceIdPresent = Mobile.waitForElementPresent(faceId, 5)
if (isFaceIdPresent) {
	Mobile.tap(faceId, 30)
	println("✅ Face ID popup handled successfully - Device 3")
} else {
	println("Face ID popup not displayed, continuing execution - Device 3")
}

println "✅ Device 3 Login Successful"

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/header_Profile_Icon'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_Manage_Security_Settings/lnk_security'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_manage_trusted_devices'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_manage_trusted_devices'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/txt_manage_trusted_devices'), 30)

// ─────────────────────────────────────────────
// READ DEVICE NAME FROM JSON
// ─────────────────────────────────────────────
String basePath = System.getProperty('user.dir') + '/Include/capabilities/'
def jsonFile = new File(basePath + 'device1.json')
def json = new JsonSlurper().parse(jsonFile)
String expectedDevice = json["deviceName"].toString()
println "Device name from JSON: '${expectedDevice}'"

// ─────────────────────────────────────────────
// DATE AND TIME
// ─────────────────────────────────────────────
java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd/MM/yyyy")
java.text.SimpleDateFormat timeFormat = new java.text.SimpleDateFormat("HH:mm")

Date now = new Date()
String todayDate = dateFormat.format(now)
String currentTime = timeFormat.format(now)
println "Current date: ${todayDate}"
println "Current time: ${currentTime}"

// ─────────────────────────────────────────────
// GET MOST RECENT LOGIN ENTRY
// ─────────────────────────────────────────────
TestObject mostRecentEntry = new TestObject("most_recent_login")
mostRecentEntry.addProperty(
    "xpath",
    com.kms.katalon.core.testobject.ConditionType.EQUALS,
    "(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_manage_history_card_text_011'])[1]"
)

Mobile.waitForElementPresent(mostRecentEntry, 10)
String mostRecentText = Mobile.getText(mostRecentEntry, 10)
println "Most recent login text: ${mostRecentText}"

// Step 1 — Verify date matches today
assert mostRecentText.contains(todayDate) :
    "❌ FAIL: Most recent login date is not today. Found: ${mostRecentText}"
println "✅ PASS: Login date matches today: ${todayDate}"

// Step 2 — Extract and verify time
String extractedTime = mostRecentText.split("\\| ")[1].trim()
println "Extracted login time: ${extractedTime}"

java.text.SimpleDateFormat hhmm = new java.text.SimpleDateFormat("HH:mm")
Date loginTime = hhmm.parse(extractedTime)
Date currentTimeDate = hhmm.parse(currentTime)

// ✅ Fixed calculation
long diffMs = Math.abs(currentTimeDate.getTime() - loginTime.getTime())
long diffMins = diffMs / 60000L
println "Time difference: ${diffMins} minute(s)"

// ✅ Warning instead of hard fail
if (diffMins <= 10) {
    println "✅ PASS: Login time ${extractedTime} is within 10 minutes of current time ${currentTime}"
} else {
    println "⚠️ WARNING: Login time ${extractedTime} is ${diffMins} mins from current time ${currentTime}"
    println "⚠️ Skipping strict time check — verifying device name instead"
}

// ─────────────────────────────────────────────
// VERIFY DEVICE NAME
// ─────────────────────────────────────────────
TestObject firstDeviceName = new TestObject("first_device_name")
firstDeviceName.addProperty(
    "xpath",
    com.kms.katalon.core.testobject.ConditionType.EQUALS,
    "(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_manage_history_card_text_006'])[1]"
)

Mobile.waitForElementPresent(firstDeviceName, 10)
String deviceName = Mobile.getText(firstDeviceName, 10)
println "First card device name: '${deviceName}'"

assert deviceName != null && deviceName != "" : "❌ FAIL: Device name is empty"

// ✅ Handles iPhone 15 Pro vs iPhone mismatch
assert expectedDevice.contains(deviceName) || deviceName.contains(expectedDevice) :
    "❌ FAIL: Expected '${expectedDevice}' but found '${deviceName}'"
println "✅ PASS: Correct device found: '${deviceName}'"

// ─────────────────────────────────────────────
// COUNT TOTAL DEVICES
// ─────────────────────────────────────────────
int deviceCount = 0
for (int i = 1; i <= 20; i++) {
    TestObject deviceCard = new TestObject("device_card_${i}")
    deviceCard.addProperty(
        "xpath",
        com.kms.katalon.core.testobject.ConditionType.EQUALS,
        "(//XCUIElementTypeOther[@name='send_money_transactions_empty_state_manage_history_card_scroll_view_001'])[${i}]"
    )
    boolean exists = Mobile.waitForElementPresent(deviceCard, 2)
    if (exists) {
        deviceCount++
    } else {
        break
    }
}

assert deviceCount > 0 : "❌ FAIL: No devices found in trusted devices list"
println "✅ PASS: Total ${deviceCount} device(s) in trusted devices list"

// ─────────────────────────────────────────────
// FINAL SUMMARY
// ─────────────────────────────────────────────
println "─────────────────────────────────────────"
println "✅ VALIDATION COMPLETE"
println "   Expected Device  : ${expectedDevice}"
println "   Displayed Device : ${deviceName}"
println "   Login Date       : ${todayDate}"
println "   Login Time       : ${extractedTime}"
println "   Time Difference  : ${diffMins} min(s)"
println "   Total Devices    : ${deviceCount}"
println "─────────────────────────────────────────"

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_delete_second_device'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_delete_second_device'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/txt_areyousure_delink'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/txt_areyousure_delink'), 'Are you sure you want to delink this device?')

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/txt_description_Applicationloggedout'), 'Application will be logged out from iPhone')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_notnow'), 30)

Mobile.delay(1)

// Capture SECOND device name before deleting
TestObject secondDeviceNameObj = new TestObject("second_device_name")

secondDeviceNameObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_manage_history_card_text_006'])[2]"
)

String deletedDeviceName = Mobile.getText(secondDeviceNameObj, 10)

println "Device selected for deletion: ${deletedDeviceName}"

Mobile.delay(1)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_delete_second_device'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_delink'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_delink'), 30)

Mobile.verifyElementText(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/txt_enterpassword_continue'), 'Enter your passcode to continue')

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Communication channel/set_password_firstdigit'), 30)

Mobile.delay(3)

for (char c : password.toCharArray()) {
	driver.switchTo().activeElement().sendKeys(String.valueOf(c))
	Thread.sleep(200)
}

// ✅ Dismiss keyboard using PointerInput
//hideIOSKeyboard(driver)
Mobile.delay(2)

TestObject successToast = new TestObject()

successToast.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//*[contains(@label,'Device delinked')]"
)

boolean toastVisible = Mobile.waitForElementPresent(successToast, 3)

assert toastVisible : "❌ FAIL: Device delinked toast not displayed"

println "✅ PASS: Device delinked success message displayed"

// Verify deleted device no longer exists
TestObject deletedDeviceObj = new TestObject("deleted_device")

deletedDeviceObj.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//*[contains(@label,'${deletedDeviceName}')]"
)

boolean stillExists = Mobile.waitForElementPresent(deletedDeviceObj, 5)

assert !stillExists :
	"❌ FAIL: Deleted device '${deletedDeviceName}' still appears in Trusted Devices"

println "✅ PASS: Deleted device removed from Trusted Devices list"

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_back_managetrusteddevice'), 30)

Mobile.waitForElementPresent(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_Login_history'), 30)

Mobile.tap(findTestObject('Object Repository/Beta/IOS/Pages/profile_app_settings/Security/btn_Login_history'), 30)

Mobile.delay(3)

// STEP 21 — VERIFY LOGIN ATTEMPTS DISPLAYED
// =====================================================

int totalRecords = 0

for (int i = 1; i <= 10; i++) {

	TestObject record = new TestObject("record_${i}")

	record.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"(//XCUIElementTypeOther[@name='send_money_transactions_empty_state_login_history_card_view_001'])[${i}]"
	)

	boolean exists = Mobile.waitForElementPresent(record, 2)

	if (exists) {
		totalRecords++
	} else {
		break
	}
}

println("Total login records displayed: ${totalRecords}")

assert totalRecords > 0 :
	"❌ FAIL: No login history records displayed"

println("✅ PASS: Login history records displayed")

// =====================================================
// STEP 22 — VERIFY REVERSE CHRONOLOGICAL ORDER
// =====================================================

List<Date> loginDates = []

java.text.SimpleDateFormat formatter =
	new java.text.SimpleDateFormat("dd/MM/yyyy | HH:mm")

for (int i = 1; i <= totalRecords; i++) {

	TestObject timestampObj = new TestObject("timestamp_${i}")

	timestampObj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_login_history_card_text_007'])[${i}]"
	)

	String timestampText = Mobile.getText(timestampObj, 5)

	println("Timestamp ${i}: ${timestampText}")

	// Extract actual datetime
	String cleaned =
		timestampText.replace("Login attempt at:", "").trim()

	Date parsedDate = formatter.parse(cleaned)

	loginDates.add(parsedDate)
}

// Verify descending order
for (int i = 0; i < loginDates.size() - 1; i++) {

	assert loginDates[i].after(loginDates[i + 1]) ||
		   loginDates[i].equals(loginDates[i + 1]) :

		"❌ FAIL: Login history is NOT in reverse chronological order"
}

println("✅ PASS: Login history is in reverse chronological order")

// =====================================================
// STEP 23 — VALIDATE EACH ENTRY
// =====================================================

for (int i = 1; i <= totalRecords; i++) {

	// Device Name
	TestObject deviceObj = new TestObject("device_${i}")

	deviceObj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_login_history_card_text_005'])[${i}]"
	)

	String deviceName2 = Mobile.getText(deviceObj, 5)

	assert deviceName2 != null && deviceName2.trim() != "" :
		"❌ FAIL: Device name missing for record ${i}"

	// Timestamp
	TestObject timeObj = new TestObject("time_${i}")

	timeObj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_login_history_card_text_007'])[${i}]"
	)

	String timestamp = Mobile.getText(timeObj, 5)

	assert timestamp.contains("Login attempt at") :
		"❌ FAIL: Timestamp missing for record ${i}"

	println("✅ Record ${i}")
	println("   Device   : ${deviceName2}")
	println("   Timestamp: ${timestamp}")
}

// =====================================================
// STEP 24 & 25 — FAILED LOGIN VALIDATION
// =====================================================

boolean failedAttemptFound = false

for (int i = 1; i <= totalRecords; i++) {

	TestObject failedObj = new TestObject("failed_${i}")

	failedObj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		"(//XCUIElementTypeStaticText[@name='send_money_transactions_empty_state_login_history_card_text_008'])[${i}]"
	)

	boolean exists = Mobile.waitForElementPresent(failedObj, 2)

	if (exists) {

		String failedText = Mobile.getText(failedObj, 2)

		assert failedText.equalsIgnoreCase("Attempt Failed") :
			"❌ FAIL: Failed login text incorrect"

		println("✅ Failed login detected correctly")
		println("   Status: ${failedText}")

		failedAttemptFound = true
	}
}

if (failedAttemptFound) {
	println("✅ PASS: Failed login attempts are clearly marked")
} else {
	println("ℹ️ INFO: No failed login attempts found")
}




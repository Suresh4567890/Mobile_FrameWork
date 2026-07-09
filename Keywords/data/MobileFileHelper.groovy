package data

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.util.KeywordUtil
import io.appium.java_client.AppiumDriver
import io.appium.java_client.TouchAction
import io.appium.java_client.touch.WaitOptions
import io.appium.java_client.touch.offset.PointOption
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import java.time.Duration
import java.util.List

class MobileFileHelper {

	@Keyword
	def handleFilePicker(String fileName, String platform) {
		AppiumDriver driver = (AppiumDriver) MobileDriverFactory.getDriver()
		String nameNoExt = fileName.replaceAll("(?i)\\.(png|jpg|jpeg|pdf)\$", "")

		if (platform == "android") {
			handleAndroidPicker(driver, fileName, nameNoExt)
		} else {
			handleIOSPicker(driver, fileName, nameNoExt)
		}
	}

	// ── ANDROID ───────────────────────────────────────────────────────────────
	private void handleAndroidPicker(AppiumDriver driver, String fileName, String nameNoExt) {

		// Step 0 — Try Recent view first
		KeywordUtil.logInfo("Checking Recent view for '${fileName}'")
		if (tapFileIfFound(driver, fileName, nameNoExt, "Recent")) {
			return
		}

		// Step 1 — Tap My Files
		try {
			WebElement myFiles = findElementWithRetry(driver,
					By.xpath('//*[@content-desc="My Files" or @text="My Files" or @content-desc="Files" or @text="Files"]'), 10)
			myFiles.click()
			Thread.sleep(1000)
			KeywordUtil.logInfo("Tapped My Files")
		} catch (Exception e) {
			KeywordUtil.logInfo("My Files not found — trying Downloads directly")
		}

		// Step 2 — Tap Downloads
		try {
			WebElement downloads = findElementWithRetry(driver,
					By.xpath('//*[@text="Downloads" or @content-desc="Downloads"]'), 10)
			downloads.click()
			Thread.sleep(1000)
			KeywordUtil.logInfo("Tapped Downloads")
		} catch (Exception e) {
			KeywordUtil.logInfo("Downloads not found — attempting file selection anyway")
		}

		// Step 3 — Tap the file
		if (tapFileIfFound(driver, fileName, nameNoExt, "Downloads")) {
			return
		}

		// Step 4 — Swipe and retry
		KeywordUtil.logInfo("File not visible — swiping to scroll")
		try {
			int screenWidth  = driver.manage().window().getSize().getWidth()
			int screenHeight = driver.manage().window().getSize().getHeight()
			int startX       = screenWidth / 2
			int startY       = (int)(screenHeight * 0.75)
			int endY         = (int)(screenHeight * 0.25)

			new TouchAction(driver)
					.press(PointOption.point(startX, startY))
					.waitAction(WaitOptions.waitOptions(Duration.ofMillis(800)))
					.moveTo(PointOption.point(startX, endY))
					.release()
					.perform()

			Thread.sleep(800)

			if (tapFileIfFound(driver, fileName, nameNoExt, "after swipe")) {
				return
			}
		} catch (Exception e) {
			KeywordUtil.logInfo("Swipe failed: ${e.message}")
		}

		throw new Exception("Android picker: could not select '${fileName}' in Recent, Downloads, or after swipe")
	}

	// ── iOS ───────────────────────────────────────────────────────────────────
	private void handleIOSPicker(AppiumDriver driver, String fileName, String nameNoExt) {

		// Step 1 — Tap Browse tab
		try {
			WebElement browseBtn = findElementWithRetry(driver,
					By.xpath('//*[@name="Browse" or @label="Browse"]'), 15)
			browseBtn.click()
			Thread.sleep(1200)
			KeywordUtil.logInfo("Tapped Browse tab")
		} catch (Exception e) {
			KeywordUtil.logInfo("Browse tab not found — may already be inside picker")
		}

		// Step 2 — Tap On My iPhone
		try {
			WebElement onMyIphone = findElementWithRetry(driver,
					By.xpath('//*[@name="On My iPhone" or @label="On My iPhone"]'), 10)
			onMyIphone.click()
			Thread.sleep(1000)
			KeywordUtil.logInfo("Tapped On My iPhone")
		} catch (Exception e) {
			KeywordUtil.logInfo("On My iPhone not found — may already be in correct location")
		}

		// Step 3 — Tap Chrome folder
		// File is pushed to Chrome sandbox (@com.google.chrome.ios/Documents/)
		// which appears as Chrome folder under On My iPhone in the Files picker
		try {
			WebElement chromeFolder = findElementWithRetry(driver,
					By.xpath('//*[@name="Chrome" or @label="Chrome"]'), 10)
			chromeFolder.click()
			Thread.sleep(1000)
			KeywordUtil.logInfo("Tapped Chrome folder")
		} catch (Exception e) {
			KeywordUtil.logInfo("Chrome folder not found — trying file in root level")
		}

		// Step 4 — Tap the file
		// All conditions inside ONE xpath block — correct XCUITest syntax
		try {
			WebElement file = findElementWithRetry(driver,
					By.xpath(
					"//*[@name='${fileName}'" +
					" or @label='${fileName}'" +
					" or @name='${nameNoExt}'" +
					" or @label='${nameNoExt}'" +
					" or contains(@name,'${nameNoExt}')" +
					" or contains(@label,'${nameNoExt}')]"
					), 15)
			Thread.sleep(1500)
			// Try normal click first
			try {
				file.click()
				Thread.sleep(1000)
				KeywordUtil.logInfo("iOS: selected '${fileName}' via click")
			} catch (Exception clickEx) {
				// Fallback — tap by coordinates
				KeywordUtil.logInfo("Normal click failed — trying tap by coordinates")
				int x = file.getLocation().getX() + (file.getSize().getWidth() / 2)
				int y = file.getLocation().getY() + (file.getSize().getHeight() / 2)
				new TouchAction(driver)
						.tap(PointOption.point(x, y))
						.perform()
				Thread.sleep(1000)
				KeywordUtil.logInfo("iOS: selected '${fileName}' via coordinates tap")
			}
		} catch (Exception e) {
			throw new Exception("iOS picker: could not select '${fileName}'. Cause: ${e.message}")
		}
	}

	// ── Helpers ───────────────────────────────────────────────────────────────
	private WebElement findElementWithRetry(AppiumDriver driver, By locator, int timeoutSeconds) {
		long deadline    = System.currentTimeMillis() + (timeoutSeconds * 1000L)
		Exception lastEx = null
		while (System.currentTimeMillis() < deadline) {
			try {
				WebElement el = driver.findElement(locator)
				if (el.isDisplayed()) {
					return el
				}
			} catch (Exception e) {
				lastEx = e
			}
			Thread.sleep(500)
		}
		throw new Exception("Element not found after ${timeoutSeconds}s: ${locator}. Cause: ${lastEx?.message}")
	}

	private boolean tapFileIfFound(AppiumDriver driver, String fileName, String nameNoExt, String location) {

		// Strategy 1 — Tap by thumbnail
		try {
			List<WebElement> thumbs = driver.findElements(
					By.xpath(
					"//android.widget.GridView//android.widget.RelativeLayout" +
					" | //android.widget.GridView//android.view.ViewGroup" +
					" | //androidx.recyclerview.widget.RecyclerView//android.widget.RelativeLayout" +
					" | //androidx.recyclerview.widget.RecyclerView//android.view.ViewGroup"
					))

			for (WebElement thumb : thumbs) {
				try {
					List<WebElement> labels = thumb.findElements(
							By.xpath(".//*[contains(@text,'${nameNoExt}') or contains(@content-desc,'${nameNoExt}')]"))
					if (labels.size() > 0) {
						List<WebElement> images = thumb.findElements(
								By.xpath(".//android.widget.ImageView"))
						if (images.size() > 0) {
							images.get(0).click()
						} else {
							thumb.click()
						}
						KeywordUtil.logInfo("Android: tapped thumbnail for '${fileName}' from ${location}")
						return true
					}
				} catch (Exception inner) { }
			}
			KeywordUtil.logInfo("No matching thumbnail found for '${nameNoExt}' in ${location}")
		} catch (Exception e) {
			KeywordUtil.logInfo("Thumbnail search failed in ${location}: ${e.message}")
		}

		// Strategy 2 — Tap by text
		try {
			WebElement el = driver.findElement(
					By.xpath(
					"//*[@text='${fileName}']" +
					" | //*[@text='${nameNoExt}']" +
					" | //*[contains(@text,'${nameNoExt}')]" +
					" | //*[@content-desc='${fileName}']" +
					" | //*[contains(@content-desc,'${nameNoExt}')]"
					))
			el.click()
			KeywordUtil.logInfo("✅ Android: selected '${fileName}' by text from ${location}")
			return true
		} catch (Exception e) {
			KeywordUtil.logInfo("Text/content-desc tap failed in ${location}: ${e.message}")
		}

		// Strategy 3 — Tap first grid item
		try {
			WebElement first = driver.findElement(
					By.xpath(
					"//android.widget.GridView//android.widget.RelativeLayout[1]" +
					" | //androidx.recyclerview.widget.RecyclerView//android.widget.RelativeLayout[1]"
					))
			first.click()
			KeywordUtil.logInfo("Android: tapped first grid item from ${location}")
			return true
		} catch (Exception e2) {
			KeywordUtil.logInfo("First grid item tap failed in ${location}: ${e2.message}")
			return false
		}
	}
}
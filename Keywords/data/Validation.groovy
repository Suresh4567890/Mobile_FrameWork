package data

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import org.testng.Assert;
import com.kms.katalon.core.util.KeywordUtil

public class Validation {
	@Keyword
	def validate(String name1, String name2) {

		if (name1.equals(name2)) {

			println('Validation is Successful')

			KeywordUtil.markPassed('Validation is Successful')

			//Assert.assertTrue(true, "User Name is Valid");
		}
		else {
			println('Validation is Failed')

			KeywordUtil.markFailed('Validation is Failed')

			//Assert.fail();
		}
	}

	@Keyword
	def validate1(String name1, String name2) {

		if (name1.contains(name2)) {

			println('Validation is Successful')

			KeywordUtil.markPassed('Validation is Successful')

			//Assert.assertTrue(true, "User Name is Valid");
		}
		else {
			println('Validation is Failed')

			KeywordUtil.markFailed('Validation is Failed')

			//Assert.fail();
		}
	}
}

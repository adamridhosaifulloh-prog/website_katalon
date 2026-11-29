import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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
import java.time.LocalDate as LocalDate

WebUI.callTestCase(findTestCase('shulkhi/TC_LOG_001'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl('http://localhost/web-mts-alhuda/admin/presensi')

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/h1_RekapPresensi'), 10)

WebUI.verifyElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/span_prTodayChip'))

String todayStr = LocalDate.now().toString()

WebUI.verifyElementAttributeValue(findTestObject('Page_Rekap & Koreksi Presensi Guru/input_prDatePicker'), 'value', todayStr, 5)

WebUI.verifyElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatHadir'))

WebUI.verifyElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatTerlambat'))

WebUI.verifyElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatIzin'))

WebUI.verifyElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatBelum'))

String progressText = WebUI.getText(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prProgressText'))

WebUI.verifyMatch(progressText, '.*guru.*', true)

WebUI.closeBrowser()

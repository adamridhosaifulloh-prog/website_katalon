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

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiFirstRow'), 10)

// 1. Uji keterangan kosong untuk status Sakit
WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiFirstRow'))

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/dialog_dialogKoreksiPresensi'), 5)

WebUI.selectOptionByValue(findTestObject('Page_Rekap & Koreksi Presensi Guru/select_kor_status'), 'sakit', false)

WebUI.setText(findTestObject('Page_Rekap & Koreksi Presensi Guru/input_kor_note'), '')

WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_btnSubmitPresensi'))

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/div_noticeError'), 10)

// 2. Uji batas maksimal 255 karakter pada input keterangan
WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiFirstRow'))

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/dialog_dialogKoreksiPresensi'), 5)

String longText = 'A'.repeat(270)

WebUI.setText(findTestObject('Page_Rekap & Koreksi Presensi Guru/input_kor_note'), longText)

String actualVal = WebUI.getAttribute(findTestObject('Page_Rekap & Koreksi Presensi Guru/input_kor_note'), 'value')

WebUI.verifyLessThanOrEqual(actualVal.length(), 255)

WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_btnCancelDialog'))

WebUI.closeBrowser()

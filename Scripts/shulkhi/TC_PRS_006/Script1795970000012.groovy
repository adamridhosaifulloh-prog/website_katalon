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

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatHadir'), 10)

int hadirBefore = Integer.parseInt(WebUI.getText(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatHadir')).trim())

boolean hasAlpa = WebUI.verifyElementPresent(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiAlpaRow'), 3, FailureHandling.OPTIONAL)

if (hasAlpa) {
    WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiAlpaRow'))
} else {
    WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_KoreksiFirstRow'))
}

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/dialog_dialogKoreksiPresensi'), 5)

WebUI.selectOptionByValue(findTestObject('Page_Rekap & Koreksi Presensi Guru/select_kor_status'), 'hadir', false)

WebUI.setText(findTestObject('Page_Rekap & Koreksi Presensi Guru/input_kor_note'), 'Koreksi rapat dinas')

WebUI.click(findTestObject('Page_Rekap & Koreksi Presensi Guru/button_btnSubmitPresensi'))

WebUI.waitForElementVisible(findTestObject('Page_Rekap & Koreksi Presensi Guru/div_noticeSuccess'), 10)

int hadirAfter = Integer.parseInt(WebUI.getText(findTestObject('Page_Rekap & Koreksi Presensi Guru/strong_prStatHadir')).trim())

WebUI.verifyGreaterThanOrEqual(hadirAfter, hadirBefore)

WebUI.closeBrowser()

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

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('http://localhost/web-mts-alhuda/akademik')

WebUI.waitForElementVisible(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/span_akMetaTitle'), 10)

String titleAwal = WebUI.getText(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/span_akMetaTitle'))

WebUI.verifyMatch(titleAwal, '.*7A.*', true)

WebUI.click(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/button_Kelas 8B'))

WebUI.verifyElementAttributeValue(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/button_Kelas 8B'), 'aria-selected', 'true', 5)

String title8B = WebUI.getText(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/span_akMetaTitle'))

WebUI.verifyMatch(title8B, '.*8B.*', true)

WebUI.click(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/span_Kelas 9A'))

String title9A = WebUI.getText(findTestObject('Page_Program Akademik  Jadwal Pelajaran  MTs Al-Huda Gondang/span_akMetaTitle'))

WebUI.verifyMatch(title9A, '.*9A.*', true)

WebUI.closeBrowser()

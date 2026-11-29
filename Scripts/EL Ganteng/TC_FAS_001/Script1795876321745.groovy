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

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://localhost/web_mts-alhuda/fasilitas')

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/a_Fasilitas'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/section_Standar Sarana  Prasarana (IA2024)'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/div_Komitmen Sarpras Ramah Anak  Berkelanjutan_1'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/span_Sarana Literasi'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/img_Perpustakaan Khazanah Ilmu'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/h3_Perpustakaan Khazanah Ilmu'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/p_Koleksi ribuan buku pelajaran, kitab kuning, e'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/span_Kondisi_ Sangat Baik'))

WebUI.click(findTestObject('TC_FAS_001/Page_Fasilitas  Sarana Prasarana  MTs Al-Huda Gondang/span_Prioritas 1'))


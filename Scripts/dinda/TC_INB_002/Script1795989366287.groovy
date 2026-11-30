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

WebUI.navigateToUrl('http://localhost/web_mts-alhuda/admin/kontak')

WebUI.setText(findTestObject('TC_INB_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Nama Pengguna atau Email _'), 
    'admin')

WebUI.setEncryptedText(findTestObject('TC_INB_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('TC_INB_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/button_Masuk'))

WebUI.click(findTestObject('TC_INB_002/Page_Beranda Panel Admin  MTs Al-Huda Gondang/a_Kotak Masuk'))

WebUI.doubleClick(findTestObject('TC_INB_002/Page_Beranda Panel Admin  MTs Al-Huda Gondang/a_Kotak Masuk'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/small_Pesan Baru'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/div_Belum dibaca admin'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/span_Sudah Dibaca'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/span_Dibaca'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/span_Sudah Dibalas'))

WebUI.click(findTestObject('TC_INB_002/Page_Kotak Masuk Pesan  Panel Admin MTs Al-Huda/span_Dibalas'))


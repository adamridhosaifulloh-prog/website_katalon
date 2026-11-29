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

WebUI.navigateToUrl('http://localhost/web_mts-alhuda/admin')

WebUI.setText(findTestObject('p/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Nama Pengguna atau Email _'), 'admin')

WebUI.setEncryptedText(findTestObject('p/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), 'tzH6RvlfSTg=')

WebUI.sendKeys(findTestObject('p/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('p/Page_Beranda Panel Admin  MTs Al-Huda Gondang/a_Galeri'))

WebUI.click(findTestObject('p/Page_Galeri Foto  Dokumentasi  Panel Admin MTs Al-Huda/a_Tambah Foto'))

WebUI.setText(findTestObject('p/Page_Tambah Foto Galeri  Panel Admin MTs Al-Huda/input_Contoh_ Upacara Bendera Hari Santri'), 
    'drumband')

WebUI.selectOptionByValue(findTestObject('p/Page_Tambah Foto Galeri  Panel Admin MTs Al-Huda/select_Album Kegiatan'), 'Ekstrakurikuler Pramuka', 
    false)

WebUI.click(findTestObject('p/Page_Tambah Foto Galeri  Panel Admin MTs Al-Huda/button_Simpan Foto'))

WebUI.click(findTestObject('p/Page_Tambah Foto Galeri  Panel Admin MTs Al-Huda/div_Berkas foto wajib diunggah atau path berkas'))


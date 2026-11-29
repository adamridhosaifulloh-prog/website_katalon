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

WebUI.navigateToUrl('http://localhost/web_mts-alhuda/admin/berita/create')

WebUI.setText(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Nama Pengguna atau Email _'), 'admin')

WebUI.setEncryptedText(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/button_Masuk'))

WebUI.click(findTestObject('Page_Beranda Panel Admin  MTs Al-Huda Gondang/a_Berita'))

WebUI.click(findTestObject('Page_Kelola Berita  Panel Admin MTs Al-Huda/a_Tambah Berita'))

WebUI.setText(findTestObject('Page_Tambah Berita Baru  Panel Admin MTs Al-Huda/input_Contoh_ Peringatan Hari Santri Nasional 20'), 
    'Berita Uji Draft')

WebUI.selectOptionByValue(findTestObject('Page_Tambah Berita Baru  Panel Admin MTs Al-Huda/select_Status Berita'), 'draft', 
    false)

WebUI.setText(findTestObject('Page_Tambah Berita Baru  Panel Admin MTs Al-Huda/textarea_Tuliskan isi berita di sini'), 'draft')

WebUI.click(findTestObject('Page_Tambah Berita Baru  Panel Admin MTs Al-Huda/button_Simpan Berita'))

WebUI.click(findTestObject('Page_Kelola Berita  Panel Admin MTs Al-Huda/a_Lihat Halaman Publik'))

WebUI.switchToWindowTitle('MTs Al-Huda Gondang (Akreditasi Unggul)')

WebUI.click(findTestObject('Page_MTs Al-Huda Gondang (Akreditasi Unggul)/a_Kembali ke Beranda'))

WebUI.click(findTestObject('Page_MTs Al-Huda Gondang  Madrasah Berakhlak Mulia  Berprestasi/nav_Navigasi utama'))

WebUI.click(findTestObject('Page_MTs Al-Huda Gondang  Madrasah Berakhlak Mulia  Berprestasi/a_Berita'))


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

WebUI.setText(findTestObject('TC_FAS_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Nama Pengguna atau Email _'), 
    'admin')

WebUI.setEncryptedText(findTestObject('TC_FAS_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('TC_FAS_002/Page_Masuk Panel Admin  MTs Al-Huda Gondang/button_Masuk'))

WebUI.click(findTestObject('TC_FAS_002/Page_Beranda Panel Admin  MTs Al-Huda Gondang/a_Fasilitas'))

WebUI.click(findTestObject('TC_FAS_002/Page_Kelola Fasilitas  Panel Admin MTs Al-Huda/a_Tambah Fasilitas Baru'))

WebUI.setText(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/input_Contoh_ Laboratorium Komputer Modern'), 
    'Lab Mobile')

WebUI.setText(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/input_Contoh_ computer, library, sports, science'), 
    'Computer')

WebUI.setText(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/textarea_Jelaskan spesifikasi, kapasitas, atau f'), 
    'Lab yang untuk Laptop')

WebUI.setText(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/input_image_file'), 'D:\\SEMESTER 3\\Project Kelompok\\Katalon\\Uploads\\madrasahku.png')

WebUI.setText(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/input_Nomor Urut Tampil'), 
    '1')

WebUI.selectOptionByValue(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/select_Kondisi _ Status Fasilitas'), 
    'sangat_baik', false)

WebUI.click(findTestObject('TC_FAS_002/Page_Tambah Fasilitas Baru  Panel Admin MTs Al-Huda/button_Simpan Fasilitas'))


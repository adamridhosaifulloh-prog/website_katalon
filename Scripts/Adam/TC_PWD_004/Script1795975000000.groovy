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

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('http://localhost/web-mts-alhuda/admin')

WebUI.setText(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Nama Pengguna atau Email _'), 'admin')

WebUI.setEncryptedText(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/input_Kata Sandi _'), 'tzH6RvlfSTg=')

WebUI.click(findTestObject('Page_Masuk Panel Admin  MTs Al-Huda Gondang/button_Masuk'))

WebUI.waitForPageLoad(10)

WebUI.navigateToUrl('http://localhost/web-mts-alhuda/admin/ganti-sandi')

WebUI.waitForElementVisible(findTestObject('Page_Ganti Kata Sandi/input_current_password'), 10)

// Hapus atribut minlength agar bisa menguji validasi backend (Bug D-003: backend masih < 3)
WebUI.executeJavaScript("document.getElementById('new_password').removeAttribute('minlength'); document.getElementById('confirm_password').removeAttribute('minlength');", null)

WebUI.setText(findTestObject('Page_Ganti Kata Sandi/input_current_password'), '123')

WebUI.setText(findTestObject('Page_Ganti Kata Sandi/input_new_password'), 'ab12')

WebUI.setText(findTestObject('Page_Ganti Kata Sandi/input_confirm_password'), 'ab12')

WebUI.click(findTestObject('Page_Ganti Kata Sandi/button_SimpanKataSandi'))

// Ekspektasi RTM: muncul pesan validasi minimal 6 karakter (Saat ini GAGAL karena bug D-003)
WebUI.verifyElementVisible(findTestObject('Page_Ganti Kata Sandi/div_noticeWarn'))

WebUI.closeBrowser()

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

Mobile.startApplication('/Users/pravinr/Katalon Studio/KatalonMobile/Apps/mda-staging.apk', true)

Mobile.tap(findTestObject('Android/Digicel/Terms Accept'), 60)

Mobile.tap(findTestObject('Android/Digicel/Content OK'), 60)

Mobile.tap(findTestObject('Android/Digicel/Welcome Login'), 60)

Mobile.tap(findTestObject('Android/Digicel/Mobile Number Login Password - Phone Number Tab'), 60)

Mobile.setText(findTestObject('Android/Digicel/Mobile Number Login Password - Phone Number Field'), '18763713267 ', 60)

Mobile.tap(findTestObject('Android/Digicel/Mobile Number Login Password - Continue Button'), 60)

Mobile.tap(findTestObject('Android/Digicel/Mobile Number Login Password - Use Password Instead Link'), 60)

Mobile.setText(findTestObject('Android/Digicel/Mobile Number Login Password - Password Field'), 'Password123!!', 60)

Mobile.tap(findTestObject('Android/Digicel/Mobile Number Login Password - Login Button'), 60)

Mobile.closeApplication()


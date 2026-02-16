package tests.ui_tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.chrome.ChromeOptions;
import tests.ui_tests.pages.AlertsFrameWindowsPage;
import tests.ui_tests.pages.DemoQAMainPage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI-тесты раздела Alerts, Frame & Windows (demoqa.com).
 */
class AlertsFrameWindowsTest {

	private final DemoQAMainPage mainPage = new DemoQAMainPage();
	private final AlertsFrameWindowsPage alertsFrameWindowsPage = new AlertsFrameWindowsPage();

	private static final String SMALL_MODAL = "Small Modal";
	private static final String LARGE_MODAL = "Large Modal";

	@BeforeAll
	static void setup() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new", "--disable-gpu", "--no-sandbox", "--remote-allow-origins=*");
		Configuration.browserCapabilities = options;
		Configuration.browserSize = "1920x1080";
	}

	@BeforeEach
	void setupTest() {
		mainPage.open();
		mainPage.openAlertsFrame();
	}

	@Test
	void newWindowButton_openNewWindow() {
		alertsFrameWindowsPage.openNewBrowserTabSection();
		int extectedWindowsCount = 2;

		alertsFrameWindowsPage.buttonNewTab().click();
		int actualWindowsCount = WebDriverRunner.getWebDriver().getWindowHandles().size();

		assertEquals(extectedWindowsCount, actualWindowsCount);
	}

	@Test
	void alertButton_showsExpectedText() {
		alertsFrameWindowsPage.openAlertsSection();

		alertsFrameWindowsPage.buttonTriggerAlert().click();
		String alertText = alertsFrameWindowsPage.getAlertTextAndAccept();

		assertNotNull(alertText);
		assertTrue(alertText.contains("You clicked a button"));
	}

	 @Test
	 void checkFrames() {
	 	alertsFrameWindowsPage.openFramesSection();

		 AlertsFrameWindowsPage.switchToFrame(1);
		 String FirstFrameText = alertsFrameWindowsPage.sampleHeadingText();
		 AlertsFrameWindowsPage.switchToFrame(2);
		 String SecondFrameText = alertsFrameWindowsPage.sampleHeadingText();

		 assertTrue(FirstFrameText.contains("This is a sample page"));
		 assertTrue(SecondFrameText.contains("This is a sample page"));
	}
	
	@ParameterizedTest
	@ValueSource(strings = {SMALL_MODAL, LARGE_MODAL})
	void modal_opensAndShowsExpectedTitle(String modalText) {
		String actualModalText;
		SelenideElement modalButton;
		SelenideElement modalDialog;
		alertsFrameWindowsPage.openModalDialogsSection();
		if(SMALL_MODAL.equals(modalText)){
			modalButton = alertsFrameWindowsPage.buttonSmallModal();
			checkConditionsAndClick(modalButton);
			modalDialog = alertsFrameWindowsPage.modalDialogSmall();
		}
		else {
			modalButton = alertsFrameWindowsPage.buttonLargeModal();
			checkConditionsAndClick(modalButton);
			modalDialog = alertsFrameWindowsPage.modalDialogLarge();
		}

		actualModalText = modalDialog.getText();

		assertEquals(modalText, actualModalText);
		checkConditionsAndClick(alertsFrameWindowsPage.modalCloseButton());
		modalDialog.shouldNotBe(Condition.visible);
	}

	private void checkConditionsAndClick(SelenideElement button){
		button
			.shouldBe(Condition.visible)
			.shouldBe(Condition.enabled)
			.click();
	}
}

package tests.ui_tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import tests.ui_tests.form.City;
import tests.ui_tests.form.Gender;
import tests.ui_tests.form.Hobby;
import tests.ui_tests.form.State;
import tests.ui_tests.pages.DemoQAMainPage;
import tests.ui_tests.pages.FormFrameWindowPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FormsTest {

	private final DemoQAMainPage mainPage = new DemoQAMainPage();
	private final FormFrameWindowPage formPage = new FormFrameWindowPage();

	@BeforeAll
	static void setup() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new", "--remote-allow-origins=*");
		Configuration.browserCapabilities = options;
		Configuration.browserSize = "1920x1080";
		
	}

	@BeforeEach
	void openPracticeForm() {
		mainPage.open();
		mainPage.cardAFormFrame().click();
		formPage.openFormSection();
	}

	@Test
	void submitForm_withOnlyRequiredFields_showsResultModal() {
		formPage
				.setFirstName("Ivan")
				.setLastName("Ivanov")
				.setGender(Gender.MALE)
				.setMobile("1234567890")
				.submitForm();

		formPage.resultModalTable().shouldBe(Condition.visible);
		String result = formPage.resultModalTable().getText();
		assertTrue(result.contains("Ivan Ivanov"));
		assertTrue(result.contains("Male"));
		assertTrue(result.contains("1234567890"));
	}

	@Test
	void submitForm_withAllFields_showsResultWithEnteredData() {
		formPage.fillForm(
				"Ivan", "Ivanov", "ivan@example.com",
				Gender.MALE, "1234567890", "16 Feb 2026", "Maths",
				Hobby.SPORTS, null, "Some address 1",
				State.NCR, City.DELHI
		).submitForm();

		formPage.resultModalTable().shouldBe(Condition.visible);
		String result = formPage.resultModalTable().getText();
		assertTrue(result.contains("Ivan Ivanov"));
		assertTrue(result.contains("ivan@example.com"));
		assertTrue(result.contains("Delhi"));
	}

	@Test
	void submitForm_emptyForm_modalDoesNotAppear() {
		formPage.submitForm();

		formPage.resultModalTable().shouldNotBe(Condition.visible);
	}

	@Test
	void submitForm_withoutGender_modalDoesNotAppear() {
		formPage
				.setFirstName("Ivan")
				.setLastName("Ivanov")
				.setMobile("1234567890")
				.submitForm();

		formPage.resultModalTable().shouldNotBe(Condition.visible);
	}

	@Test
	void submitForm_withOptionalStateAndCity_showsThemInResult() {
		formPage
				.setFirstName("Anna")
				.setLastName("Smith")
				.setGender(Gender.FEMALE)
				.setMobile("9876543210")
				.selectState(State.NCR)
				.selectCity(City.NOIDA)
				.submitForm();

		String result = formPage.resultModalTable().getText();
		assertTrue(result.contains("NCR"));
		assertTrue(result.contains("Noida"));
	}

	@Test
	void submitForm_differentGenderAndHobby_showInResult() {
		formPage
				.setFirstName("Alex")
				.setLastName("Brown")
				.setGender(Gender.OTHER)
				.setMobile("5555555555")
				.setHobby(Hobby.MUSIC)
				.selectState(State.NCR)
				.selectCity(City.NOIDA)
				.submitForm();

		String result = formPage.resultModalTable().getText();
		assertTrue(result.contains("Other"));
		assertTrue(result.contains("Music"));
	}
}

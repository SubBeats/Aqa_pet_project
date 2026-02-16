package tests.ui_tests.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

/**
 * Главная demoqa.com: карточки категорий (Elements, Forms, Alerts, Frame & Windows, ...).
 */
public class DemoQAMainPage {

	private static final String URL = "https://demoqa.com/";

	public void open() {
		Selenide.open(URL);
	}

	public SelenideElement cardAlertsFrame() {
		return $(".home-body a[href*='alertsWindows']");
	}

	public SelenideElement cardAFormFrame() {
		return $(".home-body a[href*='forms']");
	}

	public void openAlertsFrame() {
		cardAlertsFrame().click();
	}
}

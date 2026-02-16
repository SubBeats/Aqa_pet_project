package tests.ui_tests.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

import org.openqa.selenium.WebDriver;

/**
 * Страница категории "Alerts, Frame & Windows": сайдбар (Alerts, Browser Windows, Frames, ...) и контент.
 */
public class AlertsFrameWindowsPage {

	public SelenideElement sidebarLinkAlerts(int index) {
		return $$("#item-" + index + " > a")
				.findBy(Condition.visible)
				.shouldBe(Condition.enabled);
	}

	public void openNewBrowserTabSection() {
		sidebarLinkAlerts(0).click();
	}

	public void openAlertsSection() {
		sidebarLinkAlerts(1).click();
	}

	public void openFramesSection() {
		sidebarLinkAlerts(2).click();
	}

	public void openModalDialogsSection() {
		sidebarLinkAlerts(4).click();
	}

	public SelenideElement buttonSmallModal() {
		return $("#showSmallModal");
	}

	public SelenideElement buttonLargeModal() {
		return $("#showLargeModal");
	}

	public SelenideElement modalDialogSmall() {
		return $("#example-modal-sizes-title-sm").shouldBe(Condition.visible);
	}

	public SelenideElement modalDialogLarge() {
		return $("#example-modal-sizes-title-lg").shouldBe(Condition.visible);
	}

	public SelenideElement modalTitle() {
		return $(".modal-title");
	}

	public SelenideElement modalBody() {
		return $(".modal-body");
	}

	public SelenideElement modalCloseButton() {
		return $("#closeSmallModal, #closeLargeModal").shouldBe(Condition.visible);
	}

	public SelenideElement buttonTriggerAlert() {
		return $("#alertButton").shouldBe(Condition.visible);
	}

	public SelenideElement buttonNewTab() {
		return $("#tabButton").shouldBe(Condition.visible);
	}

	public static WebDriver switchToFrame(int frameIndex) {
		return Selenide.switchTo().frame("frame" + frameIndex);
	}

	public String sampleHeadingText() {
		String sampleHeading = $("#sampleHeading").getText();
		switchToDefaultContent();
		return sampleHeading;
	}

	public void switchToDefaultContent() {
		Selenide.switchTo().defaultContent();
	}

	public String getAlertTextAndAccept() {
		String text = Selenide.switchTo().alert().getText();
		Selenide.switchTo().alert().accept();
		return text;
	}
}

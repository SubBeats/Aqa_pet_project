package tests.ui_tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.github.romankh3.image.comparison.ImageComparison;
import com.github.romankh3.image.comparison.ImageComparisonUtil;
import com.github.romankh3.image.comparison.model.ImageComparisonResult;
import com.github.romankh3.image.comparison.model.ImageComparisonState;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeOptions;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

class ScreenTest {
	private static String rootForAllureScreens = "src/test/resources/screens";
	private static final String BASE_URL = "https://demoqa.com/";

	@BeforeAll
	static void setConfiguration() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new", "--disable-gpu", "--no-sandbox", "--remote-allow-origins=*");
		Configuration.browserCapabilities = options;
	}

	//тест для проверки ожидаемого скрина в сваггере для мобилки и сохранения отчета через алюр
	@Test
	void testScreenPhone(TestInfo info) {
		Configuration.browserSize = "390x844";
		Selenide.open(BASE_URL);
		assertScreen(info);
	}

	private void assertScreen(TestInfo info){
		String fullNameOfScreenFile = Selenide.screenshot(getFullNameOfScreenFile(info));
		File actualScreenShot = Selenide.screenshot(OutputType.FILE);
		File expectedScreenShot = new File(fullNameOfScreenFile);

		if(!expectedScreenShot.exists()){
			addImageToAllure("actual" ,actualScreenShot);
			throw new RuntimeException("Cant find expected file to reference." +
					"Actual screen can be download from allure");
		}

		BufferedImage expectedImage = ImageComparisonUtil.readImageFromResources(fullNameOfScreenFile);
		BufferedImage actualImage = ImageComparisonUtil.readImageFromResources(actualScreenShot.toPath().toString());

		File resultDestination = new File("build/diffs/diff_"+info.getTestMethod());

		ImageComparisonResult result = new ImageComparison(expectedImage, actualImage, resultDestination).compareImages();

		if(!result.getImageComparisonState().equals(ImageComparisonState.MATCH)){
			addImageToAllure("actual", actualScreenShot);
			addImageToAllure("expected", expectedScreenShot);
			addImageToAllure("difference", resultDestination);
		}
	}

	private void addImageToAllure(String name, File imageFile) {
		try (InputStream is = Files.newInputStream(imageFile.toPath())) {
			Allure.addAttachment(name, "image/png", is, "png");
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private String getFullNameOfScreenFile(TestInfo info) {
		return info.getTestMethod().get().getName() +
				rootForAllureScreens +
				OutputFormat.PNG.getSuffix();
	}

}

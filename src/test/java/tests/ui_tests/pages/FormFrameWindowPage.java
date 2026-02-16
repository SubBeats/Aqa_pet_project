package tests.ui_tests.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import tests.ui_tests.form.City;
import tests.ui_tests.form.Gender;
import tests.ui_tests.form.Hobby;
import tests.ui_tests.form.State;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Страница категории "Forms" — Student Registration Form (Practice Form).
 * Методы для удобного ввода данных в поля формы (POM).
 */
public class FormFrameWindowPage {

	public SelenideElement formSection(String text) {
		return $$("#item-0 > a")
				.findBy(Condition.visible)
				.shouldBe(Condition.enabled)
				.shouldHave(Condition.text(text));
	}

	public void openFormSection() {
		formSection("Form").click();
	}

	public SelenideElement inputFirstName() {
		return $("#firstName");
	}

	public FormFrameWindowPage setFirstName(String firstName) {
		inputFirstName().setValue(firstName);
		return this;
	}

	public SelenideElement inputLastName() {
		return $("#lastName");
	}

	public FormFrameWindowPage setLastName(String lastName) {
		inputLastName().setValue(lastName);
		return this;
	}

	public SelenideElement inputEmail() {
		return $("#userEmail");
	}

	public FormFrameWindowPage setEmail(String email) {
		inputEmail().setValue(email);
		return this;
	}

	public SelenideElement radioGenderMale() {
		return $("#gender-radio-1");
	}

	public SelenideElement radioGenderFemale() {
		return $("#gender-radio-2");
	}

	public SelenideElement radioGenderOther() {
		return $("#gender-radio-3");
	}

	public FormFrameWindowPage selectGenderMale() {
		radioGenderMale().parent().click();
		return this;
	}

	public FormFrameWindowPage selectGenderFemale() {
		radioGenderFemale().parent().click();
		return this;
	}

	public FormFrameWindowPage selectGenderOther() {
		radioGenderOther().parent().click();
		return this;
	}

	public FormFrameWindowPage setGender(int gender) {
		switch (gender) {
			case 1:
				return selectGenderMale();
			case 2:
				return selectGenderFemale();
			default:
				return selectGenderOther();
		}
	}

	public FormFrameWindowPage setGender(Gender gender) {
		switch (gender) {
			case MALE:
				return selectGenderMale();
			case FEMALE:
				return selectGenderFemale();
			case OTHER:
				return selectGenderOther();
			default:
				return selectGenderOther();
		}
	}

	public SelenideElement inputMobile() {
		return $("#userNumber");
	}

	public FormFrameWindowPage setMobile(String number) {
		inputMobile().setValue(number);
		return this;
	}

	public SelenideElement inputDateOfBirth() {
		return $("#dateOfBirthInput");
	}

	public FormFrameWindowPage setDateOfBirth(String date) {
		inputDateOfBirth().setValue(date).pressEnter();
		return this;
	}

	public SelenideElement inputSubjects() {
		return $("#subjectsInput");
	}

	public FormFrameWindowPage setSubjects(String subjects) {
		inputSubjects().setValue(subjects).pressEnter();
		return this;
	}

	public SelenideElement checkboxHobbySports() {
		return $("#hobbies-checkbox-1");
	}

	public SelenideElement checkboxHobbyReading() {
		return $("#hobbies-checkbox-2");
	}

	public SelenideElement checkboxHobbyMusic() {
		return $("#hobbies-checkbox-3");
	}

	public FormFrameWindowPage selectHobbySports() {
		checkboxHobbySports().parent().click();
		return this;
	}

	public FormFrameWindowPage selectHobbyReading() {
		checkboxHobbyReading().parent().click();
		return this;
	}

	public FormFrameWindowPage selectHobbyMusic() {
		checkboxHobbyMusic().parent().click();
		return this;
	}

	public FormFrameWindowPage setHobby(Hobby hobby) {
		switch (hobby) {
			case SPORTS:
				return selectHobbySports();
			case READING:
				return selectHobbyReading();
			case MUSIC:
				return selectHobbyMusic();
			default:
				return this;
		}
	}

	public SelenideElement inputUploadPicture() {
		return $("#uploadPicture");
	}

	public Object uploadPicture(String filePath) {
		return filePath != null ? inputUploadPicture().uploadFromClasspath(filePath) : this;
	}

	public SelenideElement textareaCurrentAddress() {
		return $("#currentAddress");
	}

	public FormFrameWindowPage setCurrentAddress(String address) {
		textareaCurrentAddress().setValue(address);
		return this;
	}

	public SelenideElement dropdownState() {
		return $("#state");
	}

	/** Выбор штата по тексту (ввод + Enter). Стабильнее, чем клик по опции. */
	public FormFrameWindowPage selectState(String stateText) {
		dropdownState().scrollTo().click();
		$("#state").find("input").setValue(stateText).pressEnter();
		return this;
	}

	public FormFrameWindowPage selectState(int stateIndex) {
		return selectState(State.values()[stateIndex].getDisplayName());
	}

	public FormFrameWindowPage selectState(State state) {
		return selectState(state.getDisplayName());
	}

	public SelenideElement dropdownCity() {
		return $("#city");
	}

	/** Выбор города по тексту (ввод + Enter). Сначала должен быть выбран штат. */
	public FormFrameWindowPage selectCity(String cityText) {
		dropdownCity().scrollTo().click();
		$("#city").find("input").setValue(cityText).pressEnter();
		return this;
	}

	public FormFrameWindowPage selectCity(int cityIndex) {
		dropdownCity().scrollTo().click();
		$(".react-select-4-option-" + cityIndex).click();
		return this;
	}

	public FormFrameWindowPage selectCity(City city) {
		selectState(city.getState());
		return selectCity(city.getDisplayName());
	}
    
	public SelenideElement buttonSubmit() {
		return $("#submit");
	}

	public FormFrameWindowPage submitForm() {
		buttonSubmit().scrollTo().shouldBe(Condition.enabled).click();
		return this;
	}

	public SelenideElement resultModalTable() {
		return $(".table-responsive");
	}

	public FormFrameWindowPage fillForm(String firstName, String lastName, String email,
	                                    Gender gender, String mobile, String dateOfBirth, String subjects,
	                                    Hobby hobby, String picturePath, String address,
	                                    State state, City city) {
		setFirstName(firstName);
		setLastName(lastName);
		setEmail(email);
		setGender(gender);
		setMobile(mobile);
		setDateOfBirth(dateOfBirth);
		setSubjects(subjects);
		setHobby(hobby);
		uploadPicture(picturePath);
		setCurrentAddress(address);
		selectState(state);
		selectCity(city);
		return this;
	}
	
}

package tests.ui_tests.form;

/**
 * Пол на форме. value совпадает с аргументом setGender(int) в FormFrameWindowPage.
 */
public enum Gender {
	MALE(1),
	FEMALE(2),
	OTHER(3);

	private final int value;

	Gender(int value) {
		this.value = value;
	}

	public int getValue() {
		return value;
	}
}

package tests.ui_tests.form;

/**
 * Хобби на форме. Текст совпадает с вариантами на сайте и с setHobbyByText(String).
 */
public enum Hobby {
	SPORTS("Sports"),
	READING("Reading"),
	MUSIC("Music");

	private final String displayName;

	Hobby(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}
}

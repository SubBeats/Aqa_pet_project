package tests.ui_tests.form;

/**
 * Штаты на форме demoqa Practice Form. Порядок индексов совпадает с выпадающим списком на сайте.
 */
public enum State {
	NCR(0, "NCR"),
	UTTAR_PRADESH(1, "Uttar Pradesh"),
	HARYANA(2, "Haryana"),
	RAJASTHAN(3, "Rajasthan");

	private final int index;
	private final String displayName;

	State(int index, String displayName) {
		this.index = index;
		this.displayName = displayName;
	}

	public int getIndex() {
		return index;
	}

	public String getDisplayName() {
		return displayName;
	}
}

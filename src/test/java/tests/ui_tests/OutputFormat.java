package tests.ui_tests;

public enum OutputFormat {
	PNG(".png"),
	JPG(".jpg"),
	RAW(".raw");

	private final String suffix;

	OutputFormat(String suffix) {
		this.suffix = suffix;
	}

	public String getSuffix() {
		return suffix;
	}
}

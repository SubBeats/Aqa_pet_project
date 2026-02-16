package tests.ui_tests.form;

/**
 * Города на форме demoqa. Индекс — позиция в списке городов выбранного штата (State).
 */
public enum City {
	DELHI(State.NCR, 0, "Delhi"),
	GURGAON(State.NCR, 1, "Gurgaon"),
	NOIDA(State.NCR, 2, "Noida"),
	AGRA(State.UTTAR_PRADESH, 0, "Agra"),
	LUCKNOW(State.UTTAR_PRADESH, 1, "Lucknow"),
	MERRUT(State.UTTAR_PRADESH, 2, "Merrut"),
	KARNAL(State.HARYANA, 0, "Karnal"),
	PANIPAT(State.HARYANA, 1, "Panipat"),
	JAIPUR(State.RAJASTHAN, 0, "Jaipur"),
	JAISELMER(State.RAJASTHAN, 1, "Jaiselmer");

	private final State state;
	private final int index;
	private final String displayName;

	City(State state, int index, String displayName) {
		this.state = state;
		this.index = index;
		this.displayName = displayName;
	}

	public State getState() {
		return state;
	}

	public int getIndex() {
		return index;
	}

	public String getDisplayName() {
		return displayName;
	}
}

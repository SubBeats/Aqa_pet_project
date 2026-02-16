package tests.rest_tests;

public class Users {
	 private final long id;
	 private final String email;
	 private final String first_name;
	 private final String last_name;
	 private final String avatar;

	public Users(long id, String email, String firstName, String lastName, String avatar) {
		this.id = id;
		this.email = email;
		first_name = firstName;
		last_name = lastName;
		this.avatar = avatar;
	}

	public long getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}

	public String getFirst_name() {
		return first_name;
	}

	public String getLast_name() {
		return last_name;
	}

	public String getAvatar() {
		return avatar;
	}
}

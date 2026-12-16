package selenium_API.payloads;

public class UserPayload {

	public static String createUserPayload() {

		return "{"
				+ "\"name\":\"John\","
				+ "\"job\":\"QA Engineer\""
				+ "}";

	}

	public static String updateUserPayload() {

		return "{"
				+ "\"name\":\"David\","
				+ "\"job\":\"Senior QA Engineer\""
				+ "}";

	}
}

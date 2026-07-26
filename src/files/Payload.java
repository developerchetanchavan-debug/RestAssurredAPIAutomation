package files;

public class Payload {

	public static String AddPlace()
	{
		return "{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": 18.383494,\r\n"
				+ "    \"lng\": 72.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Dombivali\",\r\n"
				+ "  \"phone_number\": \"(+91) 547142159\",\r\n"
				+ "  \"address\": \"Kopar Khairane , Navi Mumbai\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"New park\",\r\n"
				+ "    \"new area\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"https://rahulshettyacademy.com/\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}";
		
	}
	
	public static String putPlace()
	{
		return "{\r\n"
				+ "\"place_id\":\"14cd145bcba69a08effd70310a31f7f2\",\r\n"
				+ "\"address\":\"Dombivali New Area\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}";
		
	}
}

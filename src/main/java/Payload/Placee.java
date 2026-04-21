package Payload;

public class Placee {

    public static String updateid(String placeid) {
        return "{\n" +
                "  \"place_id\": \"" + placeid + "\",\n" +
                "  \"address\": \"70 Summer walk, USA\",\n" +
                "  \"key\": \"qaclick123\"\n" +
                "}";
    }
}
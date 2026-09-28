import io.restassured.RestAssured;

public class postRqst_Create_User {
    public static void main (String args[]){
        RestAssured.given().baseUri("https://reqres.in")
                .basePath("/api/users")
                .header("Content-Type","application/json")
                .body ("{\n" +
                        "  \"name\": \"morpheus\",\n" +
                        "  \"job\": \"leader\"\n" +
                        "}")
                .when()
                .post().prettyPrint();





    }
}

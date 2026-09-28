import io.restassured.RestAssured;

public class getRequest_Query {
    public static void main (String args[]){
        RestAssured.
                given()
                .baseUri("https://reqres.in/api/users")
                .queryParam("page","2")
                .when()
                .get()
                .prettyPrint();

    }


}

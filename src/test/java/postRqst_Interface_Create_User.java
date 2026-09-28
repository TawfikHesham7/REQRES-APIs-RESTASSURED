import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class postRqst_Interface_Create_User {
    public static void main(String[] args) {
        // Using Resposne Interface

        Response response = RestAssured
                .given()
                .baseUri("https://reqres.in/api/users/2")
                .when()
                .get() ;
        // Pretty print repsonse body
        response.prettyPrint() ;
        //Assertion on status code
        response.then().statusCode(200) ;

        // Assertion on status line
        response.then().statusLine("HTTP/1.1 200 OK") ;

        response.then().body("data.first_name", Matchers.equalTo("Janet")) ;


    }




}

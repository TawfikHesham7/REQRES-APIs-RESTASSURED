import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matchers;

public class getReqst_List_users {
    public static void main (String  args[]){

       Response resposne =  RestAssured.given().baseUri("https://reqres.in/api/users")
               .queryParam("page","2")
               .when()
               .get() ;
       resposne.prettyPrint() ;
       resposne.then().statusCode(200) ;

       // Verify on the response Component OBJ #1,#2,#3,#4
      resposne.then().body("page",Matchers.equalTo(2)) ;
      resposne.then().body("per_page",Matchers.equalTo(6)) ;
      resposne.then().body("total",Matchers.equalTo(12)) ;
      resposne.then().body("total_pages",Matchers.equalTo(2)) ;
//----------------------------------------------------------------------------------
        // Verify on the response Component OBJ #5 (Array) >>>>> Index# 0
        resposne.then().body("data[0].id", Matchers.equalTo(7));
        resposne.then().body("data[0].email",Matchers.equalTo("michael.lawson@reqres.in")) ;
        resposne.then().body("data[0].first_name",Matchers.equalTo("Michael")) ;

        resposne.then().body("data[0].last_name",Matchers.equalTo("Lawson")) ;
        resposne.then().body("data[0].avatar",Matchers.equalTo("https://reqres.in/img/faces/7-image.jpg")) ;

        ///--------------------------------------------------------------------------------
        // Verify on the response Component OBJ #5 (Array) >>>>> Index# 1
        resposne.then().body("data[1].id",Matchers.equalTo(8)) ;
        resposne.then().body("data[1].email",Matchers.equalTo("lindsay.ferguson@reqres.in")) ;
        resposne.then().body("data[1].first_name",Matchers.equalTo("Lindsay")) ;
        resposne.then().body("data[1].last_name",Matchers.equalTo("Ferguson")) ;
        resposne.then().body("data[1].avatar",Matchers.equalTo("https://reqres.in/img/faces/8-image.jpg")) ;





























    }
}

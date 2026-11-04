import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.Assert;

import static org.hamcrest.Matchers.*;

public class getReqst_Single_user {
    public static void main(String[] args) {

        Response response = RestAssured.given().baseUri("https://reqres.in").basePath("/api/users/2")
                .when()
                .get() ;
        response.prettyPrint() ;
        response.then().statusCode(200) ;   // Verify on resposne code 200
        // Validate on status ok
        response.then().statusLine(containsString("OK")); ;
       // Validate on the resposne time
        response.then().time(lessThan(20000L)) ;
        //---------------------------------------
        long responseSize = response.getBody().asByteArray().length;
        Assert.assertTrue(responseSize < 5 * 1024,
                "Response size should be less than 10 KB");
  System.out.println("The resposne size is "+responseSize  + " bytes");
//----------------------------------------------------------------------------------
        // Validate on the resposne component
        //    obj#1
        // A- Validate on data >> id obj#1
        response.then().body("data.id", Matchers.equalTo(2)) ;
        //B- Validate on data >>email
        response.then().body("data.email",Matchers.equalTo("janet.weaver@reqres.in")) ;
        // C- Validate on data >> first_name
        response.then().body("data.first_name",Matchers.equalTo("Janet"));

        //D- Validate on data >>> last_name
         response.then().body("data.last_name",Matchers.equalTo("Weaver")) ;

        // E- Validate on data >> avatar
        response.then().body("data.avatar",Matchers.equalTo("https://reqres.in/img/faces/2-image.jpg")) ;

//----------------------------------------------------------------------------
      // Obj #2 >>>>>>>>> support
         response.then().body("support.url",Matchers.equalTo("https://reqres.in/go/posthog")) ;



















    }

    }


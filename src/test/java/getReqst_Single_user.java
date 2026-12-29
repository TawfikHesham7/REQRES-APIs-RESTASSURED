import getReqst_Single_User.getReqst_Single_User_KEYS_Values;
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

        //A- Validate on support >> url
         response.then().body("support.url",Matchers.containsString("https://reqres.in")) ;

        // B- Validate on support >> text
         response.then().body("support.text",Matchers.containsString("A")) ;
        // C- validate on support >> sponsored_by
        // D- Validate on meta
        // D1 :Validate on _meta.powered_by
        response.then().body(getReqst_Single_User_KEYS_Values.getpowered_by(),Matchers.equalTo(getReqst_Single_User_KEYS_Values.getExpected_POWERED_BY())) ;

       //D2 Validate on _meta.docs_url
        response.then().body(getReqst_Single_User_KEYS_Values.getpowered_by(),Matchers.equalTo(getReqst_Single_User_KEYS_Values.getExpected_POWERED_BY())) ;

System.out.println(getReqst_Single_User_KEYS_Values.getpowered_by());
System.out.println(getReqst_Single_User_KEYS_Values.getLabel());

response.then().body(getReqst_Single_User_KEYS_Values.getLabel(),Matchers.equalTo(getReqst_Single_User_KEYS_Values.getExpected_Label())) ;

System.out.println(getReqst_Single_User_KEYS_Values.getURL());

response.then().body(getReqst_Single_User_KEYS_Values.getURL(),Matchers.equalTo(getReqst_Single_User_KEYS_Values.getExpectedURL())) ;
System.out.println(getReqst_Single_User_KEYS_Values.getContext());



response.then().body(getReqst_Single_User_KEYS_Values.getContext(),Matchers.equalTo(getReqst_Single_User_KEYS_Values.getExpectedContext())) ;































        //response.then().body()























































































    }

    }


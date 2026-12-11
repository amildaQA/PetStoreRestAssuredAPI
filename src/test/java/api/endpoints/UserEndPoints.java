package api.endpoints;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

//This class is used to perform Create,read,update,delete request operations on the user API
//Every method is static so that we can access using the class name directly
//No then() method because Validations will be done in testcases
public class UserEndPoints {

    public static Response createUser(User payload)
    {
        Response response =given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.post_url);

        return response;
    }

    public static Response readUser(String userName)
    {
        Response response =given()
                .pathParam("username",userName)
                .when()
                .get(Routes.get_url);

        return response;
    }

    public static Response updateUser(String userName,User payload)
    {
        Response response =given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username",userName)
                .body(payload)
                .when()
                .put(Routes.update_url);

        return response;
    }

    public static Response deleteUser(String userName)
    {
        Response response =given()
                .pathParam("username",userName)
                .when()
                .delete(Routes.delete_url);

        return response;
    }

}

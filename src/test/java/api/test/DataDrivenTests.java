package api.test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataDrivenTests {

        //1. create multiple users using post request

        @Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
        // parameters should be in the order of Excel sheet
        public void testPostUser(String userID,String userName, String fName,String lName,String email,String pwd,String ph)
        {
            User userPayload = new User(); //data passed to POJO class

            userPayload.setId(Integer.parseInt(userID));
            userPayload.setUsername(userName);
            userPayload.setFirstName(fName);
            userPayload.setLastName(lName);
            userPayload.setEmail(email);
            userPayload.setPassword(pwd);
            userPayload.setPhone(ph);

            Response response = UserEndPoints.createUser(userPayload);
            response.then().log().all();
            Assert.assertEquals(response.getStatusCode(),200);
        }

        //2.Delete the user
        @Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
    public void testDeleteUserByName(String userName)
    {
        Response response = UserEndPoints.deleteUser(userName);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }


}